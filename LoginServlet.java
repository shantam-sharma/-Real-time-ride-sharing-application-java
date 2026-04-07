package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import dao.UserDAO;
import model.User;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Form data lena
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // DAO se login check
        User u = UserDAO.login(email, password);

        if (u != null) {
            // Session create
            HttpSession session = req.getSession();
            session.setAttribute("user", u);

            // Home page pe redirect
            res.sendRedirect("home.jsp");
        } else {
            res.getWriter().println("Invalid Credentials");
        }
    }
}
