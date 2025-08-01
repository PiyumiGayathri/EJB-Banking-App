package lk.jiat.app.controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lk.jiat.app.model.Transaction;
import lk.jiat.app.model.User;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/user-monthly-interest")
public class UserMonthlyInterestReportServlet extends HttpServlet {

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

        //get all credit interests for this user
        List<Transaction> transactions = em.createQuery(
                        "SELECT t FROM Transaction t WHERE t.account.user = :user AND t.transfer_type_id.transfer_type = 'credit' ORDER BY t.dateTransferred DESC",
                        Transaction.class)
                .setParameter("user", user)
                .getResultList();

        //group data by monthYear
        Map<String, List<Transaction>> grouped = new LinkedHashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy");

        for (Transaction t : transactions) {
            String monthYear = t.getDateTransferred().format(formatter);
            grouped.computeIfAbsent(monthYear, k -> new ArrayList<>()).add(t);
        }

        req.setAttribute("groupedTransactions", grouped);
        req.getRequestDispatcher("user-monthly-interest.jsp").forward(req, resp);
    }
}
