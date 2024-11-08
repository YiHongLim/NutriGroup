package coms309_roundtrip.Notifications;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;

import coms309_roundtrip.chat.MessageRepository;
import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@ServerEndpoint("/notification/{username}")
@Component
public class NotificationSocket {

    private static Map<Session, String> sessionUsernameMap = new Hashtable<>();
    private static Map<String, Session> usernameSessionMap = new Hashtable<>();

    private final Logger logger = LoggerFactory.getLogger(NotificationSocket.class);

    @OnOpen
    public void onOpen(Session session, @PathParam("username") String username) throws IOException {

        // server side log
        logger.info("[onOpen] {}", username);

        sessionUsernameMap.put(session, username);
        usernameSessionMap.put(username, session);

    }

    @OnMessage
    public void onMessage(Session session, String message) throws IOException {

        String username = sessionUsernameMap.get(session);

        sendMessageToPArticularUser(username, message);

        logger.info("Received message from {}: {}", username, message);


    }

    @OnClose
    public void onClose(Session session) throws IOException {

        String username = sessionUsernameMap.get(session);

        logger.info("[onClose] {}", username);

        sessionUsernameMap.remove(session);
        usernameSessionMap.remove(username);

    }

    @OnError
    public void onError(Session session, Throwable throwable) {

        // get the username from session-username mapping
        String username = sessionUsernameMap.get(session);

        // do error handling here
        logger.info("[onError]{}: {}", username, throwable.getMessage());
    }

    private void sendMessageToPArticularUser(String username, String message) {
        try {
            usernameSessionMap.get(username).getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.info("[DM Exception] {}", e.getMessage());
        }
    }

}
