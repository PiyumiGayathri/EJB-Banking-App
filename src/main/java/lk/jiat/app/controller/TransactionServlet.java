package lk.jiat.app.controller;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.jiat.app.model.Transaction;
import lk.jiat.app.model.User;

import java.io.IOException;
import java.util.List;

@WebServlet("/view-my-transactions")
public class TransactionServlet extends HttpServlet {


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

        List<Transaction> transactions = em.createQuery(
                        "SELECT t FROM Transaction t WHERE t.account.user.id = :userId", Transaction.class)
                .setParameter("userId", user.getId())
                .getResultList();

        req.setAttribute("transactions", transactions);
        req.getRequestDispatcher("user-transactions.jsp").forward(req, resp);
    }
}
