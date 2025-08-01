package lk.jiat.app.controller;


import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.jiat.app.ejb.UserBean;
import lk.jiat.app.model.Account;
import lk.jiat.app.model.User;
import lk.jiat.app.security.PasswordEncryptor;

import java.io.IOException;

@WebServlet("/view-account")
public class AccountServlet extends HttpServlet {

    @EJB
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        Account account = user.getAccounts().get(0);

        req.setAttribute("user", user);
        req.setAttribute("account", account);
        req.setAttribute("showForm", req.getParameter("showForm"));
        req.getRequestDispatcher("/user-details.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        String newPassword = req.getParameter("newPassword");
        if (newPassword != null && !newPassword.trim().isEmpty()) {
            String encrypted = PasswordEncryptor.encrypt(newPassword);
            user.setPassword(encrypted);
            userBean.updateUser(user);
            req.setAttribute("message", "Password updated successfully.");
        }

        resp.sendRedirect("view-account");
    }
}
