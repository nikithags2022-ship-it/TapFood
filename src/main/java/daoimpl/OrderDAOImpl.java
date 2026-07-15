package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import dao.OrderDAO;
import model.Order;
import util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

	@Override
	public int addOrder(Order order) {

	    String sql = "INSERT INTO orders(userId,restaurantId,orderDate,totalAmount,status,paymentMode) VALUES(?,?,?,?,?,?)";

	    try {

	        Connection con = DBConnection.connect();

	        PreparedStatement pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

	        pstmt.setInt(1, order.getUserId());
	        pstmt.setInt(2, order.getRestaurantId());
	        pstmt.setTimestamp(3, order.getOrderDate());
	        pstmt.setFloat(4, order.getTotalAmount());
	        pstmt.setString(5, order.getStatus());
	        pstmt.setString(6, order.getPaymentMode());

	        pstmt.executeUpdate();

	        ResultSet rs = pstmt.getGeneratedKeys();

	        if (rs.next()) {
	            return rs.getInt(1);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return -1;
	}
    @Override
    public Order getOrder(int orderId) {
    	String sql = "SELECT * FROM orders WHERE orderId=?";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("orderId"));
                order.setUserId(rs.getInt("userId"));
                order.setRestaurantId(rs.getInt("restaurantId"));
                order.setOrderDate(rs.getTimestamp("orderDate"));
                order.setTotalAmount(rs.getFloat("totalAmount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMode(rs.getString("paymentMode"));

                return order;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Order> getAllOrders() {
    	List<Order> orderList = new ArrayList<>();

        String sql = "SELECT * FROM orders";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("orderId"));
                order.setUserId(rs.getInt("userId"));
                order.setRestaurantId(rs.getInt("restaurantId"));
                order.setOrderDate(rs.getTimestamp("orderDate"));
                order.setTotalAmount(rs.getFloat("totalAmount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMode(rs.getString("paymentMode"));

                orderList.add(order);
            }

            return orderList;

        }catch (SQLException e) {
            System.out.println("Order Insert Error: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    @Override
    public List<Order> getOrdersByUserId(int userId) {

        List<Order> orderList = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE userId=?";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("orderId"));
                order.setUserId(rs.getInt("userId"));
                order.setRestaurantId(rs.getInt("restaurantId"));
                order.setOrderDate(rs.getTimestamp("orderDate"));
                order.setTotalAmount(rs.getFloat("totalAmount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMode(rs.getString("paymentMode"));

                orderList.add(order);
            }

            return orderList;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    @Override
    public void updateOrder(Order order) {
    	String sql = "UPDATE orders SET userId=?, restaurantId=?, orderDate=?, totalAmount=?, status=?, paymentMode=? WHERE orderId=?";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setTimestamp(3, order.getOrderDate());
            pstmt.setFloat(4, order.getTotalAmount());
            pstmt.setString(5, order.getStatus());
            pstmt.setString(6, order.getPaymentMode());
            pstmt.setInt(7, order.getOrderId());

            pstmt.executeUpdate();

            System.out.println("Order updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrder(int orderId) {
    	String sql = "DELETE FROM orders WHERE orderId=?";

        try {

            Connection con = DBConnection.connect();

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderId);

            pstmt.executeUpdate();

            System.out.println("Order deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}