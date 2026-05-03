package com.manara.tkeg.gestion.repository;

import com.manara.tkeg.gestion.model.Enfant;
import com.manara.tkeg.gestion.model.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PageEnfantRepository extends JpaRepository<Enfant, Integer> {
//    Enfant findEnfantByNom(String nom);
    //Cette méthode suit la convention spécifié par Spring Data JPA
    public Long countById(Integer id);

    List<Enfant> findByParentsId(Long parentId);
    //Optional<Parent> findByUtilisateurId(Integer userId);
}
