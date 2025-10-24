package com.emsi.notificationservice.consumer;

import com.emsi.notificationservice.dto.NotificationEvent;
import com.emsi.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "notification-events", groupId = "notification-group")
    public void handle(NotificationEvent event) {
        log.info("📩 Notification reçue pour : {}", event.getEmail());
        notificationService.send(event);
    }
}