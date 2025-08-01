package lk.jiat.app.controller;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.jiat.app.model.Account;
import lk.jiat.app.model.Transaction;
import lk.jiat.app.model.User;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/admin-view")
public class AdminViewServlet extends HttpServlet {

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
        if (!"ADMIN".equals(user.getUserType().getType())) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
            return;
        }

        List<User> users = em.createQuery("SELECT u FROM User u", User.class).getResultList();
        List<Account> accounts = em.createQuery("SELECT a FROM Account a", Account.class).getResultList();
        List<Transaction> transactions = em.createQuery("SELECT t FROM Transaction t", Transaction.class).getResultList();

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h2>Admin - All Users</h2>");
        for (User u : users) {
            out.println("<p>" + u.getId() + " - " + u.getUsername() + " (" + u.getUserType().getType() + ")</p>");
        }

        out.println("<h2>All Accounts</h2>");
        for (Account a : accounts) {
            out.println("<p>Account ID: " + a.getId() + " - Balance: $" + a.getBalance() + "</p>");
        }

        out.println("<h2>All Transactions</h2>");
        out.println("<table border='1'><tr><th>ID</th><th>Amount</th><th>Date</th><th>Account ID</th></tr>");
        for (Transaction t : transactions) {
            out.println("<tr><td>" + t.getId() + "</td><td>$" + t.getTransaction() + "</td><td>"
                    + t.getDateTransferred() + "</td><td>" + t.getAccount().getId() + "</td></tr>");
        }
        out.println("</table>");

        out.println("<p><a href='admin-dashboard.jsp'>Back</a></p>");
        out.println("</body></html>");
    }
}
