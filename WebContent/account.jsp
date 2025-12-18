<%@ page import="com.bank.model.Account" %>
<%@ page session="true" %>
<%
    com.bank.model.Account account = (com.bank.model.Account) request.getAttribute("account");
    if (account == null) { response.sendRedirect("dashboard.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Account</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
    <%-- <link rel="stylesheet" href="assets/css/style.css"> --%>
</head>
<body>
<div class="container">
    <h2>Account Details</h2>
    <p>Account Number: <%= account.getAccountNumber() %></p>
    <p>Balance: <%= account.getBalance() %></p>
    <p>Account Type: <%= account.getAccountType() %></p>
    <a href="transactions">View Transactions</a>
</div>
</body>
</html>
