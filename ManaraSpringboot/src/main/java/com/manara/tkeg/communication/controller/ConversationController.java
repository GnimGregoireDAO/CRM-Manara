package com.manara.tkeg.communication.controller;

import com.manara.tkeg.authentification.controller.AuthApiController;
import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.authentification.repository.UtilisateurRepository;
import com.manara.tkeg.authentification.service.UtilisateurService;
import com.manara.tkeg.communication.model.Conversation;
import com.manara.tkeg.communication.model.ConversationParticipant;
import com.manara.tkeg.communication.model.Interaction;
import com.manara.tkeg.communication.model.MessageConversation;
import com.manara.tkeg.communication.repository.ConversationParticipantRepository;
import com.manara.tkeg.communication.service.ConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/communication")
@RequiredArgsConstructor
public class ConversationController {

    private final ConversationService conversationService;

    private final UtilisateurRepository utilisateurRepository;

    private final ConversationParticipantRepository conversationParticipantRepository;

    // step 1
    @PostMapping("/envoyer")
    public ResponseEntity<?> envoyer(@RequestBody envoyerRequest request) {

        // envoie de message à un autre
            // 1. création d'un interaction
        try {
            Utilisateur InteractionCreator = utilisateurRepository.findById(request.senderId())
                    .orElseThrow(() -> new RuntimeException("User not found"));


            Interaction interactionSav = new Interaction(
                    InteractionCreator
            );
            // 2. création d'une conversation
            conversationService.enregistrerInteraction(interactionSav);

            Conversation conversationSav = new Conversation(interactionSav);

            conversationService.enregistrerConversation(conversationSav);
            // 3. création de conversationParticipant
            // 3.1 prendre le Participant dans la base de donnée à partir de l'id recu par angular
            Utilisateur userToAdd = utilisateurRepository.findById(request.receiverId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // 3.2 crée le participant
            ConversationParticipant participant = new ConversationParticipant(userToAdd, conversationSav);

            // 3.3 sauvegarder le participant
            ConversationParticipant participantSav = conversationService.enregistrerParticipant(participant);

            // 4. création de messageConversation
            MessageConversation messageSauvegarde = conversationService.enregistrer(
                new MessageConversation(
                        conversationSav,
                        participantSav,
                        request.contenu()
                )
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "message", "Envoie réussi."

            ));
        } catch (DataIntegrityViolationException e) {
            e.printStackTrace(); // donne l'erreur exacte sur de le debug tools
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/messages")
    public List<MessageConversation> getAll() {
        return conversationService.getAllMessages();
    }
    // donner recu de angular
    private record envoyerRequest(
            Long senderId,
            Long receiverId,
            String contenu
    ) {
    }

}
