package user;

public interface UserService {
    User findByUsername(String username);
    User saveUser(User user);
}
