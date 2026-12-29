<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
    <script src="authValidation.js"></script>
</head>
<body>
    <h2>Register</h2>

    <% String error = (String) request.getAttribute("error");
       if (error != null) { %>
        <p style="color:red;"><%= error %></p>
    <% } %>

    <form action="register" method="post" onsubmit="return validateRegisterForm()">
        <label>Username: <input type="text" id="regUser" name="username"></label><br><br>
        <label>Password: <input type="password" id="regPass" name="password"></label><br><br>
        <label>Confirm Password: <input type="password" id="regConfirm" name="confirmPassword"></label><br><br>
        <button type="submit">Register</button>
    </form>

    <p id="clientError" style="color:red;"></p>
    <p>Already have an account? <a href="login.jsp">Login here</a></p>
</body>
</html>