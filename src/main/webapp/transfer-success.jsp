<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="lk.jiat.app.model.Transaction" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.text.NumberFormat, java.util.Locale" %>
<%
  Transaction transaction = (Transaction) request.getAttribute("transaction");
  NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "LK"));
  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
%>
<html>
<head>
  <title>Transfer Successful</title>
  <style>
    a {
      text-decoration: none;
      color: blue;
    }
  </style>
</head>
<body>
<h2 style="color: green;font-weight: bold">Transfer Successful</h2>

<p><strong>Transferred Amount:</strong> <%= currencyFormat.format(transaction.getTransaction()) %></p>
<p><strong>Date:</strong> <%= transaction.getDateTransferred().format(formatter) %></p>
<p><strong>Bank:</strong> <%= transaction.getBank_id().getBank_name() %></p>
<p><strong>From Account ID:</strong> <%= transaction.getAccount().getId() %></p>

<a href="user-dashboard.jsp">← Back</a>
</body>
</html>
