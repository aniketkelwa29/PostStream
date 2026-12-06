package com.PostStream.notification.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws");
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/queue");
        registry.setUserDestinationPrefix("/user");
    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(new ChannelInterceptor() {
            @Override
            public Message<?> preSend(Message<?> message, MessageChannel channel) {
                StompHeaderAccessor headers =
                        MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

                if (headers == null) {
                    return message;
                }

                StompCommand command = headers.getCommand();

                if (command == StompCommand.SEND) {
                    throw new AccessDeniedException("Client publishing is disabled");
                }

                if (command == StompCommand.SUBSCRIBE) {
                    if (!(headers.getUser() instanceof Authentication authentication)
                            || !authentication.isAuthenticated()
                            || authentication instanceof AnonymousAuthenticationToken
                            || !"/user/queue/notifications".equals(headers.getDestination())) {
                        throw new AccessDeniedException("Notification subscription denied");
                    }
                }

                return message;
            }
        });
    }
}