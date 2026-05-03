package com.manara.tkeg.gestion.repository;

import com.manara.tkeg.gestion.model.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParentRepository extends JpaRepository<Parent, Long> {
    Optional<Parent> findByUtilisateurId(Long utilisateurId);
}