package com.manara.tkeg.gestion.repository;

import com.manara.tkeg.gestion.model.Activite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActiviteRepository extends JpaRepository<Activite, Long>  {
	List<Activite> findByAdministrateurUtilisateurId(Long utilisateurId);

}
