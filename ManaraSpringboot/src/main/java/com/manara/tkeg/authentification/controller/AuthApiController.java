package com.manara.tkeg.authentification.controller;

import com.manara.tkeg.authentification.model.Role;
import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.authentification.service.UtilisateurService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.SmartValidator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthApiController {

    private final AuthenticationManager authenticationManager;
    private final UtilisateurService utilisateurService;
    private final UtilisateurRepository utilisateurRepository;
    private final SmartValidator validator;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request, Authentication authentication) {
        if (!request.password().equals(request.confirmPassword())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Les mots de passe ne correspondent pas."));
        }

        Role roleDemandee = request.role() == null ? Role.PARENT : request.role();
        Role roleEffective = Role.PARENT;

        if (!Role.PARENT.equals(roleDemandee)) {
            boolean isAdmin = authentication != null
                    && authentication.isAuthenticated()
                    && authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .anyMatch("ROLE_ADMIN"::equals);

            if (!isAdmin) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("message", "Seul un administrateur peut créer un compte avec ce rôle."));
            }
            roleEffective = roleDemandee;
        }

        Utilisateur utilisateurAVerifier = new Utilisateur(
                request.nom(),
                request.prenom(),
                request.courriel(),
                request.password()
        );

        BindingResult bindingResult = new BeanPropertyBindingResult(utilisateurAVerifier, "utilisateur");
        validator.validate(utilisateurAVerifier, bindingResult);

        if (bindingResult.hasErrors()) {
            List<String> errors = bindingResult.getFieldErrors().stream()
                    .map(error -> error.getDefaultMessage() == null ? "Champ invalide." : error.getDefaultMessage())
                    .toList();
            return ResponseEntity.badRequest().body(Map.of(
                    "message", "Validation échouée.",
                    "errors", errors
            ));
        }

        try {
            Utilisateur utilisateurSauvegarde = utilisateurService.enregistrer(
                    new Utilisateur(
                            request.nom(),
                            request.prenom(),
                            request.courriel(),
                        passwordEncoder.encode(request.password()),
                        roleEffective
                    )
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "message", "Inscription réussie.",
                    "user", UserDto.from(utilisateurSauvegarde)
            ));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Cette adresse courriel est déjà utilisée."));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, HttpServletRequest httpRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.courriel(), request.password())
            );

            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);
            httpRequest.getSession(true).setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);

            Utilisateur utilisateur = utilisateurRepository.findUtilisateurByCourriel(request.courriel()).orElse(null);
            if (utilisateur == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Utilisateur introuvable."));
            }

            return ResponseEntity.ok(Map.of(
                    "message", "Connexion réussie.",
                    "user", UserDto.from(utilisateur)
            ));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Identifiants invalides."));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Non authentifié."));
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof Utilisateur utilisateur) {
            return ResponseEntity.ok(UserDto.from(utilisateur));
        }

        if (principal instanceof OAuth2User oauth2User) {
            String email = oauth2User.getAttribute("email");
            if (email == null || email.isBlank()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Session OAuth2 invalide."));
            }

            Utilisateur utilisateur = utilisateurRepository.findUtilisateurByCourriel(email).orElse(null);
            if (utilisateur == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Utilisateur introuvable."));
            }

            return ResponseEntity.ok(UserDto.from(utilisateur));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Type de session non supporté."));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        new SecurityContextLogoutHandler().logout(request, response, authentication);

        Map<String, String> body = new HashMap<>();
        body.put("message", "Déconnexion réussie.");
        return ResponseEntity.ok(body);
    }

    private record LoginRequest(String courriel, String password) {
    }

    private record RegisterRequest(
            String nom,
            String prenom,
            String courriel,
            String password,
                String confirmPassword,
                Role role
    ) {
    }

    private record UserDto(
            Long id,
            String nom,
            String prenom,
            String courriel,
            Role role,
            Boolean compte_actif,
            Boolean compte_verifie
    ) {
        private static UserDto from(Utilisateur utilisateur) {
            return new UserDto(
                    utilisateur.getId(),
                    utilisateur.getNom(),
                    utilisateur.getPrenom(),
                    utilisateur.getCourriel(),
                    utilisateur.getRole(),
                    utilisateur.getCompte_actif(),
                    utilisateur.getCompte_verifie()
            );
        }
    }
}
