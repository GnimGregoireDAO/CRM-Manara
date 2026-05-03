package com.manara.tkeg.gestion.controller;

import com.manara.tkeg.gestion.model.Enfant;
import com.manara.tkeg.gestion.repository.PageEnfantRepository;
import com.manara.tkeg.gestion.service.EnfantNotFoundExeption;
import com.manara.tkeg.gestion.service.PageEnfantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.List;

//@Controller
@RestController
@RequestMapping("api/enfants")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class pageEnfantController {

    @Autowired
    PageEnfantService service;

    @GetMapping
    public List<Enfant> getAll(){
        return service.afficherEnfants();
    }

    @PostMapping("/save")
    public Enfant addEnfant(@Valid @RequestBody Enfant enfant, @RequestParam("parentId") Long parentId) throws IOException {
        // In a RestController, we return the object or a ResponseEntity, not a redirect string
        return service.SauvegarderEnfant(enfant, parentId);
    }


    /*@PostMapping("/save")
    public Enfant addEnfant(@RequestBody Enfant enfant, @RequestParam("userId") Long userId) throws IOException {
        return service.SauvegarderEnfant(enfant, userId);
    }*/

    @GetMapping("/enfants")
    public String printEnfants(Model model){
        model.addAttribute("enfants",  service.afficherEnfants());
        return "page_enfants";
    }

//    @GetMapping("/enfants/new")
//    public String pageEnfantForm(Model model){
//        model.addAttribute("ajouterEnfant", new Enfant());
//        return "page_enfants_form";
//    }

    @GetMapping("/enfants/new") // This is the URL you use in <a th:href>
    public String pageEnfantForm(Model model){
        model.addAttribute("ajouterEnfant", new Enfant()); // The key is 'ajouterEnfant'
        return "page_enfants_form"; // This is the name of your .html file
    }

    @PostMapping("/enfants/save")
    public String addEnfant(@Valid @RequestBody Enfant enfant, @RequestParam("userId") Long parentId, BindingResult bindingResult, RedirectAttributes redirectAttributes,
                            Model model
    ) throws IOException {
        if(bindingResult.hasErrors()){
            //si erreur, reset le formulaire
            return "page_enfants_form";
        }
        try{
            redirectAttributes.addFlashAttribute("message", "enfant: "+ enfant.getNom()+" sauvegarder");
            model.addAttribute("enfants", service.SauvegarderEnfant(enfant, parentId));

            return "redirect:/enfants";
        }

        catch (IllegalArgumentException ex){
            redirectAttributes.addFlashAttribute("message", "Le profil de l'enfant est enregistré avec succès.");
            return "redirect:/page_enfants_form";
        }

    }

    /*@GetMapping("/enfants/delete/{id}")
    public String supprimerEnfant(@PathVariable Integer id, RedirectAttributes redirectAttributes){
        try{
            System.out.println("id : " + id);
            service.supprimerEnfant(id);
            redirectAttributes.addFlashAttribute("message",
                    "L'enfant avec l'ID " + id + "a été supprimé avec succès");
        }catch (EnfantNotFoundExeption exeption){
            redirectAttributes.addFlashAttribute("message", "On ne peut pas trouver un le profil de l'enfant avec l'id " + id);
        }
        System.out.println("Suppression");
        return "redirect:/enfants";
    }*/

    @DeleteMapping("/{id}")  // ← DELETE, pas GET
    public ResponseEntity<?> supprimerEnfant(@PathVariable Integer id) {
        try {
            service.supprimerEnfant(id);
            return ResponseEntity.ok().body("{\"message\": \"Supprimé avec succès\"}");
        } catch (EnfantNotFoundExeption e) {
            return ResponseEntity.status(404).body("{\"message\": \"" + e.getMessage() + "\"}");
        }
    }

    @GetMapping("/parent/{parentId}")
    public List<Enfant> getEnfantsByParent(@PathVariable Long parentId) {
        return service.afficherEnfantsParParent(parentId);
    }

    @GetMapping("/all")
    public List<Enfant> getMyChildren(@RequestParam("parentId") Long userIdFromAngular) {
        // Even though Angular calls it 'parentId', we treat it as 'userId' and translate it
        return service.findEnfantsByUtilisateurId(userIdFromAngular);
    }

}
