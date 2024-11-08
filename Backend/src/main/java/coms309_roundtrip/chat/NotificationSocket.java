package coms309_roundtrip.chat;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;

import coms309_roundtrip.chat.MessageRepository;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@ServerEndpoint("/notification/{username}")
@Component("chatNotificationSocket")
public class NotificationSocket {

    private static Map<Session, String> sessionUsernameMap = new Hashtable<>();
    private static Map<String, Session> usernameSessionMap = new Hashtable<>();

    private final Logger logger = LoggerFactory.getLogger(NotificationSocket.class);

    @OnOpen
    public void onOpen(Session session, @PathParam("username") String username) throws IOException {
        logger.info("Connected: {}", username);

        sessionUsernameMap.put(session, username);
        usernameSessionMap.put(username, session);

    }

    @OnMessage
    public void onMessage(Session session, String message) throws IOException {

        String username = sessionUsernameMap.get(session);

        sendMessageToParticularUser(username, message);

        logger.info("Received message from {}: {}", username, message);


    }

    @OnClose
    public void onClose(Session session) {
        String username = sessionUsernameMap.get(session);
        sessionUsernameMap.remove(session);
        usernameSessionMap.remove(username);
        logger.info("Disconnected: {}", username);
    }

    private void sendMessageToParticularUser(String username, String message) {
        try {
            usernameSessionMap.get(username).getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.info("[DM Exception] " + e.getMessage());
        }
    }

}
