package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import dao.UserDAO;
import model.User;

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Form data lena
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // User object banana
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(password);

        // DAO call
        if (UserDAO.register(u)) {
            res.sendRedirect("login.jsp");
        } else {
            res.getWriter().println("Registration Failed");
        }
    }
}
