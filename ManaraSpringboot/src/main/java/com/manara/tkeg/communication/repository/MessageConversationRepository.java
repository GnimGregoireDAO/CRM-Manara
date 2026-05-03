package com.manara.tkeg.communication.repository;


import com.manara.tkeg.communication.model.MessageConversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageConversationRepository extends JpaRepository<MessageConversation, Long> {

}
