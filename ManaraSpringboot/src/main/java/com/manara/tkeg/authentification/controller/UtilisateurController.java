package com.manara.tkeg.authentification.controller;


import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.authentification.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UtilisateurService utilisateurService;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @GetMapping
    public List<Utilisateur> getAll() {
        return utilisateurService.getAllUtilisateur();
    }

    @PostMapping("/modif/noms")
    public void modifierUtilisateur(@RequestBody modifRequest request) {
        try {
            Utilisateur UtilSelectionné = utilisateurRepository.findById(request.id())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            UtilSelectionné.setNom(request.nom());
            UtilSelectionné.setPrenom(request.prenom());
            utilisateurRepository.save(UtilSelectionné);
        } catch(Exception e) {

        }
    }

    @PostMapping("/valider/mot_de_passe")
    public boolean validerMotDePasse(@RequestBody passwordRequest request) {
        try {
            Utilisateur UtilSelectionné = utilisateurRepository.findById(request.id())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            if(passwordEncoder.matches(request.mot_de_passe(), UtilSelectionné.getPassword())) {
                return true;
            }

        } catch(Exception e) {

        }
        return false;
    }

    @PostMapping("/modif/mot_de_passe")
    public void modifierMotDePasse(@RequestBody passwordRequest request) {
        try {
            Utilisateur UtilSelectionné = utilisateurRepository.findById(request.id())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            UtilSelectionné.setMot_de_passe(passwordEncoder.encode(request.mot_de_passe()));
            utilisateurRepository.save(UtilSelectionné);
        } catch(Exception e) {

        }
    }
    private record modifRequest(
            Long id,
            String nom ,
            String prenom
    ) {
    }

    private record passwordRequest(
            Long id,
            String mot_de_passe
    ) {
    }
}
