package com.manara.tkeg.gestion.repository;

import com.manara.tkeg.gestion.model.Animateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnimateurRepository extends JpaRepository<Animateur, Long> {
    Optional<Animateur> findByUtilisateurId(Long utilisateurId);
}
