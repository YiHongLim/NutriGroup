package coms309_roundtrip.Notifications;

import coms309_roundtrip.groups.Group;
import coms309_roundtrip.groups.GroupRepository;
import coms309_roundtrip.socialMedia.comments.Comment;
import coms309_roundtrip.socialMedia.comments.CommentRepository;
import coms309_roundtrip.socialMedia.posts.Post;
import coms309_roundtrip.socialMedia.posts.PostRepository;
import coms309_roundtrip.user.ApplicationUser;
import coms309_roundtrip.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private GroupRepository groupRepository;

    public Notification save(Notification notification) {
        return notificationRepository.save(notification);
    }

    public List<Notification> getNotificationsByUserId(Long userId) {
        return notificationRepository.findByUser_IdOrderByTimeDesc(userId);
    }

    public Notification createNotification(NotificationRequest notificationRequest) {
        // Retrieve user by userId if provided
        ApplicationUser user = null;
        if (notificationRequest.getUserId() != null) {
            user = userRepository.findById(notificationRequest.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
        }

        // Retrieve post by postId if provided
        Post post = null;
        if (notificationRequest.getPostId() != null) {
            post = postRepository.findById(notificationRequest.getPostId())
                    .orElseThrow(() -> new RuntimeException("Post not found"));
        }

        // Retrieve comment by commentId if provided
        Comment comment = null;
        if (notificationRequest.getCommentId() != null) {
            comment = commentRepository.findById(notificationRequest.getCommentId())
                    .orElseThrow(() -> new RuntimeException("Comment not found"));
        }

        // Retrieve group by groupId if provided
        Group group = null;
        if (notificationRequest.getGroupId() != null) {
            group = groupRepository.findById(notificationRequest.getGroupId())
                    .orElseThrow(() -> new RuntimeException("Group not found"));
        }

        // Create and save the Notification
        Notification notification = new Notification(
                notificationRequest.getContent(),
                group,
                user,
                post,
                comment
        );

        return notificationRepository.save(notification);
    }

    public void deleteNotification(Long notificationId) {
        notificationRepository.deleteById(notificationId);
    }

}
