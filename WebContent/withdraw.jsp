<%@ page import="com.bank.model.User" %>
<%@ page session="true" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Withdraw Money</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">

    <%-- <link rel="stylesheet" href="assets/css/style.css"> --%>
</head>
<body>

<div class="container">
    <h2>Withdraw Money</h2>

    <form action="transactions" method="post">
        <input type="hidden" name="type" value="WITHDRAW" />

        <label>Amount:</label><br>
        <input type="number" step="0.01" name="amount" required><br><br>

        <label>Description:</label><br>
        <input type="text" name="description"><br><br>

        <button type="submit">Withdraw</button>
    </form>

    <br>
    <a href="dashboard.jsp">Back</a>
</div>

</body>
</html>
