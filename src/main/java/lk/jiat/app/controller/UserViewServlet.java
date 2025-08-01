package lk.jiat.app.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.jiat.app.model.User;

import java.io.IOException;

@WebServlet("/dashboard")
public class UserViewServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        String role = user.getUserType().getType();

        if ("ADMIN".equals(role)) {
            resp.sendRedirect("admin-dashboard.jsp");
        } else {
            resp.sendRedirect("user-dashboard.jsp");
        }
    }
}
