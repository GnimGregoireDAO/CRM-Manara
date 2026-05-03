package com.manara.tkeg.gestion.service;

import com.manara.tkeg.authentification.model.Role;
import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.gestion.model.Enfant;
import com.manara.tkeg.gestion.model.Parent;
import com.manara.tkeg.gestion.repository.PageEnfantRepository;
import com.manara.tkeg.gestion.repository.ParentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@Transactional
public class PageEnfantService {

    @Autowired
    PageEnfantRepository pageEnfantRepository;

    @Autowired
    ParentRepository parentRepository;

    @Autowired
    UtilisateurRepository utilisateurRepository;

    public List<Enfant> afficherEnfants(){
        return (List<Enfant>) pageEnfantRepository.findAll();
    }

    public Enfant SauvegarderEnfant( Enfant enfant, Long userId ) throws IOException{
        /*if (enfant.getCreeLe() == null) {
            enfant.setCreeLe(Instant.now());
        }
        enfant.setModifieLe(Instant.now());

        return pageEnfantRepository.save(enfant);*/

        // Find the parent using the ParentRepository (not PageEnfantRepository)
        Parent parent = resolveParentByUserId(userId);

        // Link them
        if (enfant.getParents() == null) {
            enfant.setParents(new ArrayList<>());
        }
        enfant.getParents().add(parent);

        if (enfant.getCreeLe() == null) enfant.setCreeLe(Instant.now());
        enfant.setModifieLe(Instant.now());
        // Save the child
        return pageEnfantRepository.save(enfant);
    }

    public void supprimerEnfant(Integer id) throws EnfantNotFoundExeption{
        Long countById = pageEnfantRepository.countById(id);
        //enfant sans Id ou un id introuvable
        if(countById == null || countById == 0){
            throw new EnfantNotFoundExeption("Le ID correspondant est introuvable: " + id);
        }

        pageEnfantRepository.deleteById(id);
    }

    public List<Enfant> afficherEnfantsParParent(Long parentId) {
        return pageEnfantRepository.findByParentsId(parentId);
    }

    public List<Enfant> obtenirEnfantsParParent(Long parentId) {
        return pageEnfantRepository.findByParentsId(parentId);
    }

    public List<Enfant> findEnfantsByUtilisateurId(Long userId) {
        Parent parent = resolveParentByUserId(userId);

        return pageEnfantRepository.findByParentsId(parent.getId());
    }

    private Parent resolveParentByUserId(Long userId) {
        Parent parent = parentRepository.findByUtilisateurId(userId).orElse(null);

        if (parent != null) {
            return parent;
        }

        Parent parentById = parentRepository.findById(userId).orElse(null);

        if (parentById != null) {
            return parentById;
        }

        Utilisateur utilisateur = utilisateurRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable."));

        if (!Role.PARENT.equals(utilisateur.getRole())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Utilisateur non parent.");
        }

        Parent nouveauParent = new Parent();
        nouveauParent.setUtilisateur(utilisateur);
        return parentRepository.save(nouveauParent);
    }
}
