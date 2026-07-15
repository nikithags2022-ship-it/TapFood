package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.OrderItemDAO;
import model.OrderItem;
import util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    @Override
    public void addOrderItem(OrderItem orderItem) {

        String sql = "INSERT INTO order_items(orderId,menuId,quantity,itemTotal) VALUES(?,?,?,?)";

        try {
            Connection con = DBConnection.connect();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setFloat(4, orderItem.getItemTotal());

            pstmt.executeUpdate();

            System.out.println("Order Item added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem getOrderItem(int orderItemId) {

        String sql = "SELECT * FROM order_items WHERE orderItemId=?";

        try {
            Connection con = DBConnection.connect();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderItemId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                OrderItem orderItem = new OrderItem();

                orderItem.setOrderItemId(rs.getInt("orderItemId"));
                orderItem.setOrderId(rs.getInt("orderId"));
                orderItem.setMenuId(rs.getInt("menuId"));
                orderItem.setQuantity(rs.getInt("quantity"));
                orderItem.setItemTotal(rs.getFloat("itemTotal"));

                return orderItem;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {

        List<OrderItem> orderItemList = new ArrayList<>();

        String sql = "SELECT * FROM order_items";

        try {
            Connection con = DBConnection.connect();
            PreparedStatement pstmt = con.prepareStatement(sql);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                OrderItem orderItem = new OrderItem();

                orderItem.setOrderItemId(rs.getInt("orderItemId"));
                orderItem.setOrderId(rs.getInt("orderId"));
                orderItem.setMenuId(rs.getInt("menuId"));
                orderItem.setQuantity(rs.getInt("quantity"));
                orderItem.setItemTotal(rs.getFloat("itemTotal"));

                orderItemList.add(orderItem);
            }

            return orderItemList;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void updateOrderItem(OrderItem orderItem) {

        String sql = "UPDATE order_items SET orderId=?, menuId=?, quantity=?, itemTotal=? WHERE orderItemId=?";

        try {
            Connection con = DBConnection.connect();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setFloat(4, orderItem.getItemTotal());
            pstmt.setInt(5, orderItem.getOrderItemId());

            pstmt.executeUpdate();

            System.out.println("Order Item updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int orderItemId) {

        String sql = "DELETE FROM order_items WHERE orderItemId=?";

        try {
            Connection con = DBConnection.connect();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, orderItemId);

            pstmt.executeUpdate();

            System.out.println("Order Item deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}