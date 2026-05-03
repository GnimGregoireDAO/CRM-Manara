package com.manara.tkeg.authentification.controller;

import com.manara.tkeg.gestion.model.Parent;
import com.manara.tkeg.gestion.repository.ParentRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

    @GetMapping("/connexion")
    public String connexion() {
        return "connexion";
    }
}
