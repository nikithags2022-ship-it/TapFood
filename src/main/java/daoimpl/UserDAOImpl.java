package daoimpl;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import util.DBConnection;
import dao.UserDAO;
import model.User;
import java.util.ArrayList;
public class UserDAOImpl implements UserDAO {

    @Override
    public boolean addUser(User user) {
    	String sql = "INSERT INTO user(name,username,password,email,phoneNo,address,role)VALUES(?,?,?,?,?,?,?)";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getUsername());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getPhoneNo());
            pstmt.setString(6, user.getAddress());
            pstmt.setString(7, user.getRole());
            pstmt.executeUpdate();

            System.out.println("User added successfully!");
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User getUser(int userId) {
    	String sql = "SELECT * FROM user WHERE userId=?";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setPhoneNo(rs.getString("phoneNo"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));

                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<User> getAllUsers() {
    	List<User> userList = new ArrayList<>();

        String sql = "SELECT * FROM user";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setPhoneNo(rs.getString("phoneNo"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));

                userList.add(user);
            }
            return userList;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void updateUser(User user) {
    	String sql = "UPDATE user SET name=?, username=?, password=?, email=?, phoneNo=?, address=?, role=? WHERE userId=?";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getUsername());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getPhoneNo());
            pstmt.setString(6, user.getAddress());
            pstmt.setString(7, user.getRole());
            pstmt.setInt(8, user.getUserId());

            pstmt.executeUpdate();

            System.out.println("User updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteUser(int userId) {
    	String sql = "DELETE FROM user WHERE userId=?";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, userId);

            pstmt.executeUpdate();

            System.out.println("User deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	@Override
	public User getUserByUsername(String username) {
		

		    String sql = "SELECT * FROM user WHERE username=?";

		    try {
		        Connection con = DBConnection.connect();

		        PreparedStatement pstmt = con.prepareStatement(sql);

		        pstmt.setString(1, username);

		        ResultSet rs = pstmt.executeQuery();

		        if (rs.next()) {

		            User user = new User();

		            user.setUserId(rs.getInt("userId"));
		            user.setName(rs.getString("name"));
		            user.setUsername(rs.getString("username"));
		            user.setPassword(rs.getString("password"));
		            user.setEmail(rs.getString("email"));
		            user.setPhoneNo(rs.getString("phoneNo"));
		            user.setAddress(rs.getString("address"));
		            user.setRole(rs.getString("role"));

		            return user;
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return null;
	}
}