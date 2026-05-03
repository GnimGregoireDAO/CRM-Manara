package com.manara.tkeg.gestion.service;

import com.manara.tkeg.gestion.model.Activite;
import com.manara.tkeg.gestion.model.Administrateur;
import com.manara.tkeg.gestion.model.Animateur;
import com.manara.tkeg.gestion.repository.ActiviteRepository;
import com.manara.tkeg.gestion.repository.AdministrateurRepository;
import com.manara.tkeg.gestion.repository.AnimateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor
public class ActiviteService {
    @Autowired
    ActiviteRepository activiteRepository;

    @Autowired
    AnimateurRepository animateurRepository;

    @Autowired
    AdministrateurRepository administrateurRepository;

    public Activite creerActivite(Long idUtil, Activite activite) {
        Animateur animateur = animateurRepository.findByUtilisateurId(idUtil).orElseThrow(() -> new RuntimeException("Animateur not found with id: " + idUtil));
        activite.setAnimateur(animateur);
        animateur.addActivite(activite);

        return activiteRepository.save(activite);
    }

    public List<Activite> getActivitesByAnimateur(Long idUtilisateur) {
        Animateur animateur = animateurRepository.findByUtilisateurId(idUtilisateur).orElseThrow(() -> new RuntimeException("Aucun profil Animateur trouvé"));
        return animateur.getActivites();
    }

    public List<Activite> listerToutesLesActivites() {
        return activiteRepository.findAll(Sort.by(Sort.Direction.ASC, "dateDebut"));
    }

    public List<Activite> getActivitesByAdministrateur(Long idUtilisateurAdmin) {
        return activiteRepository.findByAdministrateurUtilisateurId(idUtilisateurAdmin);
    }

    public Activite creerActiviteParAdministrateur(Long idUtilisateurAdmin, Activite activite) {
        activite.setAdministrateur(null);
        if (activite.getPlacesOccupees() == null) {
            activite.setPlacesOccupees(0);
        }
        return activiteRepository.save(activite);
    }

    public Activite modifierActiviteParAdministrateur(Long idUtilisateurAdmin, Long activiteId, Activite payload) {
        Activite activite = activiteRepository.findById(activiteId)
                .orElseThrow(() -> new RuntimeException("Activité introuvable"));

        if (activite.getAdministrateur() == null
                || activite.getAdministrateur().getUtilisateur() == null
                || !Objects.equals(activite.getAdministrateur().getUtilisateur().getId(), idUtilisateurAdmin)) {
            throw new AccessDeniedException("Vous ne pouvez modifier que vos activités.");
        }

        activite.setTitre(payload.getTitre());
        activite.setDescription(payload.getDescription());
        activite.setLieu(payload.getLieu());
        activite.setDateDebut(payload.getDateDebut());
        activite.setDateFin(payload.getDateFin());
        activite.setFrais(payload.getFrais());
        activite.setPlacesMax(payload.getPlacesMax());

        if (payload.getAnimateur() != null) {
            activite.setAnimateur(payload.getAnimateur());
        }

        return activiteRepository.save(activite);
    }

    public void supprimerActiviteParAdministrateur(Long idUtilisateurAdmin, Long activiteId) {
        Activite activite = activiteRepository.findById(activiteId)
                .orElseThrow(() -> new RuntimeException("Activité introuvable"));

        if (activite.getAdministrateur() == null
                || activite.getAdministrateur().getUtilisateur() == null
                || !Objects.equals(activite.getAdministrateur().getUtilisateur().getId(), idUtilisateurAdmin)) {
            throw new AccessDeniedException("Vous ne pouvez supprimer que vos activités.");
        }

        activiteRepository.delete(activite);
    }
}
