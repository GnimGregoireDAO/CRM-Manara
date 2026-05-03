package com.manara.tkeg.gestion.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "activite")
public class Activite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "animateur_id")
    private Animateur animateur;

    @ManyToOne
    @JoinColumn(name = "administrateur_id")
    private Administrateur administrateur;

    @NotBlank(message="Ce champ ne peut pas être vide.")
    @Column(length=64, nullable = false)
    private String titre;

    @NotBlank(message="Ce champ ne peut pas être vide.")
    @Column(length=1024, nullable = false)
    private String description;

    @NotBlank(message="Ce champ ne peut pas être vide.")
    @Column(length=64, nullable = false)
    private String lieu;

    @NotNull(message = "Ce champ ne peut pas être vide.")
    @Column(nullable = false)
    private Instant dateDebut;

    @NotNull(message = "Ce champ ne peut pas être vide.")
    @Column(nullable = false)
    private Instant dateFin;

    @NotNull(message = "Ce champ ne peut pas être vide.")
    @DecimalMin(value = "0.00", message = "Les frais ne peuvent pas être négatifs.")
    @Column(nullable = false)
    private BigDecimal frais;

    @NotNull(message = "Ce champ ne peut pas être vide.")
    @Min(value = 1, message = "Il doit y avoir au moins 1 place disponible.")
    @Column(nullable = false)
    private Integer placesMax;

    @Column(nullable = false)
    private Integer placesOccupees = 0;

    @Enumerated(EnumType.STRING)
    private StatutActivite statut;

    private Instant creeLe;

    private Instant modifieLe;

    @OneToMany(mappedBy = "activite", cascade = CascadeType.ALL)
    private List<Inscription> inscriptions = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.creeLe = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.modifieLe = Instant.now();
    }
}
