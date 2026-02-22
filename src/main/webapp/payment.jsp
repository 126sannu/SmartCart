<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.*,com.model.Product" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment Mode</title>
</head>
<body>
<% 
String name = request.getParameter("name");
String mobile = request.getParameter("mobile");
String address = request.getParameter("address");
String city = request.getParameter("city");
String pincode = request.getParameter("pincode");

session.setAttribute("name", name);
session.setAttribute("mobile", mobile);
session.setAttribute("address", address);
session.setAttribute("city", city);
session.setAttribute("pincode", pincode);
%>
<%
List<Product> cart = (List<Product>) session.getAttribute("cart");
double total = 0;

if(cart != null){
    for(Product p : cart){
        total += p.getPrice() * p.getQuantity();
    }
}
%>

<h2>Select Payment Mode</h2>

<h3>Total Amount: $<%= String.format("%.2f", total) %></h3>

<form action="ConfirmPaymentServlet" method="post">

    <input type="radio" name="paymentMode" value="COD" required> Cash On Delivery <br><br>

    <input type="radio" name="paymentMode" value="Card"> Credit/Debit Card <br><br>

    <input type="radio" name="paymentMode" value="UPI"> UPI <br><br>

    <input type="submit" value="Pay Now">

</body>
</html>