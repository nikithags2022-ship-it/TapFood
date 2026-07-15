package servlet;

import java.io.IOException;
import java.util.ArrayList;

import dao.MenuDAO;
import daoimpl.MenuDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.CartItem;
import model.Menu;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	int menuId = Integer.parseInt(request.getParameter("menuId"));
    	String action = request.getParameter("action");
        MenuDAO dao = new MenuDAOImpl();
        Menu menu = dao.getMenu(menuId);

        HttpSession session = request.getSession();

        ArrayList<CartItem> cart =
                (ArrayList<CartItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        boolean found = false;

        for (int i = 0; i < cart.size(); i++) {

            CartItem item = cart.get(i);

            if (item.getMenu().getMenuId() == menuId) {

                if ("increase".equals(action) || action == null) {

                    item.setQuantity(item.getQuantity() + 1);

                } else if ("decrease".equals(action)) {

                    if (item.getQuantity() > 1) {
                        item.setQuantity(item.getQuantity() - 1);
                    }

                } else if ("remove".equals(action)) {

                    cart.remove(i);

                }

                found = true;
                break;
            }
        }
        if (!found) {
            cart.add(new CartItem(menu, 1));
        }

        session.setAttribute("cart", cart);

        response.sendRedirect("cart.jsp");
    }
}