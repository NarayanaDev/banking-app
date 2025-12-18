 <%@ page contentType="text/html;charset=UTF-8" import="com.bank.model.User, com.bank.model.Account, com.bank.dao.AccountDAO" %>
<%@ page session="true" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.jsp"); return; }

    Account acc = AccountDAO.getAccountByUserId(user.getUserId());
%>
<!DOCTYPE html>
<html>
<head>
    <title>Check Balance</title>
    <%-- <link rel="stylesheet" href="assets/css/style.css"> --%>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">

</head>
<body>
<div class="container">

    <h2>Your Account Balance</h2>

    <p><strong>Account Number:</strong> <%= acc.getAccountNumber() %></p>
    <p><strong>Balance:</strong> ₹ <%= acc.getBalance() %></p>

    <br>
    <a href="dashboard.jsp">Back</a>

</div>
</body>
</html>
