package com.manara.tkeg.communication.repository;

import com.manara.tkeg.communication.model.Conversation;
import com.manara.tkeg.communication.model.ConversationParticipant;
import com.manara.tkeg.communication.model.MessageConversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ConversationParticipantRepository extends JpaRepository<ConversationParticipant, Long> {

}
