package com.manara.tkeg.authentification.service;

import com.manara.tkeg.authentification.model.Role;
import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.gestion.model.Administrateur;
import com.manara.tkeg.gestion.model.Animateur;
import com.manara.tkeg.gestion.model.Parent;
import com.manara.tkeg.gestion.repository.AdministrateurRepository;
import com.manara.tkeg.gestion.repository.AnimateurRepository;
import com.manara.tkeg.gestion.repository.ParentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UtilisateurService implements UserDetailsService {
    private final UtilisateurRepository utilisateurRepository;
    private final AnimateurRepository animateurRepository;
    private final ParentRepository parentRepository;
    private final AdministrateurRepository administrateurRepository;

    public Utilisateur enregistrer(Utilisateur utilisateur) {
        Utilisateur retour = utilisateurRepository.save(utilisateur);

        if (utilisateur.getRole().equals(Role.ANIMATEUR)) {
            animateurRepository.findByUtilisateurId(retour.getId()).orElseGet(() -> {
                Animateur animateur = new Animateur();
                animateur.setUtilisateur(retour);
                return animateurRepository.save(animateur);
            });
        }

        if (utilisateur.getRole().equals(Role.PARENT)) {
            parentRepository.findByUtilisateurId(retour.getId()).orElseGet(() -> {
                Parent parent = new Parent();
                parent.setUtilisateur(retour);
                return parentRepository.save(parent);
            });
        }

        if (utilisateur.getRole().equals(Role.ADMIN)) {
            administrateurRepository.findByUtilisateurId(retour.getId()).orElseGet(() -> {
                Administrateur administrateur = new Administrateur();
                administrateur.setUtilisateur(retour);
                return administrateurRepository.save(administrateur);
            });
        }

        return retour;
    }

    @Override
    public UserDetails loadUserByUsername(String courriel) throws UsernameNotFoundException {
        return utilisateurRepository.findUtilisateurByCourriel(courriel)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + courriel));
    }

    public List<Utilisateur> getAllUtilisateur(){
        return utilisateurRepository.findAll();
    }
}