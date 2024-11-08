package coms309_roundtrip.messaging;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class GroupSocket implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/chat-socket").withSockJS();
    }

    @MessageMapping("/chat.addUser")
    @SendTo("/topic/group")
    public ChatMessage addUser(ChatMessage message) {
        message.setContent("User " + message.getSender() + " joined the chat!");
        return message;
    }

}
