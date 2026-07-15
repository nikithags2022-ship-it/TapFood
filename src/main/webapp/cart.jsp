<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList"%>
<%@ page import="model.CartItem"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cart</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>🛒 Your Cart</h1>

<%
ArrayList<CartItem> cart =
(ArrayList<CartItem>)session.getAttribute("cart");

float grandTotal = 0;

if(cart != null && !cart.isEmpty()){

    for(CartItem item : cart){

        grandTotal += item.getTotalPrice();
%>

<hr>

<h2><%= item.getMenu().getItemName() %></h2>

<p>Price : ₹<%= item.getMenu().getPrice() %></p>

<p>
Quantity :

<form action="CartServlet" method="post" style="display:inline;">

    <input type="hidden" name="menuId"
           value="<%= item.getMenu().getMenuId() %>">

    <button type="submit" name="action" value="decrease">-</button>

    <b><%= item.getQuantity() %></b>

    <button type="submit" name="action" value="increase">+</button>

</form>
<form action="CartServlet" method="post" style="display:inline; margin-left:10px;">

    <input type="hidden" name="menuId"
           value="<%= item.getMenu().getMenuId() %>">

    <button type="submit" name="action" value="remove">
        🗑 Remove
    </button>

</form>

</p>

<p>Total : ₹<%= item.getTotalPrice() %></p>

<%
    }
%>

<hr>

<h2>Grand Total : ₹<%= grandTotal %></h2>
<hr>

<a href="checkout.jsp">
    <button>Proceed to Checkout</button>
</a>
<%
}else{
%>

<h3>Your cart is empty!</h3>

<%
}
%>

</body>
</html>