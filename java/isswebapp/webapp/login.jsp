<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <script src="authValidation.js"></script>
</head>
<body>
    <h2>Login</h2>

    <% String error = (String) request.getAttribute("error");
       if (error != null) { %>
        <p style="color:red;"><%= error %></p>
    <% } %>

    <% String msg = (String) request.getAttribute("message");
       if (msg != null) { %>
        <p style="color:green;"><%= msg %></p>
    <% } %>

    <form action="login" method="post" onsubmit="return validateLoginForm()">
        <label>Username: <input type="text" id="loginUser" name="username"></label><br><br>
        <label>Password: <input type="password" id="loginPass" name="password"></label><br><br>
        <button type="submit">Login</button>
    </form>

    <p id="clientError" style="color:red;"></p>
    <p>New user? <a href="register.jsp">Register here</a></p>
</body>
</html>