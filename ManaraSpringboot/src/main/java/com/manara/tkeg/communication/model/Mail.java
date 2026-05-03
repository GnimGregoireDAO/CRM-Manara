package com.manara.tkeg.communication.model;

import com.manara.tkeg.authentification.model.Utilisateur;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "mails")
public class Mail {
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

    @Setter
    @Getter
    @Column(length = 50, nullable = false)
    private Instant date_lecture;


}
