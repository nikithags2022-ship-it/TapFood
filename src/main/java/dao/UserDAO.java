package dao;
import java.util.List;
import model.User;
public interface UserDAO {
	boolean addUser(User user);

    User getUser(int userId);

    List<User> getAllUsers();

    void updateUser(User user);

    void deleteUser(int userId);
    
    User getUserByUsername(String username);
}
