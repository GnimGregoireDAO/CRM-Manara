package com.manara.tkeg.communication.repository;

import com.manara.tkeg.communication.model.Notification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationRepository extends CrudRepository<Notification, Integer> {

}
