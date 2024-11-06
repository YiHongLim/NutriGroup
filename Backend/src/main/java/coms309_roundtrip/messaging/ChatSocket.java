package coms309_roundtrip.messaging;

import lombok.Getter;
import lombok.Setter;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;

@Setter
@Getter
public class ChatSocket {

    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/group")
    public ChatMessage sendMessage(ChatMessage message) {
        return message;
    }

    @MessageMapping("/chat.addUser")
    @SendTo("/topic/group")
    public ChatMessage addUser(ChatMessage message) {
        message.setContent("User " + message.getSender() + " joined the chat!");
        return message;
    }

}
