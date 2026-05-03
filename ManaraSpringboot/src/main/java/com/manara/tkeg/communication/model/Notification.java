package com.manara.tkeg.communication.model;

import com.manara.tkeg.authentification.model.Utilisateur;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "notifications")
public class Notification {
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

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

    @Setter
    @Getter
    @Column(length = 50, nullable = false)
    private String Contenu;

    // etat possible de type_notif : ("info", "avertissement", "inscription", "paiement");
    @Setter
    @Getter
    @Column(nullable = false)
    private String type_notif = "info";

    @Setter
    @Getter
    @Column(length = 255, nullable = true)
    private String lien_url;

    @Setter
    @Getter
    @Column(nullable = false)
    private Boolean lu;

    @Setter
    @Getter
    @Column(length = 30)
    private Instant date_lecture;

}
