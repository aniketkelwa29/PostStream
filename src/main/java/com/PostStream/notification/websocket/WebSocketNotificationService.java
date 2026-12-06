package com.PostStream.notification.websocket;

import com.PostStream.notification.dto.NotificationMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WebSocketNotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    public void send(String principalName, NotificationMessage notification) {
        messagingTemplate.convertAndSendToUser(
                principalName,
                "/queue/notifications",
                notification
        );
    }
}