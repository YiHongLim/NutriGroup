package coms309_roundtrip.Notifications;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Hashtable;
import java.util.Map;

import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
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

    private NotificationService notificationService;

    private UserRepository userRepository;
    // Store all socket session and their corresponding username
    // Two maps for the ease of retrieval by key
    private static Map < Session, String > sessionUsernameMap = new Hashtable < > ();
    private static Map < String, Session > usernameSessionMap = new Hashtable < > ();

    // server side logger
    private final Logger logger = LoggerFactory.getLogger(NotificationSocket.class);

    public NotificationSocket() {
        this.userRepository = SpringContext.getBean(UserRepository.class);
        this.notificationService = SpringContext.getBean(NotificationService.class);
    }
    /**
     * This method is called when a new WebSocket connection is established.
     *
     * @param session represents the WebSocket session for the connected user.
     * @param username username specified in path parameter.
     */
    @OnOpen
    public void onOpen(Session session, @PathParam("username") String username) throws IOException {

        logger.info("[onOpen] " + username);

        if (username == null || username.trim().isEmpty()) {
            session.close(new CloseReason(CloseReason.CloseCodes.CANNOT_ACCEPT, "Invalid username"));
            return;
        }

        sessionUsernameMap.put(session, username);

        usernameSessionMap.put(username, session);

        logger.info("Session added for username: " + username);

    }

    /**
     * Handles incoming WebSocket messages from a client.
     *
     * @param session The WebSocket session representing the client's connection.
     * @param message The message received from the client.
     */
    @OnMessage
    public void onMessage(Session session, String message) throws IOException {

        String username = sessionUsernameMap.get(session);

        if (message.startsWith("@")) {
            int delimiterIndex = message.indexOf(':');
            String targetUsername = message.substring(1, delimiterIndex);
            String directMessage = message.substring(delimiterIndex + 1).trim();

            sendMessageToPArticularUser(targetUsername, directMessage);
        } else {
            // Broadcast message if it's not directed at a specific user
            broadcast(message);
        }
    }

    /**
     * Handles the closure of a WebSocket connection.
     *
     * @param session The WebSocket session that is being closed.
     */
    @OnClose
    public void onClose(Session session) throws IOException {

        // get the username from session-username mapping
        String username = sessionUsernameMap.get(session);

        // server side log
        logger.info("[onClose] " + username);

        // remove user from memory mappings
        sessionUsernameMap.remove(session);
        usernameSessionMap.remove(username);

    }

    /**
     * Handles WebSocket errors that occur during the connection.
     *
     * @param session   The WebSocket session where the error occurred.
     * @param throwable The Throwable representing the error condition.
     */
    @OnError
    public void onError(Session session, Throwable throwable) {

        // get the username from session-username mapping
        String username = sessionUsernameMap.get(session);

        // do error handling here
        logger.info("[onError]" + username + ": " + throwable.getMessage());
    }

    /**
     * Sends a message to a specific user in the chat (DM).
     *
     * @param username The username of the recipient.
     * @param message  The message to be sent.
     */
    private void sendMessageToPArticularUser(String username, String message) {
        try {
            Session session = usernameSessionMap.get(username);

            ApplicationUser user = userRepository.findByUsername(username);

            if (session == null) {
                logger.error("No session found for username: " + username);

                if (user != null) {
                // Create and save a notification
                Notification notification = new Notification();
                notification.setContent(message);
                notification.setUser(user);
                notification.setTime(LocalDateTime.now());
                notificationService.save(notification); // Save to DB
                logger.info("Notification saved for user: " + username);
                } else {
                    logger.error("User not found: " + username);
                }
                return;
            }

            session.getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.info("[DM Exception] " + e.getMessage());
        }
    }

    /**
     * Broadcasts a message to all users in the chat.
     *
     * @param message The message to be broadcasted to all users.
     */
    private void broadcast(String message) {
        sessionUsernameMap.forEach((session, username) -> {
            try {
                ApplicationUser user = userRepository.findByUsername(username);

                if (user != null) {
                    Notification notification = new Notification();
                    notification.setContent(message);
                    notification.setUser(user);
                    notification.setTime(LocalDateTime.now());
                    notificationService.save(notification);
                }
                session.getBasicRemote().sendText(message);
            } catch (IOException e) {
                logger.info("[Broadcast Exception] " + e.getMessage());
            }
        });
    }
}
