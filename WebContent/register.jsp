<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
    <%-- <link rel="stylesheet" href="assets/css/style.css"> --%>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">

</head>
<body>
<div class="container">
    <h2>Register</h2>
    <form action="register" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <input type="text" name="fullName" placeholder="Full name">
        <input type="email" name="email" placeholder="Email">
        <button type="submit">Create Account</button>
    </form>
    <p style="color:red">
        <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
    </p>
</div>
</body>
</html>
