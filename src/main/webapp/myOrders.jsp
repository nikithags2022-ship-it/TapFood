<%@ page import="java.util.List" %>
<%@ page import="model.Order" %>

<html>
<head>
    <title>My Orders</title>
</head>

<body>

<h2>My Orders</h2>

<table border="1">
<tr>
    <th>Order ID</th>
    <th>Date</th>
    <th>Total Amount</th>
    <th>Status</th>
    <th>Payment Mode</th>
</tr>

<%
List<Order> orders = (List<Order>) request.getAttribute("orders");

if(orders != null && !orders.isEmpty()) {

    for(Order order : orders) {
%>

<tr>
    <td><%= order.getOrderId() %></td>
    <td><%= order.getOrderDate() %></td>
    <td><%= order.getTotalAmount() %></td>
    <td><%= order.getStatus() %></td>
    <td><%= order.getPaymentMode() %></td>
</tr>

<%
    }

} else {
%>

<tr>
    <td colspan="5">No Orders Found</td>
</tr>

<%
}
%>

</table>

</body>
</html>