package com.manara.tkeg.communication.service;

import com.manara.tkeg.authentification.model.Utilisateur;
import com.manara.tkeg.communication.model.Conversation;
import com.manara.tkeg.communication.model.ConversationParticipant;
import com.manara.tkeg.communication.model.Interaction;
import com.manara.tkeg.communication.model.MessageConversation;
import com.manara.tkeg.communication.repository.ConversationParticipantRepository;
import com.manara.tkeg.communication.repository.ConversationRepository;
import com.manara.tkeg.communication.repository.InteractionRepository;
import com.manara.tkeg.communication.repository.MessageConversationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ConversationService {

    @Autowired
    ConversationRepository conversationRepository;

    @Autowired
    MessageConversationRepository messageConversationRepository;

    @Autowired
    ConversationParticipantRepository conversationParticipantRepository;

    @Autowired
    InteractionRepository interactionRepository;

    public ConversationParticipant enregistrerParticipant(ConversationParticipant conversationParticipant) {
        ConversationParticipant retour = conversationParticipantRepository.save(conversationParticipant);

        return  retour;
    }

    public Conversation enregistrerConversation(Conversation conversation) {
        Conversation retour = conversationRepository.save(conversation);

        return  retour;
    }

    public Interaction enregistrerInteraction(Interaction interaction) {
        Interaction retour = interactionRepository.save(interaction);

        return  retour;
    }

    public MessageConversation enregistrer(MessageConversation messageConversation) {
        MessageConversation retour = messageConversationRepository.save(messageConversation);

        return retour;
    }

    public List<MessageConversation> getAllMessages(){
        return messageConversationRepository.findAll();
    }
}
