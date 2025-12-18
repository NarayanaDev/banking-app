<%@ page import="java.util.List, com.bank.model.Transaction, com.bank.model.Account" %>
<%@ page session="true" %>
<%
    List<Transaction> list = (List<Transaction>) request.getAttribute("transactions");
    Account account = (Account) request.getAttribute("account");
    if (account == null) { response.sendRedirect("dashboard.jsp"); return; }
    String txError = (String) session.getAttribute("txError");
    if (txError != null) { session.removeAttribute("txError"); }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Transactions</title>
    <%-- <link rel="stylesheet" href="assets/css/style.css"> --%>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">

</head>
<body>
<div class="container">
    <h2>Transactions - <%= account.getAccountNumber() %></h2>
    <h3>Balance: <%= account.getBalance() %></h3>

    <h3>Transfer to another account</h3>
    <form action="transactions" method="post">
        <input type="hidden" name="type" value="TRANSFER">
        <input type="text" name="targetAccountNumber" placeholder="Target Account Number" required>
        <input type="text" name="amount" placeholder="Amount" required>
        <input type="text" name="description" placeholder="Description">
        <button type="submit">Transfer</button>
    </form>
    
    <% if (txError != null) { %>
        <p style="color:red"><%= txError %></p>
    <% } %>

    <h3>Recent Transactions</h3>
    <table>
        <tr><th>Type</th><th>Amount</th><th>Description</th><th>Date</th></tr>
        <% if (list != null) {
            for (Transaction t : list) { %>
                <tr>
                    <td><%= t.getTxnType() %></td>
                    <td><%= t.getAmount() %></td>
                    <td><%= t.getDescription() %></td>
                    <td><%= t.getCreatedAt() %></td>
                </tr>
        <%  }
        } %>
    </table>

    <a href="dashboard.jsp">Back to Dashboard</a>
</div>
</body>
</html>
