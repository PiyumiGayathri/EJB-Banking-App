<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Money Transfer Error</title>
</head>
<body>
    <h2>Transaction Failed!</h2>
    <p><%= request.getAttribute("error") %></p>
    <a href="user-dashboard.jsp">← Back</a>
</body>
</html>
