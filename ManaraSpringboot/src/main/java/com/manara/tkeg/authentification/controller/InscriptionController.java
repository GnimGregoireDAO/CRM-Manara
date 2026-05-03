package com.manara.tkeg.authentification.controller;

import com.manara.tkeg.authentification.model.Role;
import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.authentification.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.SmartValidator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.naming.Binding;

@Controller
public class InscriptionController {
    @Autowired
    UtilisateurService service;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private SmartValidator validator;

    @GetMapping("/inscription")
    public String showRegisterForm(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "inscription";
    }

    @PostMapping("/inscription/new")
    public String processRegister(@RequestParam("email") String email,
                                  @RequestParam("nom") String nom,
                                  @RequestParam("prenom") String prenom,
                                  @RequestParam("password") String password,
                                  @RequestParam("confirm_password") String confirm_password,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        if(!password.equals(confirm_password)) {
            model.addAttribute("erreur", "Les mots de passe ne correspondent pas.");
            model.addAttribute("utilisateur", new Utilisateur(nom, prenom, email, null));
            return "inscription";
        }

        try {
            Utilisateur utilisateurtest = new Utilisateur(nom, prenom, email, password);

            BindingResult bindingResult = new BeanPropertyBindingResult(utilisateurtest, "utilisateur");
            validator.validate(utilisateurtest, bindingResult);

            if(bindingResult.hasErrors()) {
                model.addAttribute("org.springframework.validation.BindingResult.utilisateur", bindingResult);
                model.addAttribute("utilisateur", utilisateurtest);
                return "inscription";
            }

            // Utilisateur encodé, si il passe binding results
            Utilisateur utilisateur = new Utilisateur(nom, prenom, email, passwordEncoder.encode(password));

            service.enregistrer(utilisateur);
            redirectAttributes.addFlashAttribute("message", "Inscription réussie.");
            return "redirect:/connexion";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("erreur", "Cette adresse courriel est déjà utilisée.");
            model.addAttribute("utilisateur", new Utilisateur(nom, prenom, email, null));
            return "inscription";
        } catch (Exception e) {
            model.addAttribute("utilisateur", new Utilisateur(nom, prenom, email, null));
            model.addAttribute("erreur", "Une erreur inattendue est survenue.");
            return "inscription";
        }
    }
}
