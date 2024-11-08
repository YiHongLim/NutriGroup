package coms309_roundtrip.chat;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;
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

    private NotificationRepository notRepo;

    @Autowired
    public void setNotificationSocket(NotificationRepository repo) {
        this.notRepo = repo;
    }

    private static Map<Session, String> sessionUsernameMap = new Hashtable<>();
    private static Map<String, Session> usernameSessionMap = new Hashtable<>();

    private final Logger logger = LoggerFactory.getLogger(NotificationSocket.class);

    @OnOpen
    public void onOpen(Session session, @PathParam("username") String username) {
        sessionUsernameMap.put(session, username);
        usernameSessionMap.put(username, session);
        logger.info("Connected: {}", username);
    }

    @OnMessage
    public void onMessage(Session session, String message) {
        String username = sessionUsernameMap.get(session);
        logger.info("Received message from {}: {}", username, message);

        // Broadcast the received message to other users or handle as needed.
    }

    public void sendNotificationToUser(String username, String message) {
        try {
            Session session = usernameSessionMap.get(username);
            if (session != null && session.isOpen()) {
                session.getBasicRemote().sendText(message);
            }
        } catch (IOException e) {
            logger.error("Error sending message to {}", username, e);
        }
    }

    @OnClose
    public void onClose(Session session) {
        String username = sessionUsernameMap.get(session);
        sessionUsernameMap.remove(session);
        usernameSessionMap.remove(username);
        logger.info("Disconnected: {}", username);
    }

}
