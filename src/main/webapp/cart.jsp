<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.*,com.model.Product" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping Cart</title>
</head>
<body>
<h2>Your Cart</h2>
<%
List<Product> cart = (List<Product>) session.getAttribute("cart");
double total = 0;

if(cart != null && !cart.isEmpty()) 
{
    for(Product p : cart) {
        total += p.getPrice()* p.getQuantity();
    
%>

<div style="border:1px solid black; padding:10px; margin:10px;">
    <h3><%= p.getName() %></h3>
<p><%= p.getDescription() %></p>
<p>Price: ₹<%= p.getPrice() %> | Quantity: <%= p.getQuantity() %></p>
<img src="<%= p.getImageUrl() %>" width="150" height="150">
</div>
<%
    }
%>
<h3>Total: $<%= total %></h3>
<a href="collection.jsp">Continue Shopping</a> | 
<a href="address.jsp">Proceed to Payment</a>
<%
} else {
%>
<p>Your cart is empty.</p>
<a href="collection.jsp">Go to Products</a>
<%
}
%>
</body>
</html>