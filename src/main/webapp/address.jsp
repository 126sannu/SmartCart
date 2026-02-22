<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delivery Address.</title>
</head>
<body>
<h2>Enter Delivery Address</h2>

<form action="payment.jsp" method="post">

    Full Name: <input type="text" name="name" required><br><br>

    Mobile Number: <input type="text" name="mobile" required><br><br>

    Address: <textarea name="address" required></textarea><br><br>

    City: <input type="text" name="city" required><br><br>

    Pincode: <input type="text" name="pincode" required><br><br>

    <input type="submit" value="Continue to Payment">

</form>

</body>
</html>