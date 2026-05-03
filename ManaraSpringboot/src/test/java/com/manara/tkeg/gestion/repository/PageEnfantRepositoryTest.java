package com.manara.tkeg.gestion.repository;

import com.manara.tkeg.gestion.model.Enfant;
import org.junit.jupiter.api.Test;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;

import java.time.Instant;
import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@Rollback(false)
class PageEnfantRepositoryTest {

    @Autowired
    private PageEnfantRepository pageEnfantRepository;
    @Autowired
    private TestEntityManager entityManager;

    @Test
    public void AccessDataBase(){

    }

    @Test
    public void testAjouterEnfant(){
//        pageEnfantRepository.save(new Enfant(
//                "Doe",
//                "Nathan",
//                LocalDate.of(2018, 5, 20),
//                Instant.now(),
//                "Peanuts"
//                ));

        Enfant nathan = new Enfant();
        nathan.setNom("Doe");
        nathan.setPrenom("Nathan");
        nathan.setDateNaissance(LocalDate.of(2018, 5, 20));
        nathan.setCreeLe(Instant.now());
        nathan.setAllergies("Peanuts");

        Enfant savedEnfant = pageEnfantRepository.save(nathan);

        assertThat(savedEnfant).isNotNull();
        assertThat(savedEnfant.getId()).isGreaterThan(0);

        Enfant foundEnfant = pageEnfantRepository.findById(savedEnfant.getId()).orElse(null);
        assertThat(foundEnfant).isNotNull();
        assertThat(foundEnfant.getPrenom()).isEqualTo("Nathan");
    }
}