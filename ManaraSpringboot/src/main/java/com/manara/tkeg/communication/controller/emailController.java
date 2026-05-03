package com.manara.tkeg.communication.controller;

import com.manara.tkeg.authentification.service.ProfilParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class emailController {

    @Autowired
    ProfilParentService service;

    @Autowired
    private JavaMailSender mailSender;

    @GetMapping("/pageEmail")
    public String afficherPage(Model model, Authentication authentication) {
        model.addAttribute("userName", extractUsername(authentication));
        return "page_email";
    }

    @PostMapping("/envoyerEmail")
    public String sendEmail(@RequestParam String content, @RequestParam String subject, @RequestParam String email, Model model, Authentication authentication) {
        SimpleMailMessage message = new SimpleMailMessage();

        //message.setFrom(user.getUsername()); // application properties s'occupe de ceci apparement
        // a qui je l'envoie
        message.setTo(email); // Sending to Google
        message.setSubject(subject);
        message.setText(content);

        mailSender.send(message);
        model.addAttribute("userName", extractUsername(authentication));
        return "page_email";
    }

    private String extractUsername(Authentication authentication) {
        if (authentication == null || authentication.getPrincipal() == null) {
            return "invité";
        }

        Object principal = authentication.getPrincipal();
        if (principal instanceof org.springframework.security.core.userdetails.UserDetails userDetails) {
            return userDetails.getUsername();
        }

        if (principal instanceof OAuth2User oauth2User) {
            String email = oauth2User.getAttribute("email");
            if (email != null && !email.isBlank()) {
                return email;
            }
        }

        return authentication.getName();
    }

}
