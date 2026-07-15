package servlet;

import java.io.IOException;
import dao.UserDAO;
import daoimpl.UserDAOImpl;
import model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = new User();
        user.setName(name);
        user.setUsername(email);   // temporary username
        user.setPassword(password);
        user.setEmail(email);
        user.setPhoneNo("");
        user.setAddress("");
        user.setRole("Customer");

        UserDAO dao = new UserDAOImpl();

        boolean result = dao.addUser(user);

        if(result) {
            response.sendRedirect("login.jsp");
        } else {
            response.sendRedirect("register.jsp");
        }
    }
}