package com.manara.tkeg.authentification.service;

import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProfilParentService {

    @Autowired
    UtilisateurRepository utilisateurRepository;

    public List<Utilisateur> afficherProfil(){
        return (List<Utilisateur>) utilisateurRepository.findAll();
    }

    public List<Utilisateur> rechercherProfil(){
            return utilisateurRepository.findAll();

    }

}
