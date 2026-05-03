package com.manara.tkeg.gestion.controller;

import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.gestion.model.Activite;
import com.manara.tkeg.gestion.model.Animateur;
import com.manara.tkeg.gestion.repository.AnimateurRepository;
import com.manara.tkeg.gestion.service.ActiviteService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class AnimateurController {
    @Autowired
    private Validator validator;

    @Autowired
    private ActiviteService activiteService;

    @Autowired
    private AnimateurRepository animateurRepository;

    @PreAuthorize("hasRole('ANIMATEUR')")
    @GetMapping("/activite/gestion")
    public String pageGestion (Model model, @AuthenticationPrincipal UserDetails user){
        Utilisateur userC = (Utilisateur) user;
        List<Activite> mesActivites = activiteService.getActivitesByAnimateur(userC.getId());
        model.addAttribute("mesActivites", mesActivites);
        return "gestion_activites";
    }

    @PreAuthorize("hasRole('ANIMATEUR')")
    @GetMapping("/activite/gestion/creation")
    public String afficherPageCreationActivite() {
        return "creation_activite";
    }

    @PreAuthorize("hasRole('ANIMATEUR')")
    @PostMapping("/activite/gestion/creation/new")
    public String processCreateActivite(
            @RequestParam(value = "titre", required = false) String titre,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "lieu", required = false) String lieu,
            @RequestParam(value = "dateDebut", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateDebutLocal,
            @RequestParam(value = "dateFin", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateFinLocal,
            @RequestParam(value = "frais", required = false) BigDecimal frais,
            @RequestParam(value = "placesMax", required = false) Integer placesMax,
            @AuthenticationPrincipal UserDetails user,
            Model model, RedirectAttributes redirectAttributes) {
        Utilisateur userC = (Utilisateur) user;
        try {
            Animateur animateur = animateurRepository.findByUtilisateurId(userC.getId()).orElseThrow(() -> new RuntimeException("Animateur non trouvé"));
            Instant dateDebut = dateDebutLocal != null ? dateDebutLocal.toInstant(ZoneOffset.UTC) : null;
            Instant dateFin = dateFinLocal != null ? dateFinLocal.toInstant(ZoneOffset.UTC) : null;

            Activite activiteTest = new Activite();
            activiteTest.setTitre(titre);
            activiteTest.setDescription(description);
            activiteTest.setLieu(lieu);
            activiteTest.setDateDebut(dateDebut);
            activiteTest.setDateFin(dateFin);
            activiteTest.setFrais(frais);
            activiteTest.setPlacesMax(placesMax);
            activiteTest.setAnimateur(animateur);

            BindingResult bindingResult = new BeanPropertyBindingResult(activiteTest, "activite");
            validator.validate(activiteTest, bindingResult);

            Map<String, String> erreursChamps = new java.util.HashMap<>();

            if (bindingResult.hasErrors()) {
                bindingResult.getFieldErrors().forEach(error ->
                        erreursChamps.put(error.getField(), error.getDefaultMessage())
                );
            }

            if (dateDebut != null && dateFin != null && dateDebut.isAfter(dateFin)) {
                erreursChamps.put("dateDebut", "La date de début ne peut pas être après la date de fin.");
            }

            if (!erreursChamps.isEmpty()) {
                model.addAttribute("erreursChamps", erreursChamps);
                return "creation_activite";
            }
            redirectAttributes.addFlashAttribute("message", "Création de l'activité réussie.");
            activiteService.creerActivite(userC.getId(), activiteTest);
            return "redirect:/activite/gestion";

        } catch (Exception e) {
            model.addAttribute("erreur", "Une erreur inattendue est survenue.");
            model.addAttribute("mesActivites", activiteService.getActivitesByAnimateur(userC.getId()));
            return "creation_activite";
        }
    }
}
