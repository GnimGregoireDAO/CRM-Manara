package com.manara.tkeg.authentification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

    @GetMapping("/")
    public String pageAccueil (){
        return "index";
    }

    @GetMapping("/activite")
    public String pageActivite (){
        return "activite";
    }
}
