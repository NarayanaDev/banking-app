<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
<title>Error</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>
    <h2>Something went wrong</h2>
    <pre><%= exception != null ? exception.getMessage() : "" %></pre>
    <a href="index.jsp">Home</a>
</body>
</html>
