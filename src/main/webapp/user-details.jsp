<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="lk.jiat.app.model.User, lk.jiat.app.model.Account" %>
<%
    User user = (User) request.getAttribute("user");
    Account account = (Account) request.getAttribute("account");
    String showForm = (String) request.getAttribute("showForm");
%>
<html>
<head>
    <title>User Account Details</title>
    <style>
        a {
            text-decoration: none;
            color: blue;
        }
    </style>
</head>
<body>
    <h2>Account Details</h2>
    <p><strong>NIC:</strong> <%= user.getNic() %></p>
    <p><strong>First Name:</strong> <%= user.getFname() %></p>
    <p><strong>Last Name:</strong> <%= user.getLname() %></p>
    <p><strong>Email:</strong> <%= user.getEmail() %></p>
    <p><strong>Mobile:</strong> <%= user.getMobile() %></p>
    <p><strong>Username:</strong> <%= user.getUsername() %></p>
    <p><strong>Password:</strong> ********</p>

    <form method="get" action="view-account">
        <input type="hidden" name="showForm" value="Change Password"/>
        <input type="submit" value="Change Password"/>
    </form>

    <%
        if ("Change Password".equals(showForm)) {
    %>
    <form method="post" action="view-account">
        <label>New Password:</label>
        <input type="password" name="newPassword" required/>
        <input type="submit" value="Update Password"/>
    </form>
    <%
        }
    %>

    <p><strong>Account ID:</strong> <%= account.getId() %></p>
    <p><strong>Balance:</strong> Rs. <%= account.getBalance() %></p>

    <a href="user-dashboard.jsp">← Back</a>
</body>
</html>
