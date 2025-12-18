<%@ page import="com.bank.model.User" %>
<%@ page session="true" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
    <%-- <link rel="stylesheet" href="assets/css/style.css"> --%>
</head>
<body>
<div class="container">
    <h2>Welcome, <%= user.getFullName() != null ? user.getFullName() : user.getUsername() %></h2>
    
    <ul>
        <li><a href="account">My Account</a></li>
        <li><a href="transactions">Transactions</a></li>
        <li><a href="checkbalance.jsp">Check Balance</a></li>
        <li><a href="deposit.jsp">Deposit Money</a></li>
        <li><a href="withdraw.jsp">Withdraw Money</a></li>
        <li><a href="transfer.jsp">Transfer Funds</a></li>

        <li><a href="logout">Logout</a></li>
    </ul>

</div>
</body>
</html>
