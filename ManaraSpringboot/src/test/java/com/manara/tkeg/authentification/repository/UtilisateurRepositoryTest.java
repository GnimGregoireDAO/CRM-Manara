package com.manara.tkeg.authentification.repository;

import com.manara.tkeg.authentification.model.Role;
import com.manara.tkeg.authentification.model.Utilisateur;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
@ActiveProfiles("test")
@Rollback(false)
class UtilisateurRepositoryTest {
    @Autowired
    UtilisateurRepository repo;

    @Test
    public void AccessDatabase(){

    }

    @Test
    public void AdminCreation(){
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        repo.save(new Utilisateur("Admin", "Admin", "root@root.com", encoder.encode("Admin1234#"), Role.ADMIN));
    }
}