package com.manara.tkeg.communication.model;

import com.manara.tkeg.authentification.model.Utilisateur;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "conversation")
public class Conversation {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    // comme cela id est à la fois la primary key et la foreign key
    @Setter
    @Getter
    @MapsId
    @OneToOne
    @JoinColumn(name = "id")
    private Interaction interaction;
    // état possible de Type_conv : ("privé", "activité");
    @Setter
    @Getter
    @Column(length = 64, nullable = false)
    private String Type_conv = "activite";

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "activite_id", nullable = true)
    private Activit activite;

    @Setter
    @Getter
    @Column(nullable = false)
    private Boolean est_active;

    public Conversation() {}
    // se sert de ce constructeur comme modéle de donnée à envoyer vers la base de donnée
    public Conversation(Interaction inte) {
        this.interaction = inte;
        this.est_active = true;
    }
}
