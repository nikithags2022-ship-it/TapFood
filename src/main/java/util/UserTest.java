package util;

import daoimpl.UserDAOImpl;
import model.User;

public class UserTest {

    public static void main(String[] args) {

        UserDAOImpl dao = new UserDAOImpl();

        User user = new User(
                1,
                "Nikitha",
                "nikitha",
                "12345",
                "nikitha@gmail.com",
                "9876543210",
                "Bangalore",
                "Customer"
        );

        dao.addUser(user);
    }
}