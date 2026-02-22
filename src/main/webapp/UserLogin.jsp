<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<html>
<head>
    <title>User Login - SmartCart</title>
</head>

<body>

<%@ include file="header.jsp" %>

<h2 align="center">User Login</h2>

<form action="LoginServlet" method="post" style="width:300px; margin:auto;">

    Username:
    <input type="text" name="email" required><br><br>

    Password:
    <input type="password" name="password" required><br><br>

    <input type="submit" value="Login">

</form>

</body>
</html>