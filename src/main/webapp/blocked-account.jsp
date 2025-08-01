<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Blocked User Account</title>
</head>
<body>
    <h2>Account Blocked!</h2>
    <p><%= request.getAttribute("blockedMessage") %></p>
    <a href="login.jsp">Go to Login</a>
</body>
</html>
