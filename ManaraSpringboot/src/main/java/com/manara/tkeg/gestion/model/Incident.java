package com.manara.tkeg.gestion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "incident")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "activite_id", nullable = false)
    private Activite activite;

    @OneToOne
    @JoinColumn(name = "animateur_id", nullable = false)
    private Animateur animateur;

    @OneToMany(mappedBy = "incident", cascade = CascadeType.ALL)
    private List<Enfant> enfants = new ArrayList<>();

    private String titre;

    private String description;

    @Enumerated(EnumType.STRING)
    private TypeIncident gravite;

    @Enumerated(EnumType.STRING)
    private EtatIncident statut;

    private ZonedDateTime dateIncident;

    private Instant creeLe;

    private Instant modifieLe;
}
