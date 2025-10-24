package com.emsi.notificationservice.service;

import com.emsi.notificationservice.dto.NotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationService {

    public void send(NotificationEvent event) {
        log.info("✅ Email envoyé à : {}", event.getEmail());
        log.info("📄 Sujet : {}", event.getSubject());
        log.info("📝 Message : {}", event.getMessage());
        // TODO : intégrer JavaMailSender plus tard
    }
}