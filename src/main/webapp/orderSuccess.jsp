<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Success</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>🎉 Order Placed Successfully!</h1>

<p><b>Customer Name:</b> <%= request.getAttribute("name") %></p>

<p><b>Delivery Address:</b> <%= request.getAttribute("address") %></p>

<p><b>Phone Number:</b> <%= request.getAttribute("phone") %></p>

<p><b>Payment Method:</b> <%= request.getAttribute("payment") %></p>

<br>

<h2>🍔 Thank you for ordering with TapFood!</h2>

<a href="RestaurantServlet">
    <button>Order Again</button>
</a>

</body>
</html>