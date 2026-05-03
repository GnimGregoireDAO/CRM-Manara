package com.manara.tkeg.gestion.controller;

import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.gestion.model.Activite;
import com.manara.tkeg.gestion.model.Animateur;
import com.manara.tkeg.gestion.repository.AnimateurRepository;
import com.manara.tkeg.gestion.service.ActiviteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/activites")
@RequiredArgsConstructor
public class ActiviteRestController {

    private final ActiviteService activiteService;
    private final AnimateurRepository animateurRepository;
    private final UtilisateurRepository utilisateurRepository;

    @GetMapping
    public List<ActiviteDto> getPublicActivites() {
        return activiteService.listerToutesLesActivites().stream()
                .map(ActiviteDto::from)
                .toList();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public List<ActiviteDto> getActivitesAdmin(Authentication authentication) {
        Long adminUserId = getUtilisateurId(authentication);
        return activiteService.getActivitesByAdministrateur(adminUserId).stream()
                .map(ActiviteDto::from)
                .toList();
    }

        @PreAuthorize("hasRole('ADMIN')")
        @GetMapping("/animateurs")
        public List<AnimateurOptionDto> getAnimateursPourSelection() {
        return animateurRepository.findAll().stream()
            .filter(animateur -> animateur.getUtilisateur() != null)
            .sorted(Comparator
                .comparing((Animateur animateur) -> animateur.getUtilisateur().getNom(), String.CASE_INSENSITIVE_ORDER)
                .thenComparing(animateur -> animateur.getUtilisateur().getPrenom(), String.CASE_INSENSITIVE_ORDER))
            .map(AnimateurOptionDto::from)
            .toList();
        }

    @PreAuthorize("hasRole('ADMIN') or hasRole('ANIMATEUR')")
    @PostMapping
    public ResponseEntity<ActiviteDto> createActivite(
            @Valid @RequestBody ActiviteRequest request,
            Authentication authentication
    ) {
        Long adminUserId = getUtilisateurId(authentication);
        Activite activite = toActivite(request, null);

        Activite created = activiteService.creerActiviteParAdministrateur(adminUserId, activite);
        return ResponseEntity.status(HttpStatus.CREATED).body(ActiviteDto.from(created));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ActiviteDto updateActivite(
            @PathVariable Long id,
            @Valid @RequestBody ActiviteRequest request,
            Authentication authentication
    ) {
        Long adminUserId = getUtilisateurId(authentication);
        Activite payload = toActivite(request, id);

        try {
            return ActiviteDto.from(activiteService.modifierActiviteParAdministrateur(adminUserId, id, payload));
        } catch (AccessDeniedException ex) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, ex.getMessage());
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActivite(@PathVariable Long id, Authentication authentication) {
        Long adminUserId = getUtilisateurId(authentication);

        try {
            activiteService.supprimerActiviteParAdministrateur(adminUserId, id);
            return ResponseEntity.noContent().build();
        } catch (AccessDeniedException ex) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, ex.getMessage());
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    private Activite toActivite(ActiviteRequest request, Long id) {
        Activite activite = new Activite();
        activite.setId(id);
        activite.setTitre(request.titre());
        activite.setDescription(request.description());
        activite.setLieu(request.lieu());
        activite.setDateDebut(parseInstant(request.dateDebut()));
        activite.setDateFin(parseInstant(request.dateFin()));
        activite.setFrais(request.frais());
        activite.setPlacesMax(request.placesMax());

        if (request.animateurUtilisateurId() != null) {
            Animateur animateur = animateurRepository.findByUtilisateurId(request.animateurUtilisateurId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Animateur introuvable."));
            activite.setAnimateur(animateur);
        }

        if (activite.getDateDebut().isAfter(activite.getDateFin())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La date de début doit être avant la date de fin.");
        }

        return activite;
    }

    private Instant parseInstant(String dateValue) {
        try {
            return Instant.parse(dateValue);
        } catch (DateTimeParseException ignored) {
        }

        try {
            return LocalDateTime.parse(dateValue).toInstant(ZoneOffset.UTC);
        } catch (DateTimeParseException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Format de date invalide.");
        }
    }

    private Long getUtilisateurId(Authentication authentication) {
        Object principal = authentication.getPrincipal();

        if (principal instanceof Utilisateur utilisateur) {
            return utilisateur.getId();
        }

        if (principal instanceof OAuth2User oauth2User) {
            String email = oauth2User.getAttribute("email");
            if (email == null || email.isBlank()) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Session invalide.");
            }

            return utilisateurRepository.findUtilisateurByCourriel(email)
                    .map(Utilisateur::getId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Utilisateur introuvable."));
        }

        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Principal non supporté.");
    }

    private record ActiviteRequest(
            @NotBlank(message = "Le titre est obligatoire.") String titre,
            @NotBlank(message = "La description est obligatoire.") String description,
            @NotBlank(message = "Le lieu est obligatoire.") String lieu,
            @NotNull(message = "La date de début est obligatoire.") String dateDebut,
            @NotNull(message = "La date de fin est obligatoire.") String dateFin,
            @NotNull(message = "Les frais sont obligatoires.")
            @DecimalMin(value = "0.00", message = "Les frais ne peuvent pas être négatifs.")
            BigDecimal frais,
            @NotNull(message = "Le nombre de places est obligatoire.")
            @Min(value = 1, message = "Le nombre de places doit être supérieur à 0.")
            Integer placesMax,
            Long animateurUtilisateurId
    ) {
    }

    private record ActiviteDto(
            Long id,
            String titre,
            String description,
            String lieu,
            Instant dateDebut,
            Instant dateFin,
            BigDecimal frais,
            Integer placesMax,
            Integer placesOccupees,
            Long animateurUtilisateurId,
                String animateurNom,
                String animateurPrenom,
            Long administrateurUtilisateurId
    ) {
        private static ActiviteDto from(Activite activite) {
            Long animateurId = activite.getAnimateur() != null && activite.getAnimateur().getUtilisateur() != null
                    ? activite.getAnimateur().getUtilisateur().getId()
                    : null;

                String animateurNom = activite.getAnimateur() != null && activite.getAnimateur().getUtilisateur() != null
                    ? activite.getAnimateur().getUtilisateur().getNom()
                    : null;

                String animateurPrenom = activite.getAnimateur() != null && activite.getAnimateur().getUtilisateur() != null
                    ? activite.getAnimateur().getUtilisateur().getPrenom()
                    : null;

            Long administrateurId = activite.getAdministrateur() != null && activite.getAdministrateur().getUtilisateur() != null
                    ? activite.getAdministrateur().getUtilisateur().getId()
                    : null;

            return new ActiviteDto(
                    activite.getId(),
                    activite.getTitre(),
                    activite.getDescription(),
                    activite.getLieu(),
                    activite.getDateDebut(),
                    activite.getDateFin(),
                    activite.getFrais(),
                    activite.getPlacesMax(),
                    activite.getPlacesOccupees(),
                    animateurId,
                    animateurNom,
                    animateurPrenom,
                    administrateurId
            );
        }
    }

    private record AnimateurOptionDto(
            Long utilisateurId,
            String nom,
            String prenom
    ) {
        private static AnimateurOptionDto from(Animateur animateur) {
            return new AnimateurOptionDto(
                    animateur.getUtilisateur().getId(),
                    animateur.getUtilisateur().getNom(),
                    animateur.getUtilisateur().getPrenom()
            );
        }
    }
}