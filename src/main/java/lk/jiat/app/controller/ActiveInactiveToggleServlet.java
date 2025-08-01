package lk.jiat.app.controller;

import jakarta.ejb.EJB;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.app.ejb.AccountBean;

import java.io.IOException;


@WebServlet("/toggleStatus")
public class ActiveInactiveToggleServlet extends HttpServlet {

    @EJB
    private AccountBean accountBean;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int accountId = Integer.parseInt(req.getParameter("accountId"));
        int currentStatus = Integer.parseInt(req.getParameter("currentStatus"));
        int newStatus = (currentStatus == 2) ? 1 : 2;

        accountBean.updateAccountStatus(accountId, newStatus);
        resp.sendRedirect("admin-dashboard.jsp");

    }
}