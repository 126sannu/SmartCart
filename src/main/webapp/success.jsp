<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%
String mode = (String) request.getAttribute("paymentMode");
String orderId = (String) request.getAttribute("orderId");
String name = (String) session.getAttribute("name");
String mobile = (String) session.getAttribute("mobile");
String address = (String) session.getAttribute("address");
String city = (String) session.getAttribute("city");
String pincode = (String) session.getAttribute("pincode");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Order Success..</title>
</head>
<body>
<h2>Order Confirmed ✅</h2>

<h3>Order ID: <%= orderId %></h3>

<h3>Payment Mode: <%= mode %></h3>

<h4>Thank You For Shopping With Us ❤️</h4>

<br>
<a href="products.jsp">Continue Shopping</a>
<h3>Delivery Details:</h3>

<p>
Name: <%= name %> <br>
Mobile: <%= mobile %> <br>
Address: <%= address %> <br>
City: <%= city %> <br>
Pincode: <%= pincode %>
</p>

</body>
</html>