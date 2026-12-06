package com.PostStream.notification.email;

import com.PostStream.notification.dto.NotificationMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailNotificationService {

    private final ObjectProvider<JavaMailSender> mailSenderProvider;

    @Value("${quickpost.notifications.email.from:}")
    private String senderAddress;

    public void send(String recipientEmail, NotificationMessage notification) {
        JavaMailSender mailSender = mailSenderProvider.getIfAvailable();

        if (mailSender == null || senderAddress.isBlank()) {
            log.warn("QuickPost notification email skipped because SMTP or the sender is missing");
            return;
        }

        SimpleMailMessage email = new SimpleMailMessage();
        email.setFrom(senderAddress);
        email.setTo(recipientEmail);
        email.setSubject(notification.title());
        email.setText(notification.message());

        mailSender.send(email);
    }
}