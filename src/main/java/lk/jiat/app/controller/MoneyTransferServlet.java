package lk.jiat.app.controller;

import jakarta.ejb.EJB;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lk.jiat.app.ejb.MoneyTransferBean;
import lk.jiat.app.model.*;
import lk.jiat.app.exception.InsufficientBalance;

import java.io.IOException;
import java.util.List;

@WebServlet("/transfer-money")
public class MoneyTransferServlet extends HttpServlet {

    @EJB
    private MoneyTransferBean transferBean;

    @PersistenceContext
    private EntityManager em;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        //load all accounts except the current user's
        List<Account> allAccounts = em.createQuery(
                        "SELECT a FROM Account a WHERE a.user.id != :userId", Account.class)
                .setParameter("userId", user.getId())
                .getResultList();

        //load all banks
        List<Bank> allBanks = em.createQuery("SELECT b FROM Bank b", Bank.class)
                .getResultList();

        //set data for JSP
        req.setAttribute("allAccounts", allAccounts);
        req.setAttribute("allBanks", allBanks);

        req.getRequestDispatcher("money-transfer.jsp").forward(req, resp);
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
        String type = req.getParameter("type");
        double amount = Double.parseDouble(req.getParameter("amount"));

        try {
            Transaction transaction;
            if ("internal".equals(type)) {
                int toAccountId = Integer.parseInt(req.getParameter("toAccountId"));
                transaction = transferBean.transferInternal(user, toAccountId, amount);
            } else {
                int bankId = Integer.parseInt(req.getParameter("bankId"));
                transaction = transferBean.transferExternal(user, bankId, amount);
            }

            req.setAttribute("transaction", transaction);
            req.getRequestDispatcher("transfer-success.jsp").forward(req, resp);
        } catch (InsufficientBalance e) {

            //forward to insuficiennt money eror page
            System.out.println("Caught InsufficientBalance: " + e.getMessage()); // Debug log
            req.setAttribute("error", e.getMessage());

            //repopulate data for JSP if error occured
            List<Account> allAccounts = em.createQuery(
                            "SELECT a FROM Account a WHERE a.user.id != :userId", Account.class)
                    .setParameter("userId", user.getId())
                    .getResultList();

            List<Bank> allBanks = em.createQuery("SELECT b FROM Bank b", Bank.class)
                    .getResultList();

            req.setAttribute("allAccounts", allAccounts);
            req.setAttribute("allBanks", allBanks);

            req.getRequestDispatcher("transfer-insufficient-money-error.jsp").forward(req, resp);
        }

    }
}