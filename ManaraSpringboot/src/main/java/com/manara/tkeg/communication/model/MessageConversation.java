package com.manara.tkeg.communication.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "message_conversation")
public class MessageConversation {
    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "conversation_id", nullable = true)
    private Conversation conversation;

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "conversation_participant_id", nullable = true)
    @JsonIgnoreProperties("conversation_id")
    private ConversationParticipant conversationParticipant;

    @Setter
    @Getter
    @Column(length = 50, nullable = false)
    private String contenu;

    // état possible de type_contenu : ("texte", "image", "fichier", "système");
    @Setter
    @Getter
    @Column(length = 64, nullable = false)
    private String type_contenu = "texte";

    @Setter
    @Getter
    @Column(nullable = false)
    private Boolean modifie;

    @Setter
    @Getter
    @Column(nullable = false)
    private Boolean supprime;

    @Setter
    @Getter
    @Column(nullable = false)
    private Instant cree_le;

    public MessageConversation() {}
    // se sert de ce constructeur comme modéle de donnée à envoyer vers la base de donnée
    public MessageConversation(Conversation conv, ConversationParticipant receiver, String contenu) {
        this.conversation = conv;
        this.cree_le = Instant.now();
        this.modifie = false;
        this.supprime = false;
        this.type_contenu = "TEXTE";
        this.conversationParticipant = receiver;
        this.contenu = contenu;
    }
}
