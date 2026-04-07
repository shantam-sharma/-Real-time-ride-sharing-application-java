package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import dao.RideDAO;
import model.User;

public class BookRideServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Session se user lena
        HttpSession session = req.getSession();
        User u = (User) session.getAttribute("user");

        // Form data lena
        String pickup = req.getParameter("pickup");
        String destination = req.getParameter("destination");

        // Ride book karna
        if (RideDAO.bookRide(u.getId(), pickup, destination)) {
            res.getWriter().println("Ride Booked Successfully 🚗");
        } else {
            res.getWriter().println("Booking Failed");
        }
    }
}
