<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="lk.jiat.app.model.Account, lk.jiat.app.model.Bank" %>
<%@ page import="lk.jiat.app.model.User" %>
<%@ page session="true" %>
<%
    User user = (User) session.getAttribute("user");
    List<Account> allAccounts = (List<Account>) request.getAttribute("allAccounts");
    List<Bank> allBanks = (List<Bank>) request.getAttribute("allBanks");
%>
<html>
<head><title>Transfer Money</title></head>
<body>
<h2>Transfer Money</h2>

<% if (request.getAttribute("error") != null) { %>
<p style="color: red; font-weight: bold;">
    <%= request.getAttribute("error") %>
</p>
<% } %>

<form action="transfer-money" method="post">
    <label><input type="radio" name="type" value="internal" checked> Internal Transfer</label>
    <label><input type="radio" name="type" value="external"> External Transfer</label><br><br>

    <div id="internal-fields">
        <label>Transfer to Account ID:
            <select name="toAccountId">
                <% for (Account a : allAccounts) {
                    if (a.getUser().getId() != user.getId()) {
                %>
                <option value="<%= a.getId() %>">Account ID: <%= a.getId() %> - User: <%= a.getUser().getUsername() %></option>
                <% }} %>
            </select>
        </label><br>
    </div>

    <div id="external-fields" style="display:none;">
        <label>Select Bank:
            <select name="bankId">
                <% for (Bank bank : allBanks) { %>
                <option value="<%= bank.getId() %>"><%= bank.getBank_name() %></option>
                <% } %>
            </select>
        </label><br>
    </div>

    <label>Amount: <input type="number" name="amount" step="0.01" required></label><br><br>
    <input type="submit" value="Transfer">
</form>

<script>
    const internalFields = document.getElementById("internal-fields");
    const externalFields = document.getElementById("external-fields");
    document.querySelectorAll("input[name='type']").forEach(
        radio => {
            radio.addEventListener("change",
                () => {
                    if (radio.value === "internal") {
                        internalFields.style.display = "block";
                        externalFields.style.display = "none";
                    } else {
                        internalFields.style.display = "none";
                        externalFields.style.display = "block";
                    }
                }
            );
        }
    );
</script>
</body>
</html>

