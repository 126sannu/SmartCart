<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
String user = (String) session.getAttribute("username"); // Session me username check karo
%>

<span style="float:right;">

<% if(user == null){ %>
    <!-- Agar user login nahi hai -->
    <a href="UserLogin.jsp">Login</a>
    <a href="UserRegister.jsp">Register</a>
<% } else { %>
    <!-- Agar user login hai -->
    Welcome, <%= user %>
    <a href="LogoutServlet">Logout</a>
<% } %>

</span>