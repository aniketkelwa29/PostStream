package com.PostStream.notification.dto;

import java.time.Instant;

public record NotificationMessage(NotificationType type,
                                  String title,
                                  String message,
                                  String postId,
                                  String socialAccountId,
                                  Instant createdAt) {
}
