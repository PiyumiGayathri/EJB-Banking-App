<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%@ page import="lk.jiat.app.model.Transaction" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="lk.jiat.app.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    Map<String, List<Transaction>> grouped = (Map<String, List<Transaction>>) request.getAttribute("groupedTransactions");
    DecimalFormat df = new DecimalFormat("0.00");
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
%>
<html>
<head>
    <title>My Monthly Interest Reports</title>
    <style>
        table {
            border-collapse: collapse;
            width: 100%;
            margin-bottom: 20px;
        }
        th, td {
            border: 1px solid #ccc;
            padding: 8px;
        }
        th {
            background-color: #eee;
        }
        .summary {
            font-weight: bold;
            background-color: darkgray;
        }
        a {
            text-decoration: none;
            color: blue;
        }
    </style>
</head>
<body>
<h2>Monthly Interest Reports</h2>

<% for (Map.Entry<String, List<Transaction>> entry : grouped.entrySet()) {
    String monthName = entry.getKey();
    List<Transaction> monthlyTxns = entry.getValue();

    double monthlyTotalInterest = 0.0;
    Set<Integer> shownAccountIds = new HashSet<>();
%>

<h3><%= monthName %></h3>
<table>
    <thead>
    <tr>
        <th>Date</th>
        <th>Account ID</th>
        <th>Account Type</th>
        <th>Interest Rate (%)</th>
        <th>Interest Amount (Rs.)</th>
    </tr>
    </thead>
    <tbody>
    <% for (Transaction t : monthlyTxns) {
        monthlyTotalInterest += t.getTransaction();
        shownAccountIds.add(t.getAccount().getId());
    %>
    <tr>
        <td><%= t.getDateTransferred().format(dtf) %></td>
        <td><%= t.getAccount().getId() %></td>
        <td><%= t.getAccount().getAccount_type_id().getAccount_type() %></td>
        <td><%= df.format(t.getAccount().getAccount_type_id().getRate().getRate()) %></td>
        <td><%= df.format(t.getTransaction()) %></td>
    </tr>
    <% } %>

    <tr class="summary">
        <td colspan="4" style="text-align: right;">Total Interest Earned:</td>
        <td>Rs. <%= df.format(monthlyTotalInterest) %></td>
    </tr>

    <% for (Transaction t : monthlyTxns) {
        if (!shownAccountIds.contains(t.getAccount().getId())) continue;
        shownAccountIds.remove(t.getAccount().getId());
    %>
    <tr class="summary">
        <td colspan="4" style="text-align: right;">Current Balance (Account <%= t.getAccount().getId() %>):</td>
        <td>Rs. <%= df.format(t.getAccount().getBalance()) %></td>
    </tr>
    <% } %>
    </tbody>
</table>
<% } %>

<a href="user-dashboard.jsp">← Back</a>
</body>
</html>