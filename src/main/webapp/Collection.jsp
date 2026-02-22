<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.model.Product" %>

<%
if(session == null || session.getAttribute("user")==null){
    response.sendRedirect("UserLogin.jsp");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Collection - SmartCart</title>
</head>
<body>
<h2>Available Products</h2>

<%
List<Product> products = (List<Product>) request.getAttribute("products");
if(products != null && !products.isEmpty()) {
    for(Product p : products) {
    	out.print(p.getName());
%>
<div style="border:1px solid black; padding:10px; margin:10px;">
    <h3><%= p.getName() %></h3>
    <p><%= p.getDescription() %></p>
    <p>Price: ₹<%= p.getPrice() %></p>
    <form action="CartServlet" method="post">
        <input type="hidden" name="productId" value="<%= p.getId() %>">
        <input type="submit" value="Add To Cart">
        <img src="images/<%= p.getImageUrl() %>" width="200" height="200">
    </form>
</div>
<%
    }
} else {
%>
<p>No products available.</p>
<%
}
%>
</body>
</html>