<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="model.Menu"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu</title>

<link rel="stylesheet" href="css/style.css">

<style>

body{
    background:#f5f5f5;
    font-family:Arial;
}

h1{
    text-align:center;
    color:#d35400;
}

.container{
    display:flex;
    flex-wrap:wrap;
    justify-content:center;
    gap:25px;
}

.card{
    width:280px;
    background:white;
    border-radius:12px;
    overflow:hidden;
    box-shadow:0 0 10px lightgray;
    transition:0.3s;
}

.card:hover{
    transform:translateY(-5px);
}

.card img{
    width:100%;
    height:180px;
    object-fit:cover;
}

.content{
    padding:15px;
}

button{
    width:100%;
    padding:10px;
    background:#ff5722;
    color:white;
    border:none;
    border-radius:6px;
    cursor:pointer;
    font-size:16px;
}

button:hover{
    background:#e64a19;
}

</style>

</head>

<body>

<h1>🍔 Menu</h1>

<div class="container">

<%
List<Menu> menuList = (List<Menu>)request.getAttribute("menuList");

if(menuList != null){

    for(Menu m : menuList){
%>

<div class="card">

    <img src="images/<%= m.getImage() %>">

    <div class="content">

        <h2><%= m.getItemName() %></h2>

        <p>⭐ Rating : <%= m.getRating() %></p>

        <p>📝 <%= m.getDescription() %></p>

        <p><b>₹<%= m.getPrice() %></b></p>

        <p>
        <%= m.isAvailable() ? "✅ Available" : "❌ Not Available" %>
        </p>

        <form action="CartServlet" method="post">

            <input type="hidden" name="menuId" value="<%= m.getMenuId() %>">

            <button type="submit">Add to Cart</button>

        </form>

    </div>

</div>

<%
    }
}else{
%>

<h2>No Menu Items Found!</h2>

<%
}
%>

</div>

</body>
</html>