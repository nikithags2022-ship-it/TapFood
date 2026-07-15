package servlet;

import java.io.IOException;
import java.util.List;

import dao.MenuDAO;
import daoimpl.MenuDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Menu;

@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));

        MenuDAO dao = new MenuDAOImpl();

        List<Menu> menuList = dao.getMenuByRestaurant(restaurantId);

        request.setAttribute("menuList", menuList);

        request.getRequestDispatcher("menu.jsp").forward(request, response);
    }
}