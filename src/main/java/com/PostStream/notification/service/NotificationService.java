package com.PostStream.notification.service;

import com.PostStream.notification.dto.NotificationMessage;
import com.PostStream.notification.dto.NotificationType;
import com.PostStream.notification.email.EmailNotificationService;
import com.PostStream.notification.websocket.WebSocketNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.messaging.MessagingException;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final WebSocketNotificationService webSocketNotificationService;
    private final EmailNotificationService emailNotificationService;

    public void notifyPostPublished(String principalName, String postId) {
        deliver(principalName, null, new NotificationMessage(
                NotificationType.POST_PUBLISHED,
                "Post published",
                "Your post was published on Instagram.",
                postId,
                null,
                Instant.now()
        ));
    }

    public void notifyPostPublishFailed(
            String principalName, String recipientEmail, String postId
    ) {
        deliver(principalName, recipientEmail, new NotificationMessage(
                NotificationType.POST_PUBLISH_FAILED,
                "Post could not be published",
                "Open QuickPost and check the post activity for details.",
                postId,
                null,
                Instant.now()
        ));
    }

    public void notifyInstagramReconnectRequired(
            String principalName, String recipientEmail, String socialAccountId
    ) {
        deliver(principalName, recipientEmail, new NotificationMessage(
                NotificationType.INSTAGRAM_RECONNECT_REQUIRED,
                "Reconnect Instagram",
                "Reconnect your Instagram account in QuickPost to resume publishing.",
                null,
                socialAccountId,
                Instant.now()
        ));
    }

    private void deliver(
            String principalName, String recipientEmail, NotificationMessage notification
    ) {
        try {
            webSocketNotificationService.send(principalName, notification);
        } catch (MessagingException exception) {
            log.warn("WebSocket delivery failed for notification {}", notification.type());
        }

        if (recipientEmail != null && !recipientEmail.isBlank()) {
            try {
                emailNotificationService.send(recipientEmail, notification);
            } catch (MailException exception) {
                log.warn("Email delivery failed for notification {}", notification.type());
            }
        }
    }
}