package dao;

import java.util.List;
import model.Order;

public interface OrderDAO {

    int addOrder(Order order);

    Order getOrder(int orderId);

    List<Order> getAllOrders();
    
    List<Order> getOrdersByUserId(int userId);

    void updateOrder(Order order);

    void deleteOrder(int orderId);
}