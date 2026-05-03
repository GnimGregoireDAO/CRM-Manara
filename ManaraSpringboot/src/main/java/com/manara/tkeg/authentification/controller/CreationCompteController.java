package com.manara.tkeg.authentification.controller;

import com.manara.tkeg.authentification.model.Role;
import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.prepost.PreAuthorize;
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

@Controller
public class CreationCompteController {
    @Autowired
    UtilisateurService service;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private SmartValidator validator;


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/creationCompte")
    public String showRegisterForm(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        model.addAttribute("listRole", new Utilisateur().afficherRole());
        return "creationCompte";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/creationCompte/new")
    public String processRegister(@RequestParam("email") String email,
                                  @RequestParam("nom") String nom,
                                  @RequestParam("prenom") String prenom,
                                  @RequestParam("password") String password,
                                  @RequestParam("confirm_password") String confirm_password,
                                  @RequestParam("role") Role role,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        if(!password.equals(confirm_password)) {
            model.addAttribute("erreur", "Les mots de passe ne correspondent pas.");
            model.addAttribute("utilisateur", new Utilisateur(nom, prenom, email, null, role));
            model.addAttribute("listRole", new Utilisateur().afficherRole());
            return "creationCompte";
        }

        try {
            Utilisateur utilisateurtest = new Utilisateur(nom, prenom, email, password, role);

            BindingResult bindingResult = new BeanPropertyBindingResult(utilisateurtest, "utilisateur");
            validator.validate(utilisateurtest, bindingResult);

            if(bindingResult.hasErrors()) {
                model.addAttribute("org.springframework.validation.BindingResult.utilisateur", bindingResult);
                model.addAttribute("utilisateur", utilisateurtest);
                return "creationCompte";
            }

            // Utilisateur encodé, si il passe binding results
            Utilisateur utilisateur = new Utilisateur(nom, prenom, email, passwordEncoder.encode(password), role);

            service.enregistrer(utilisateur);
            redirectAttributes.addFlashAttribute("message", "Création de compte réussie.");
            return "redirect:/";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("erreur", "Cette adresse courriel est déjà utilisée.");
            model.addAttribute("utilisateur", new Utilisateur(nom, prenom, email, null, role));
            model.addAttribute("listRole", new Utilisateur().afficherRole());
            return "creationCompte";
        } catch (Exception e) {
            model.addAttribute("utilisateur", new Utilisateur(nom, prenom, email, null, role));
            model.addAttribute("erreur", "Une erreur inattendue est survenue.");
            model.addAttribute("listRole", new Utilisateur().afficherRole());
            return "creationCompte";
        }
    }
}
