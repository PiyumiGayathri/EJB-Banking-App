<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="lk.jiat.app.model.User" %>
<%
  User loggedIn = (User) session.getAttribute("user");
  String currentRole = (loggedIn != null) ? loggedIn.getUserType().getType() : "USER";
%>
<html>
<head>
  <title>Sign Up</title>
</head>
<body>
<form action="signup" method="post">

  <label>Account Type:</label>
  <select name="accountType">
    <option value="adult">Adult</option>
    <option value="child">Child</option>
  </select><br><br>

  <label>NIC:</label>
  <input type="text" name="nic" required><br><br>

  <label>First Name:</label>
  <input type="text" name="fname" required><br><br>

  <label>Last Name:</label>
  <input type="text" name="lname" required><br><br>

  <label>Email:</label>
  <input type="email" name="email" required><br><br>

  <label>Mobile:</label>
  <input type="text" name="mobile" required><br><br>

  <label>Role:</label>
  <select name="role">
    <option value="USER">USER</option>
    <% if ("ADMIN".equals(currentRole)) { %>
    <option value="ADMIN">ADMIN</option>
    <% } %>
  </select><br><br>

  <label>Username:</label>
  <input type="text" name="username" required><br><br>

  <label>Password:</label>
  <input type="password" name="password" required><br><br>

  <input type="submit" value="Sign Up">
</form>
<p><a href="login.jsp">Back to Login</a></p>
</body>
</html>
