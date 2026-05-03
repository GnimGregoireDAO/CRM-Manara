package com.manara.tkeg.authentification.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "adresse")
public class Adresse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    @Enumerated(EnumType.STRING)
    private TypeAdresse type;

    private String noCivique;

    @Column(nullable = true)
    private String appartement;

    private String rue;

    private String ville;

    private String province;

    private String codePostal;

    private String pays;

    private Instant creeLe;

    private Instant modifieLe;
}