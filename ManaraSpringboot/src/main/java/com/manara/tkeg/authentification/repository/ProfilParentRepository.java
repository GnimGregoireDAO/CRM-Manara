package com.manara.tkeg.authentification.repository;

import com.manara.tkeg.authentification.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfilParentRepository extends JpaRepository<Utilisateur, Long> {
}
