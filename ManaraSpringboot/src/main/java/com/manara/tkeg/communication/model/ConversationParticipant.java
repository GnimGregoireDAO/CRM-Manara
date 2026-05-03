package com.manara.tkeg.communication.model;

import com.manara.tkeg.authentification.model.Utilisateur;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "conversation_participant")
public class ConversationParticipant {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "conversation_id")
    private Conversation conversation;

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "utiilisateur_id")
    private Utilisateur utilisateur;
    // doit être false
    // état possible de role : ("membre", "admin");
    @Setter
    @Getter
    @Column(length = 64, nullable = true)
    private String role = "membre";
    // doit être false
    @Setter
    @Getter
    @Column(length = 64, nullable = true)
    private Long dernier_message_lu_id;
    // doit être false
    @Setter
    @Getter
    @Column(length = 64, nullable = true)
    private Instant date_adhesion;

    public ConversationParticipant() {}
    // se sert de ce constructeur comme modéle de donnée à envoyer vers la base de donnée
    public ConversationParticipant(Utilisateur utilisateur_id, Conversation conv) {
        this.utilisateur = utilisateur_id;
        this.date_adhesion = Instant.now();
        this.dernier_message_lu_id = 0L;
        this.role = "MEMBRE";
        this.conversation = conv;
    }
}
