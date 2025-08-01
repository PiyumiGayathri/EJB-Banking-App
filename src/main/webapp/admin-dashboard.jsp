<%@ page import="lk.jiat.app.model.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="true" %>
<%
  User user = (User) session.getAttribute("user");
  if (user == null || !"ADMIN".equals(user.getUserType().getType())) {
    response.sendRedirect("login.jsp");
    return;
  }
%>

<html>
<head>
    <title>Admin Dashboard</title>
  <style>
    a {
      text-decoration: underline;
      color: blue;
      cursor: pointer;
    }
  </style>
</head>
<body>
  <h2>Welcome, Admin</h2>
  <nav>
    <a href="view-users">View All Users</a> <br><br>
    <a href="view-transactions">View Transactions</a> <br><br>
    <a href="interest-report">View Interest Earnings Report</a> <br><br>
    <a href="signup">Register Users</a> <br><br>
    <a href="logout">Logout</a>
  </nav>

  <div>
    <p><strong>Select an action to manage banking operations.</strong></p>
  </div>

</body>
</html>
