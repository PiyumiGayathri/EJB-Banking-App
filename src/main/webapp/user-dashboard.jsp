<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
    <title>User Dashboard</title>
  <style>
    a {
      text-decoration: underline;
      color: blue;
      cursor: pointer;
    }
  </style>
</head>
<body>
<h2>Welcome, <%= user.getFname() %></h2>
  <nav>
    <a href="view-account">View My Account</a> <br><br>
    <a href="transfer-money">Transfer Money</a> <br><br>
    <a href="view-my-transactions">Transaction History</a> <br><br>
    <a href="user-monthly-interest">Monthly Interest Income Report</a> <br><br>
    <a href="logout">Logout</a>
  </nav>
  <div>
    <p><strong>Use the navigation links to view your banking information.</strong></p>
  </div>

</body>
</html>
