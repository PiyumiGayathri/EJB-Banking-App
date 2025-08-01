<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%
    session.invalidate();
    response.sendRedirect("login.jsp");
%>
<html>
<head>
    <title>Logout</title>
</head>
<body>

</body>
</html>
