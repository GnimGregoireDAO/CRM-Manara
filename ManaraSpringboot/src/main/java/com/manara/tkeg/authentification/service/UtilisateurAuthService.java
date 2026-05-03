package com.manara.tkeg.authentification.service;

import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UtilisateurAuthService extends DefaultOAuth2UserService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurService utilisateurService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User oauthUser = super.loadUser(userRequest);

        String email = oauthUser.getAttribute("email");
        String prenom = oauthUser.getAttribute("given_name");
        String nom = oauthUser.getAttribute("family_name");

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Le compte Google ne fournit pas de courriel.");
        }

        if (prenom == null || prenom.isBlank()) {
            prenom = "Utilisateur";
        }

        if (nom == null || nom.isBlank()) {
            nom = "Google";
        }

        final String finalPrenom = prenom;
        final String finalNom = nom;

        Utilisateur utilisateur = utilisateurRepository.findUtilisateurByCourriel(email)
                .orElseGet(() -> {
                    // Placeholder password is never used directly, but must satisfy entity validation.
                    String placeholderPassword = passwordEncoder.encode("GoogleOAuth1!");
                    Utilisateur nouveauUtilisateur = new Utilisateur(finalNom, finalPrenom, email, placeholderPassword);
                    nouveauUtilisateur.setCompte_verifie(true);
                    return nouveauUtilisateur;
                });

        // Synchronise systématiquement les objets de profil (Parent/Animateur/Admin) si manquants.
        utilisateurService.enregistrer(utilisateur);

        return oauthUser;
    }
}
