package com.manara.tkeg.communication.repository;

import com.manara.tkeg.communication.model.Mail;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MailRepository extends CrudRepository<Mail, Integer> {

}
