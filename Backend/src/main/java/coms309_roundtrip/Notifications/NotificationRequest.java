package coms309_roundtrip.Notifications;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificationRequest {
    private String content;
    private Long userId;   // Nullable
    private Long postId;   // Nullable
    private Long commentId; // Nullable
    private Long groupId;  // Nullable
}
