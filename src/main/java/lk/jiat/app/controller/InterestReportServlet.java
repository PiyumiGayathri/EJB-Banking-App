package lk.jiat.app.controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.jiat.app.model.Transaction;

import java.io.IOException;
import java.util.List;

@WebServlet("/interest-report")
public class InterestReportServlet extends HttpServlet {

    @PersistenceContext
    private EntityManager em;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // credit from interest rates to the avvcount
        List<Transaction> interestTransactions = em.createQuery(
                        "SELECT t FROM Transaction t WHERE t.transfer_type_id.transfer_type = 'credit'", Transaction.class)
                .getResultList();

        req.setAttribute("interestTransactions", interestTransactions);
        req.getRequestDispatcher("interest-report.jsp").forward(req, resp);
    }
}