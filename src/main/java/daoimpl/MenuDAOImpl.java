package daoimpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import dao.MenuDAO;
import model.Menu;
import util.DBConnection;
public class MenuDAOImpl implements MenuDAO{

	@Override
	public void addMenu(Menu menu) {
		

		    String sql = "INSERT INTO menu VALUES(?,?,?,?,?,?,?,?)";

		    try {

		        Connection con = DBConnection.connect();

		        PreparedStatement pstmt = con.prepareStatement(sql);

		        pstmt.setInt(1, menu.getMenuId());
		        pstmt.setInt(2, menu.getRestaurantId());
		        pstmt.setString(3, menu.getItemName());
		        pstmt.setString(4, menu.getDescription());
		        pstmt.setFloat(5, menu.getPrice());
		        pstmt.setFloat(6, menu.getRating());
		        pstmt.setString(7, menu.getImage());
		        pstmt.setBoolean(8, menu.isAvailable());

		        pstmt.executeUpdate();

		        System.out.println("Menu added successfully!");

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
		


	@Override
	public Menu getMenu(int menuId) {
		String sql = "SELECT * FROM menu WHERE menuId=?";

	    try {

	        Connection con = DBConnection.connect();

	        PreparedStatement pstmt = con.prepareStatement(sql);

	        pstmt.setInt(1, menuId);

	        ResultSet rs = pstmt.executeQuery();

	        if (rs.next()) {

	            Menu menu = new Menu();

	            menu.setMenuId(rs.getInt("menuId"));
	            menu.setRestaurantId(rs.getInt("restaurantId"));
	            menu.setItemName(rs.getString("itemName"));
	            menu.setDescription(rs.getString("description"));
	            menu.setPrice(rs.getFloat("price"));
	            menu.setRating(rs.getFloat("rating"));
	            menu.setImage(rs.getString("image"));
	            menu.setAvailable(rs.getBoolean("isAvailable"));

	            return menu;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
		return null;
	}

	@Override
	public List<Menu> getMenuByRestaurant(int restaurantId) {

	    List<Menu> menuList = new ArrayList<>();

	    String sql = "SELECT * FROM menu WHERE restaurantId=?";

	    try {

	        Connection con = DBConnection.connect();

	        PreparedStatement pstmt = con.prepareStatement(sql);

	        pstmt.setInt(1, restaurantId);

	        ResultSet rs = pstmt.executeQuery();

	        while (rs.next()) {

	            Menu menu = new Menu();

	            menu.setMenuId(rs.getInt("menuId"));
	            menu.setRestaurantId(rs.getInt("restaurantId"));
	            menu.setItemName(rs.getString("itemName"));
	            menu.setDescription(rs.getString("description"));
	            menu.setPrice(rs.getFloat("price"));
	            menu.setRating(rs.getFloat("rating"));
	            menu.setImage(rs.getString("image"));
	            menu.setAvailable(rs.getBoolean("isAvailable"));

	            menuList.add(menu);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return menuList;
	}
	
	@Override
	public List<Menu> getAllMenus() {

	    List<Menu> menuList = new ArrayList<>();

	    String sql = "SELECT * FROM menu";

	    try {

	        Connection con = DBConnection.connect();

	        PreparedStatement pstmt = con.prepareStatement(sql);

	        ResultSet rs = pstmt.executeQuery();

	        while (rs.next()) {

	            Menu menu = new Menu();

	            menu.setMenuId(rs.getInt("menuId"));
	            menu.setRestaurantId(rs.getInt("restaurantId"));
	            menu.setItemName(rs.getString("itemName"));
	            menu.setDescription(rs.getString("description"));
	            menu.setPrice(rs.getFloat("price"));
	            menu.setRating(rs.getFloat("rating"));
	            menu.setImage(rs.getString("image"));
	            menu.setAvailable(rs.getBoolean("isAvailable"));

	            menuList.add(menu);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return menuList;
	}
	@Override
	public void updateMenu(Menu menu) {
		String sql = "UPDATE menu SET restaurantId=?, itemName=?, description=?, price=?, rating=?, image=?, isAvailable=? WHERE menuId=?";

	    try {

	        Connection con = DBConnection.connect();

	        PreparedStatement pstmt = con.prepareStatement(sql);

	        pstmt.setInt(1, menu.getRestaurantId());
	        pstmt.setString(2, menu.getItemName());
	        pstmt.setString(3, menu.getDescription());
	        pstmt.setFloat(4, menu.getPrice());
	        pstmt.setFloat(5, menu.getRating());
	        pstmt.setString(6, menu.getImage());
	        pstmt.setBoolean(7, menu.isAvailable());
	        pstmt.setInt(8, menu.getMenuId());

	        pstmt.executeUpdate();

	        System.out.println("Menu updated successfully!");

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
		
	}

	@Override
	public void deleteMenu(int menuId) {
		String sql = "DELETE FROM menu WHERE menuId=?";

	    try {

	        Connection con = DBConnection.connect();

	        PreparedStatement pstmt = con.prepareStatement(sql);

	        pstmt.setInt(1, menuId);

	        pstmt.executeUpdate();

	        System.out.println("Menu deleted successfully!");

	    } catch (SQLException e) {
	        e.printStackTrace();
		
	    }
	}
}


