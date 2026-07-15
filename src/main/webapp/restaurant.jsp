<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="model.Restaurant"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurants</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<h1>🍽 Welcome to TapFood</h1>
<form action="RestaurantServlet" method="get" style="text-align:center; margin:20px;">
    <input type="text"
           name="search"
           placeholder="Search restaurants..."
           style="width:300px;padding:10px;border-radius:8px;border:1px solid gray;">

    <button type="submit">Search</button>
</form>
<div class="restaurant-container"></div>
<%
List<Restaurant> restaurantList =
(List<Restaurant>)request.getAttribute("restaurantList");

if(restaurantList != null){

    for(Restaurant r : restaurantList){
%>

<div class="restaurant-card">

    <img src="images/<%= r.getImage() %>" width="250" height="170">

    <h2>
        <a href="MenuServlet?restaurantId=<%=r.getRestaurantId()%>">
            <%=r.getName()%>
        </a>
    </h2>

    <p>⭐ Rating : <%=r.getRating()%></p>

    <p>📍 Address : <%=r.getAddress()%></p>

</div>

<%
    }
}
%>
</div>
</body>
</html>