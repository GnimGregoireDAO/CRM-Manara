package com.manara.tkeg.authentification.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


/**
 * Contrôleur du tableau de bord administrateur.
 */
@Controller
public class AdminController {

    @GetMapping("/admin")
    public String adminDashboard(Model model) {

        return "admin";
    }
}
