<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="lk.jiat.app.model.Transaction" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    List<Transaction> transactions = (List<Transaction>) request.getAttribute("transactions");
    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
    <title>All Transactions</title>
    <style>
        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 20px;
        }
        th, td {
            border: 1px solid #aaa;
            padding: 8px;
            text-align: left;
        }
        th {
            background-color: #eee;
        }
    </style>
</head>
<body>
<h1>All Transactions</h1>

<form action="view-transactions" method="get">
    <label for="accountId">Search by Account ID:</label>
    <input type="text" name="accountId" id="accountId" placeholder="Enter Account ID">
    <button type="submit">Search</button>
</form> <br><br>

<% if (error != null) { %>
<p style="color:red;"><%= error %></p>
<% } %>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Account ID</th>
        <th>Amount</th>
        <th>Date Transferred</th>
        <th>Bank</th>
        <th>Transaction Type</th>
    </tr>
    </thead>
    <tbody>
    <% if (transactions != null && !transactions.isEmpty()) {
        for (Transaction t : transactions) { %>
    <tr>
        <td><%= t.getId() %></td>
        <td><%= t.getAccount().getId() %></td>
        <td><%= t.getTransaction() %></td>
        <td><%= t.getDateTransferred().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) %></td>
        <td><%= t.getBank_id().getBank_name() %></td>
        <td><%= t.getTransfer_type_id().getTransfer_type() %></td>
    </tr>
    <%   }
    } else { %>
    <tr><td colspan="6">No transactions found.</td></tr>
    <% } %>
    </tbody>
</table>
<br>
<a href="admin-dashboard.jsp">← Back</a>
</body>
</html>
