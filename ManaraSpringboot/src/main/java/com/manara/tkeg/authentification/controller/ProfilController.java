package com.manara.tkeg.authentification.controller;

import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.authentification.service.ProfilParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.SmartValidator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class ProfilController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    UtilisateurRepository repository;

    @Autowired
    private SmartValidator validator;

    @GetMapping("/profil")
    @PreAuthorize("isAuthenticated()")
    public String pageProfilParent(Model model, @AuthenticationPrincipal UserDetails user){
        Optional<Utilisateur> profil = repository.findUtilisateurByCourriel(user.getUsername());
        if(profil.isPresent()) {
                model.addAttribute("userEmail", profil.get().getUsername());
                model.addAttribute("userName", profil.get().getNom());
                model.addAttribute("userFirstName", profil.get().getPrenom());
                model.addAttribute("userVerif", profil.get().getCompte_verifie()?"Oui":"Non");
                model.addAttribute("userDateCrea", profil.get().getDate_de_creation());
                model.addAttribute("userDateModif", profil.get().getDate_de_modification());
                model.addAttribute("userRole", profil.get().getRole());
                return "profil";
        }
        return "redirect:/";
    }

    @GetMapping("/profil/modifier/noms")
    @PreAuthorize("isAuthenticated()")
    public String pageChangerNom(Model model, @AuthenticationPrincipal UserDetails user) {
        Optional<Utilisateur> profil = repository.findUtilisateurByCourriel(user.getUsername());

        if (profil.isPresent()) {
            model.addAttribute("user", profil.get());
            return "form_changer_noms.html";
        }

        return "redirect:/";
    }

    @PostMapping("/profil/modifier/noms")
    @PreAuthorize("isAuthenticated()")
    public String changerNom(@RequestParam("nom") String nom,
                             @RequestParam("prenom") String prenom,
                             @AuthenticationPrincipal UserDetails user,
                             RedirectAttributes redirectAttributes,
                             Model model) {
        Optional<Utilisateur> profilO = repository.findUtilisateurByCourriel(user.getUsername());
        if (profilO.isPresent()) {
            Utilisateur profil = profilO.get();

            profil.setNom(nom);
            profil.setPrenom(prenom);

            BindingResult bindingResult = new BeanPropertyBindingResult(profil, "user");
            validator.validate(profil, bindingResult);

            if (bindingResult.hasErrors()) {
                model.addAttribute("org.springframework.validation.BindingResult.user", bindingResult);
                model.addAttribute("user", profil);
                return "form_changer_noms";
            }


            repository.save(profil);
            redirectAttributes.addFlashAttribute("message", "Changement de noms effectué avec succès.");
            return "redirect:/profil";
        }
        return "redirect:/";
    }

    @GetMapping("/profil/modifier/mot_de_passe")
    @PreAuthorize("isAuthenticated()")
    public String pageChangerMDP(Model model, @AuthenticationPrincipal UserDetails user) {
        Optional<Utilisateur> profil = repository.findUtilisateurByCourriel(user.getUsername());

        if (profil.isPresent()) {
            model.addAttribute("user", profil.get());
            return "form_changer_mdp";
        }

        return "redirect:/";
    }

    @PostMapping("/profil/modifier/mot_de_passe")
    @PreAuthorize("isAuthenticated()")
    public String changerMotDePasse(@RequestParam("ancient") String ancient,
                                    @RequestParam("nouveau") String nouveau,
                                    @RequestParam("confirm") String confirm,
                                    @AuthenticationPrincipal UserDetails user,
                                    RedirectAttributes redirectAttributes,
                                    Model model) {
        Optional<Utilisateur> profilO = repository.findUtilisateurByCourriel(user.getUsername());
        if (profilO.isPresent()) {
            Utilisateur profil = profilO.get();

            if(!passwordEncoder.matches(ancient, profil.getMot_de_passe())) {
                model.addAttribute("erreur", "Votre mot de passe actuel ne correspond pas à celui que vous avez entré.");
                model.addAttribute("user", profil);
                return "form_changer_mdp";
            }

            if(!nouveau.equals(confirm)) {
                model.addAttribute("erreur", "Les mots de passe ne correspondent pas.");
                model.addAttribute("user", profil);
                return "form_changer_mdp";
            }
            Utilisateur profilTest = new Utilisateur(profil);
            profilTest.setMot_de_passe(nouveau);

            BindingResult bindingResult = new BeanPropertyBindingResult(profilTest, "user");
            validator.validate(profilTest, bindingResult);

            if (bindingResult.hasErrors()) {
                model.addAttribute("org.springframework.validation.BindingResult.user", bindingResult);
                model.addAttribute("user", profilTest);
                return "form_changer_mdp";
            }
            profil.setMot_de_passe(passwordEncoder.encode(nouveau));

            repository.save(profil);
            redirectAttributes.addFlashAttribute("message", "Changement de mot de passe effectué avec succès.");
            return "redirect:/profil";
        }
        return "redirect:/";
    }
}
