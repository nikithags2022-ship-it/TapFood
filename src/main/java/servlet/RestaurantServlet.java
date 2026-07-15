package servlet;

import java.io.IOException;
import java.util.List;

import dao.RestaurantDAO;
import daoimpl.RestaurantDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Restaurant;

@WebServlet("/RestaurantServlet")
public class RestaurantServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RestaurantDAO dao = new RestaurantDAOImpl();

        List<Restaurant> restaurantList = dao.getAllRestaurants();

        request.setAttribute("restaurantList", restaurantList);

        request.getRequestDispatcher("restaurant.jsp").forward(request, response);
    }
}