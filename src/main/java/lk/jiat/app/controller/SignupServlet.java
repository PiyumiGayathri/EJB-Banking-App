package lk.jiat.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.ejb.EJB;
import lk.jiat.app.ejb.UserBean;
import lk.jiat.app.model.User;

import java.io.IOException;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    @EJB
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        req.getRequestDispatcher("signup.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String currentRole = (session != null && session.getAttribute("user") != null)
                ? ((User) session.getAttribute("user")).getUserType().getType() : "USER";

        String accountTypeName = req.getParameter("accountType");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String nic = req.getParameter("nic");
        String fname = req.getParameter("fname");
        String lname = req.getParameter("lname");
        String email = req.getParameter("email");
        String mobile = req.getParameter("mobile");
        String role = req.getParameter("role");

        if ("ADMIN".equals(role) && !"ADMIN".equals(currentRole)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Only an ADMIN can create another ADMIN.");
            return;
        }

        boolean success = userBean.createUser(username, password, nic, fname, lname, email, mobile, role,accountTypeName);
        if (success) {
            resp.sendRedirect("login.jsp");
        } else {
            resp.sendError(HttpServletResponse.SC_CONFLICT, "User already exists or something went wrong.");
        }
    }
}
