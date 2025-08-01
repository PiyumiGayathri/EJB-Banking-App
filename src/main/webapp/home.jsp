<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="jakarta.servlet.http.HttpServletRequest" %>
<%
    if (request.getUserPrincipal() != null) {
        if (request.isUserInRole("ADMIN")) {
            response.sendRedirect("admin-dashboard.jsp");
            return;
        } else if (request.isUserInRole("USER")) {
            response.sendRedirect("user-dashboard.jsp");
            return;
        } else {
            response.sendRedirect("login.jsp");
            return;
        }
    } else {
        response.sendRedirect("login.jsp");
    }
%>
<html>
<head>
    <title>Title</title>
</head>
<body>

</body>
</html>
