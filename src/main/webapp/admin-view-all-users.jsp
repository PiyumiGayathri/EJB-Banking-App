<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="lk.jiat.app.model.User" %>
<%@ page import="lk.jiat.app.model.Account" %>

<html>
<head>
  <title>View Users</title>
  <style>
    table { width: 90%; border-collapse: collapse; margin: 20px auto; }
    th, td { padding: 10px; border: 1px solid #ccc; }
    th { background-color: #eee; }
    h2 { text-align: center; }
  </style>
</head>
<body>

<h2>Registered Admins</h2>
<table>
  <tr>
    <th>ID</th>
    <th>Username</th>
    <th>Full Name</th>
    <th>Email</th>
    <th>Mobile</th>
  </tr>
  <%
    List<User> admins = (List<User>) request.getAttribute("admins");
    if (admins != null) {
      for (User admin : admins) {
  %>
  <tr>
    <td><%= admin.getId() %></td>
    <td><%= admin.getUsername() %></td>
    <td><%= admin.getFname() %> <%= admin.getLname() %></td>
    <td><%= admin.getEmail() %></td>
    <td><%= admin.getMobile() %></td>
  </tr>
  <%
      }
    }
  %>
</table>

<h2>Registered Users</h2>
<table>
  <thead>
  <tr>
    <th>User ID</th>
    <th>NIC</th>
    <th>Full Name</th>
    <th>Email</th>
    <th>Mobile</th>
    <th>Username</th>
    <th>Role</th>
    <th>Account ID</th>
    <th>Account Type</th>
    <th>Account Status</th>
    <th>Action</th>

  </tr>
  </thead>
  <tbody>
  <%
    List<User> users = (List<User>) request.getAttribute("users");
    for (User user : users) {
      String fullName = user.getFname() + " " + user.getLname();
  %>
  <tr>
    <td><%= user.getId() %></td>
    <td><%= user.getNic() %></td>
    <td><%= fullName %></td>
    <td><%= user.getEmail() %></td>
    <td><%= user.getMobile() %></td>
    <td><%= user.getUsername() %></td>
    <td><%= user.getUserType().getType() %></td>

    <td>
      <%
        List<Account> accounts = user.getAccounts();
        if (accounts != null && !accounts.isEmpty()) {
          for (Account acc : accounts) {
            out.print(acc.getId() + "<br/>");
          }
        } else {
          out.print("No Account");
        }
      %>
    </td>

    <td>
      <%
        if (accounts != null && !accounts.isEmpty()) {
          for (Account acc : accounts) {
            out.print(acc.getAccount_type_id().getAccount_type() + "<br/>");
          }
        } else {
          out.print("No Account Type");
        }
      %>
    </td>
    <td>
    <%
      String statusText = "Active";
      if (accounts != null && !accounts.isEmpty()) {
        for (Account acc : accounts) {
          int status = acc.getStatus();
          if (status == 2) statusText = "Inactive";
          else if (status == 1 || status == 0) statusText = "Active";
          else statusText = "Active";
          out.print(statusText + "<br/>");
        }
      } else {
        out.print("Couldn't proceed");
      }
    %>
  </td>

    <td>
      <%
        if (accounts != null && !accounts.isEmpty()) {
          for (Account acc : accounts) {
            int accountId = acc.getId();
            int status = acc.getStatus();
            System.out.println("account ID"+accountId+", account status:"+status);

            String buttonLabel = (status == 2) ? "Activate" : "Deactivate";
      %>
      <form action="toggleStatus" method="post" style="margin-bottom: 5px;">
        <input type="hidden" name="accountId" value="<%= accountId %>"/>
        <input type="hidden" name="currentStatus" value="<%= status %>"/>
        <button type="submit"><%= buttonLabel %></button>
      </form>
      <%
          }
        }
      %>
    </td>
  </tr>
  <%
    }
  %>
  </tbody>
</table>
<a href="admin-dashboard.jsp">← Back</a>
</body>
</html>