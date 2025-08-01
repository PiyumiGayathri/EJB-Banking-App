package lk.jiat.app.controller;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.jiat.app.ejb.MoneyTransferBean;
import lk.jiat.app.model.Transaction;

import java.io.IOException;
import java.util.List;

@WebServlet("/view-transactions")
public class AdminViewAllUserTransactionsServlet extends HttpServlet {

    @EJB
    private MoneyTransferBean moneyTransferBean;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accountIdParam = req.getParameter("accountId");
        List<Transaction> transactions;

        if (accountIdParam != null && !accountIdParam.trim().isEmpty()) {
            try {
                int accountId = Integer.parseInt(accountIdParam);
                transactions = moneyTransferBean.findTransactionsByAccountId(accountId);
            } catch (NumberFormatException e) {
                req.setAttribute("error", "Invalid Account ID");
                transactions = moneyTransferBean.findAllTransactions();
            }
        } else {
            transactions = moneyTransferBean.findAllTransactions();
        }

        req.setAttribute("transactions", transactions);
        req.getRequestDispatcher("admin-view-all-transactions.jsp").forward(req, resp);
    }
}
