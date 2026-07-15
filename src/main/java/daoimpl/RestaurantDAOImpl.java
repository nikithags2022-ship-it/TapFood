package daoimpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.RestaurantDAO;
import model.Restaurant;
import util.DBConnection;
public class RestaurantDAOImpl implements RestaurantDAO {

	@Override
	public void addRestaurant(Restaurant restaurant) {
		String sql="INSERT INTO restaurant(restaurantId,name,address,rating,image)VALUES(?,?,?,?,?)";
		try {
			Connection con=DBConnection.connect();
			PreparedStatement pstmt=con.prepareStatement(sql);
			
			pstmt.setInt(1, restaurant.getRestaurantId());
			pstmt.setString(2, restaurant.getName());
			pstmt.setString(3, restaurant.getAddress());
			pstmt.setFloat(4, restaurant.getRating());
			pstmt.setString(5, restaurant.getImage());
			pstmt.executeUpdate();
			System.out.println("Restaurant added successfully!");
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		String sql="SELECT * FROM restaurant WHERE restaurantId=?";
		
		try {
			Connection con=DBConnection.connect();
			PreparedStatement pstmt=con.prepareStatement(sql);
			pstmt.setInt(1, restaurantId);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next()) {
				Restaurant restaurant=new Restaurant(
					rs.getInt("restaurantId"),
					rs.getString("name"),
					rs.getString("address"),
					rs.getFloat("rating"),
					rs.getString("image")
				);
				return restaurant;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		List<Restaurant>restaurantList=new ArrayList<>();
		String sql="SELECT * FROM restaurant";
		try {
			Connection con=DBConnection.connect();
			PreparedStatement pstmt=con.prepareStatement(sql);
			ResultSet rs=pstmt.executeQuery();
			while(rs.next()) {
				Restaurant restaurant=new Restaurant(
						rs.getInt("restaurantId"),
						rs.getString("name"),
						rs.getString("address"),
						rs.getFloat("rating"),
						rs.getString("image")
				);
				restaurantList.add(restaurant);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return restaurantList;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		String sql = "UPDATE restaurant SET name=?, address=?, rating=?, image=?"
			+ "WHERE restaurantId=?";
		try {

		    Connection con = DBConnection.connect();

		    PreparedStatement pstmt = con.prepareStatement(sql);

		    pstmt.setString(1, restaurant.getName());
		    pstmt.setString(2, restaurant.getAddress());
		    pstmt.setFloat(3, restaurant.getRating());
		    pstmt.setString(4, restaurant.getImage());
		    pstmt.setInt(5, restaurant.getRestaurantId());

		    pstmt.executeUpdate();

		    System.out.println("Restaurant updated successfully!");

		} catch (SQLException e) {
		    e.printStackTrace();
		}
		
	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		
		    String sql = "DELETE FROM restaurant WHERE restaurantId=?";

		    try {

		        Connection con = DBConnection.connect();

		        PreparedStatement pstmt = con.prepareStatement(sql);

		        pstmt.setInt(1, restaurantId);

		        pstmt.executeUpdate();

		        System.out.println("Restaurant deleted successfully!");

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
		
	}


