package coms309_roundtrip.chat;

import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.*;

@ServerEndpoint("/chat/{username}")
@Component
public class ChatSocket {

    private static MessageRepository msgRepo;

    @Autowired
    public void setMessageRepository(MessageRepository repo) {
        msgRepo = repo;
    }

    private static Map<Session, String> sessionUsernameMap = new Hashtable<>();
    private static Map<String, Session> usernameSessionMap = new Hashtable<>();

    private final Logger logger = LoggerFactory.getLogger(ChatSocket.class);

    @OnOpen
    public void onOpen(Session session, @PathParam("username") String username) throws IOException {
        logger.info("[OnOpen] " + username);

        if (usernameSessionMap.containsKey(username)) {
            session.getBasicRemote().sendText("Username already exists");
            session.close();
        }
        else {
            sessionUsernameMap.put(session, username);

            usernameSessionMap.put(username, session);

            sendMessageToParticularUser(username, "Welcome to chat room, " + username);

            broadcast("User: " + username + " has joined the chat");
        }
    }

    @OnMessage
    public void onMessage(Session session, String message) throws IOException {
        String username = sessionUsernameMap.get(session);
        logger.info("[OnMessage] " + username + ": " + message);

        // Direct message to a user using the format "@username <message>"
        if (message.startsWith("@")) {

            String[] split_msg = message.split("\\s+");

            StringBuilder actualMessageBuilder = new StringBuilder();

            for (int i = 1; i < split_msg.length; i++) {
                actualMessageBuilder.append(split_msg[i]).append(" ");
            }
            String destUserName = split_msg[0].substring(1);
            String actualMessage = actualMessageBuilder.toString();
            sendMessageToParticularUser(destUserName, "[DM from " + username + "]: " + actualMessage);
            sendMessageToParticularUser(username, "[DM from " + username + "]: " + actualMessage);
        }
        else {
            broadcast("[" + username + "]: " + message);
        }
    }

    @OnClose
    public void onClose(Session session) throws IOException {

        String username = sessionUsernameMap.get(session);
        logger.info("[OnClose] " + username);
        sessionUsernameMap.remove(session);
        usernameSessionMap.remove(username);
        broadcast("User: " + username + " has left the chat");
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        String username = sessionUsernameMap.get(session);
        logger.info("[OnError]" + username + ": " + throwable.getMessage());
    }

    private void sendMessageToParticularUser(String username, String message) {
        Session session = usernameSessionMap.get(username);
        if (session != null) {
        try {
            usernameSessionMap.get(username).getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.info("[DM Exception] " + e.getMessage());
        }
        }
    }

    private void broadcast(String message) {
        sessionUsernameMap.forEach((session, username) -> {
            try {
                session.getBasicRemote().sendText(message);
            } catch (IOException e) {
                logger.info("[Broadcast Exception] " + e.getMessage());
            }
        });
    }

    // Gets the Chat history from the repository
    private List<Map<String, String>> getChatHistory() {
        List<Message> messages = msgRepo.findAll();
        List<Map<String, String>> history = new ArrayList<>();

        if(messages != null && !messages.isEmpty()) {
            for (Message message : messages) {
                Map<String, String> msgMap = new HashMap<>();
                msgMap.put("username", message.getUserName());
                msgMap.put("message", message.getContent());
                history.add(msgMap);
            }
        }
        return history;
    }

    // TODO: Add a simple typing indicator feature. Listen to typing notification on client side and send it to the server.
}
