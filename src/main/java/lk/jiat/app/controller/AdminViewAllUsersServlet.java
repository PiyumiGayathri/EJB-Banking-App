package lk.jiat.app.controller;


import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import lk.jiat.app.ejb.UserBean;
import lk.jiat.app.model.User;

@WebServlet("/view-users")
public class AdminViewAllUsersServlet extends HttpServlet {

    @EJB
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<User> adminList = userBean.getAllUsersByRole("ADMIN");
        List<User> userList = userBean.getAllUsersByRole("USER");

        req.setAttribute("admins", adminList);
        req.setAttribute("users", userList);

        //forward req and resp to admin-view-all-users.jsp
        req.getRequestDispatcher("admin-view-all-users.jsp").forward(req, resp);
    }
}
