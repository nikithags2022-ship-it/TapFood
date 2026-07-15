package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Timestamp;
import java.util.ArrayList;
import daoimpl.OrderItemDAOImpl;
import model.OrderItem;
import daoimpl.OrderDAOImpl;
import model.CartItem;
import model.Order;
import model.User;
@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");
        String payment = request.getParameter("payment");
        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        ArrayList<CartItem> cart =
                (ArrayList<CartItem>) session.getAttribute("cart");

        float totalAmount = 0;

        for (CartItem item : cart) {
            totalAmount += item.getTotalPrice();
        }
        Order order=new Order();
        order.setUserId(user.getUserId());
        order.setRestaurantId(cart.get(0).getMenu().getRestaurantId());
        order.setOrderDate(new 
        Timestamp(System.currentTimeMillis()));
        order.setTotalAmount(totalAmount);
        order.setStatus("Placed");
        order.setPaymentMode(payment);
        OrderDAOImpl orderDAO = new OrderDAOImpl();

        int orderId = orderDAO.addOrder(order);

        OrderItemDAOImpl orderItemDAO = new OrderItemDAOImpl();

        for (CartItem item : cart) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(orderId);
            orderItem.setMenuId(item.getMenu().getMenuId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setItemTotal(item.getTotalPrice());

            orderItemDAO.addOrderItem(orderItem);
        }
        System.out.println("Generated Order ID: " + orderId);
        // Clear the cart after placing the order
                session.removeAttribute("cart");

        request.setAttribute("name", name);
        request.setAttribute("address", address);
        request.setAttribute("phone", phone);
        request.setAttribute("payment", payment);

        request.getRequestDispatcher("orderSuccess.jsp").forward(request, response);
    }
}