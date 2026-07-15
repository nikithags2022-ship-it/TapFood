<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>🛒 Checkout</h1>

<form action="OrderServlet" method="post">

    Name:<br>
    <input type="text" name="name" required><br><br>

    Address:<br>
    <textarea name="address" rows="4" cols="30" required></textarea><br><br>

    Phone Number:<br>
    <input type="text" name="phone" required><br><br>

    Payment Method:<br>

    <input type="radio" name="payment" value="Cash on Delivery" checked>
    Cash on Delivery<br>

    <input type="radio" name="payment" value="UPI">
    UPI<br>

    <input type="radio" name="payment" value="Card">
    Card<br><br>

    <input type="submit" value="Place Order">

</form>

</body>
</html>