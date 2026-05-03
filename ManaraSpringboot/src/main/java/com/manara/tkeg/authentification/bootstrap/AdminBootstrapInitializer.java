package com.manara.tkeg.authentification.bootstrap;

import com.manara.tkeg.authentification.model.Role;
import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.authentification.service.UtilisateurService;
import com.manara.tkeg.gestion.repository.AdministrateurRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminBootstrapInitializer implements ApplicationRunner {

    private final AdministrateurRepository administrateurRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurService utilisateurService;
    private final PasswordEncoder passwordEncoder;

    @Value("${manara.bootstrap.admin.enabled:true}")
    private boolean enabled;

    @Value("${manara.bootstrap.admin.email:admin@manara.local}")
    private String adminEmail;

    @Value("${manara.bootstrap.admin.password:Admin1234!}")
    private String adminPassword;

    @Value("${manara.bootstrap.admin.nom:Super}")
    private String adminNom;

    @Value("${manara.bootstrap.admin.prenom:Admin}")
    private String adminPrenom;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (!enabled) {
            return;
        }

        if (administrateurRepository.count() > 0) {
            return;
        }

        Optional<Utilisateur> existingAdmin = utilisateurRepository.findFirstByRole(Role.ADMIN);
        if (existingAdmin.isPresent()) {
            utilisateurService.enregistrer(existingAdmin.get());
            log.info("Aucun objet administrateur trouvé: profil administrateur recréé pour {}.", existingAdmin.get().getCourriel());
            return;
        }

        Optional<Utilisateur> existingEmail = utilisateurRepository.findUtilisateurByCourriel(adminEmail);
        if (existingEmail.isPresent() && existingEmail.get().getRole() != Role.ADMIN) {
            log.error("Bootstrap admin ignoré: l'email {} existe déjà avec le rôle {}. Changez manara.bootstrap.admin.email.",
                    adminEmail,
                    existingEmail.get().getRole());
            return;
        }

        Utilisateur admin = new Utilisateur(
                adminNom,
                adminPrenom,
                adminEmail,
                passwordEncoder.encode(adminPassword),
                Role.ADMIN
        );
        admin.setCompte_verifie(true);

        utilisateurService.enregistrer(admin);
        log.warn("Aucun administrateur détecté. Compte admin bootstrap créé automatiquement: {}.", adminEmail);
    }
}