package com.manara.tkeg.communication.repository;

import org.junit.jupiter.api.Test;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@Rollback(false)
class NotificationRepositoryTest {

    @Autowired
    NotificationRepository notificationRepository;

    @Test
    public void testAccessDataBase() {

    }
}