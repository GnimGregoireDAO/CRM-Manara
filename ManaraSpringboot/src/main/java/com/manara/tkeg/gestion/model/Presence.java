package com.manara.tkeg.gestion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "presence")
public class Presence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "enfant_id", nullable = false)
    private Enfant enfant;

    @ManyToOne(optional = false)
    @JoinColumn(name = "activite_id", nullable = false)
    private Activite activite;

    @ManyToOne(optional = false)
    @JoinColumn(name = "animateur_id", nullable = false)
    private Animateur animateur;

    @Enumerated(EnumType.STRING)
    private EtatPresence status;

    @Column(nullable = true)
    private String commentaire;

    private Instant creeLe;

    private Instant modifieLe;
}
