package com.manara.tkeg.communication.model;

import com.manara.tkeg.authentification.model.Utilisateur;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "interactions")
public class Interaction {
    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "auteur_id")
    private Utilisateur auteur_id;

    @Setter
    @Getter
    @Column(length = 64, nullable = false)
    private String sujet;

    // À remplacer par un ENUM
    // état possible de statut : ("envoyé", "échec", "ouvert", "a suivre", "resolu");
    @Setter
    @Getter
    @Column(nullable = false)
    private String statut = "ouvert";

    // état possible de type_interaction : ("Mail", "Notification", "Conversation");
    @Setter
    @Getter
    @Column(nullable = false)
    private String type_interaction = "conversation";

    @Setter
    @Getter
    @Column(nullable = false)
    private Instant date_de_creation;

    @Setter
    @Getter
    @Column(nullable = true)
    private Instant date_de_modification;


    public Interaction() {

    }
    // se sert de ce constructeur comme modéle de donnée à envoyer vers la base de donnée
    public Interaction(Utilisateur auteur_id) {
        this.auteur_id = auteur_id;
        this.date_de_creation = Instant.now();
        this.type_interaction = "CONVERSATION";
        this.statut = "OUVERT";
        this.sujet = "PARLER";
    }

    public Interaction(Integer id, Utilisateur auteur_id, String sujet, String statut, String type_interaction, Instant date_de_creation, Instant date_de_modification) {
        this.id = id;
        this.auteur_id = auteur_id;
        this.sujet = sujet;
        this.statut = statut;
        this.type_interaction = type_interaction;
        this.date_de_creation = date_de_creation;
        this.date_de_modification = date_de_modification;
    }
}
