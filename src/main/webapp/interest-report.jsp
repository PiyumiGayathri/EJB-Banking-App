<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="lk.jiat.app.model.Transaction" %>

<%
    List<Transaction> interestTransactions = (List<Transaction>) request.getAttribute("interestTransactions");
    DecimalFormat df = new DecimalFormat("0.00");
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
%>

<html>
<head>
    <title>Interest Earnings Report</title>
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
    <h2>Interest Earnings Report</h2>

    <table>
        <thead>
        <tr>
            <th>User</th>
            <th>Account ID</th>
            <th>Account Type</th>
            <th>Interest Rate (%)</th>
            <th>Interest Amount (Rs.)</th>
            <th>Date Credited</th>
        </tr>
        </thead>
        <tbody>
        <% for (Transaction t : interestTransactions) { %>
        <tr>
            <td><%= t.getAccount().getUser().getUsername() %></td>
            <td><%= t.getAccount().getId() %></td>
            <td><%= t.getAccount().getAccount_type_id().getAccount_type() %></td>
            <td><%= df.format(t.getAccount().getAccount_type_id().getRate().getRate()) %></td>
            <td><%= df.format(t.getTransaction()) %></td>
            <td><%= t.getDateTransferred().format(dtf) %></td>
        </tr>
        <% } %>
        </tbody>
    </table>
    <br>
    <a href="admin-dashboard.jsp">← Back</a>
</body>
</html>