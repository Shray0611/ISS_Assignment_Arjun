<%@ page contentType="text/html;charset=UTF-8" %>
<%
    String user = (String) session.getAttribute("loggedInUser");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>
</head>
<body>
    <h2>Welcome, <%= user %>!</h2>
    <p>You have successfully logged in.</p>
    <form action="logout" method="post">
        <button type="submit">Logout</button>
    </form>
</body>
</html>