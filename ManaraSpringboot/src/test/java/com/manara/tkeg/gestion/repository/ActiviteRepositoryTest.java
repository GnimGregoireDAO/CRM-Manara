package com.manara.tkeg.gestion.repository;

import com.manara.tkeg.authentification.model.Role;
import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.gestion.model.Activite;
import com.manara.tkeg.gestion.model.Animateur;
import com.manara.tkeg.gestion.service.ActiviteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAmount;
import java.time.temporal.TemporalUnit;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@Rollback(false)
@Import(ActiviteService.class)
class ActiviteRepositoryTest {
    @Autowired
    private ActiviteRepository activiteRepository;
    @Autowired
    private AnimateurRepository animateurRepository;
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    @Autowired
    private ActiviteService activiteService;

    private Long creerAnimateurDeTest() {
        String email = "animateur." + UUID.randomUUID() + "@example.com";
        Utilisateur utilisateur = new Utilisateur(
                "Animateur",
                "Test",
            email,
                "Admin1234#",
                Role.ANIMATEUR
        );
        Utilisateur savedUtilisateur = utilisateurRepository.save(utilisateur);

        Animateur animateur = new Animateur();
        animateur.setUtilisateur(savedUtilisateur);
        animateurRepository.save(animateur);

        return savedUtilisateur.getId();
    }

    @Test
    void creerActivitePourAnimateur() {
        Long idUtil = creerAnimateurDeTest();

        Activite activite = new Activite();
        activite.setTitre("Atelier Peinture");
        activite.setLieu("Salle d'Arts");
        activite.setDescription("Un Atelier pour apprendre l'art de peinturer.");
        activite.setFrais(new BigDecimal("12.50"));
        activite.setDateDebut(Instant.now());
        activite.setDateFin(Instant.now().plus(2L, ChronoUnit.DAYS));
        activite.setPlacesMax(12);
        activite.setPlacesOccupees(0);

        activiteService.creerActivite(idUtil, activite);
    }

    @Test
    void creerActivitePourAnimateur2() {
        Long idUtil = creerAnimateurDeTest();

        Activite activite = new Activite();
        activite.setTitre("Atelier Dessin");
        activite.setLieu("Salle d'Arts");
        activite.setDescription("Un Atelier pour apprendre l'art de dessiner.");
        activite.setFrais(new BigDecimal("13.50"));
        activite.setDateDebut(Instant.now());
        activite.setDateFin(Instant.now().plus(20L, ChronoUnit.DAYS));
        activite.setPlacesMax(12);
        activite.setPlacesOccupees(4);

        activiteService.creerActivite(idUtil, activite);
    }
}