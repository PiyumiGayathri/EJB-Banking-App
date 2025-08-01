
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="lk.jiat.app.model.Transaction" %>
<%@ page import="lk.jiat.app.model.Account" %>
<%@ page import="lk.jiat.app.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Transaction History</title>
    <style>
        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 20px;
        }
        th, td {
            border: 1px solid #ccc;
            padding: 10px;
            text-align: center;
        }
        th {
            background-color: #f4f4f4;
        }
        a {
            text-decoration: none;
            color: blue;
        }
        .back-link {
            margin-top: 20px;
            display: inline-block;
        }
    </style>
</head>
<body>

    <h2>Your Transaction History</h2>

    <%
        List<Transaction> transactions = (List<Transaction>) request.getAttribute("transactions");
        if (transactions == null || transactions.isEmpty()) {
    %>
    <p>You have no transactions yet.</p>
    <%
    } else {
    %>
    <table>
        <tr>
            <th>Transaction ID</th>
            <th>Amount</th>
            <th>Type</th>
            <th>Date</th>
            <th>Account ID</th>
        </tr>
        <%
            for (Transaction t : transactions) {
        %>
        <tr>
            <td><%= t.getId() %></td>
            <td>Rs. <%= String.format("%.2f", t.getTransaction()) %></td>
            <td><%= t.getTransfer_type_id().getTransfer_type() %></td>
            <td><%= t.getDateTransferred() %></td>
            <td><%= t.getAccount().getId() %></td>
        </tr>
        <%
            }
        %>
    </table>
    <%
        }
    %>

    <p class="back-link"><a href="user-dashboard.jsp">← Back</a></p>

</body>
</html>

