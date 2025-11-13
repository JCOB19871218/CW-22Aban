<%--
  Created by IntelliJ IDEA.
  User: jacob
  Date: 11/13/2025
  Time: 4:03 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Delete contact</title>
</head>
<body>

<form  action="contact" method="POST">
    <h1>contact register</h1>
    <label for="username">username:</label><br>
    <input type="text" id = "username" name="username" /><br>

    <label for="phoneNumber">phon number:</label><br>
    <input type="text" id="phoneNumber" name="phoneNumber"><br>

    <input type="submit" name="register" value="Register">
</form>

</body>
</html>
