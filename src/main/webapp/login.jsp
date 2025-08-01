<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    if (request.getUserPrincipal() != null) {
        if (request.isUserInRole("ADMIN")) {
            response.sendRedirect("admin-dashboard.jsp");
            return;
        } else if (request.isUserInRole("USER")) {
            response.sendRedirect("user-dashboard.jsp");
            return;
        }
    }
%>
<html>
<head>
    <title>Bank Login</title>
</head>
<body>
<h2>Login</h2>
<form method="POST" action="j_security_check">
    <input type="text" name="j_username" placeholder="Username" />
    <input type="password" name="j_password" placeholder="Password" />
    <button type="submit">Login</button>
</form>
<p>Don't have an account?
    <a href="signup.jsp">Sign Up</a>
</p>


</body>
</html>
