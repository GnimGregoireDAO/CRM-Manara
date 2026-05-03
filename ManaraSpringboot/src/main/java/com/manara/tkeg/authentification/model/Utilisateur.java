package com.manara.tkeg.authentification.model;


import com.manara.tkeg.gestion.model.Animateur;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.Arrays;
import java.util.Objects;
import java.util.Collection;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "utilisateur")
public class Utilisateur implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Ce champ ne peut pas être vide.")
    @Column(length=64, nullable = false)
    private String nom;

    @NotBlank(message="Ce champ ne peut pas être vide.")
    @Column(length=64, nullable = false)
    private String prenom;

    @NotBlank(message="Ce champ ne peut pas être vide.")
    @Email(message="Ce champ doit contenir une adresse courriel valide.")
    @Column(length=128, nullable = false, unique = true)
    private String courriel;

    @NotBlank(message="Ce champ ne peut pas être vide.")
    @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères.")
        @Pattern(
            regexp = "(^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$)|(^\\$2[aby]?\\$.{56}$)",
            message = "Le mot de passe doit contenir au moins une lettre majuscule, une lettre minuscule, un chiffre et un caractère spécial."
        )
    @Column(length=256, nullable = false)
    private String mot_de_passe;

    @Column(nullable = false)
    private Boolean compte_actif;

    @Column(nullable = false)
    private Boolean compte_verifie;

    @Column(nullable = false)
    private Instant date_de_creation;

    @Column(nullable = true)
    private Instant date_de_modification;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // Pour création par utilisateur
    public Utilisateur(String nom, String prenom, String courriel, String mot_de_passe) {
        this.nom = nom;
        this.prenom = prenom;
        this.courriel = courriel;
        this.mot_de_passe = mot_de_passe;
        this.compte_actif = true;
        this.compte_verifie = false;
        this.date_de_creation = Instant.now();
        this.date_de_modification = null;
        this.role = Role.PARENT;
    }

    // Pour validation Password (modification)
    public Utilisateur(Utilisateur user) {
        this.nom = user.nom;
        this.prenom = user.prenom;
        this.courriel = user.courriel;
        this.mot_de_passe = user.mot_de_passe;
        this.compte_actif = user.compte_actif;
        this.compte_verifie = user.compte_verifie;
        this.date_de_creation = user.date_de_creation;
        this.date_de_modification = user.date_de_modification;
        this.role = user.role;
    }

    // Pour création par Admin
    public Utilisateur(String nom, String prenom, String courriel, String mot_de_passe, Role role) {
        this.nom = nom;
        this.prenom = prenom;
        this.courriel = courriel;
        this.mot_de_passe = mot_de_passe;
        this.compte_actif = true;
        this.compte_verifie = false;
        this.date_de_creation = Instant.now();
        this.date_de_modification = null;
        this.role = role;
    }

    public List<Role> afficherRole() {
        return Arrays.asList(Role.values());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getUsername() {
        return courriel;
    }

    @Override
    public String getPassword() {
        return mot_de_passe;
    }

    @Override
    public boolean isEnabled() {
        return compte_actif;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setNom(String nom) {
        if(!Objects.equals(this.nom, nom)) {
            this.date_de_modification = Instant.now();
        }
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        if(!Objects.equals(this.prenom, prenom)) {
            this.date_de_modification = Instant.now();
        }
        this.prenom = prenom;
    }

    public void setCourriel(String courriel) {
        if(!Objects.equals(this.courriel, courriel)) {
            this.date_de_modification = Instant.now();
        }
        this.courriel = courriel;
    }

    public void setMot_de_passe(String mot_de_passe) {
        if(!Objects.equals(this.mot_de_passe, mot_de_passe)) {
            this.date_de_modification = Instant.now();
        }
        this.mot_de_passe = mot_de_passe;
    }

    public void setCompte_actif(Boolean compte_actif) {
        if(!Objects.equals(this.compte_actif, compte_actif)) {
            this.date_de_modification = Instant.now();
        }
        this.compte_actif = compte_actif;
    }

    public void setCompte_verifie(Boolean compte_verifie) {
        if(!Objects.equals(this.compte_verifie, compte_verifie)) {
            this.date_de_modification = Instant.now();
        }
        this.compte_verifie = compte_verifie;
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }
}
