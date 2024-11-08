package coms309_roundtrip.Notifications;

import coms309_roundtrip.chat.Notification;
import org.springframework.data.repository.CrudRepository;

public interface NotificationRepository extends CrudRepository<Notification, Integer> {
}
