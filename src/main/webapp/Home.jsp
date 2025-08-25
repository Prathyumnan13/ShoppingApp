<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "com.shoppingcart.controller.Controller,com.shoppingcart.model.CustomerBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping App | Home</title>
<%@ include file="header.jsp" %>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>

Our top 10 customers and amount they have saved shopping with us:<br>

<%out.println(Controller.getTopTenweb());%>

<form action = "" method = "get">
Search Product by:
<select name="operation" id="cars">
    <option value="3">name</option>
    <option value="4">category</option>
    <option value="5">brand</option>
  </select>
  <input type = "text" name = "search" >
  <input type = "submit" name = "search" value = "Search" >
</form>
Categories you can search on:
<pre>
<%=Controller.getCategories() %></pre><br>
List Of Products:

<%
String name = request.getParameter("search");
String sort = request.getParameter("sort");
String products = Controller.getProducts(0,0,0, "",sort);
int operation = 0;
try{
operation = Integer.valueOf(request.getParameter("operation"));
}
catch(Exception e){	
}
if(operation == 3){
    products = Controller.getProducts(0,0,3,name,sort);
}
else if(operation == 4){
    products = Controller.getProducts(0,0,4, name,sort);
}
else if(operation == 5){
    products = Controller.getProducts(0,0,5, name,sort);
}

out.println("<pre>"+products+"</pre>");%>

<form method = "Post" action = <%="?operation="+request.getParameter("operation")+"&search="+request.getParameter("search")+"&search=Search"%> >
<input type= "submit" name = "sort" value = "asc">
<input type= "submit" name = "sort" value = "desc">
</form>
<form action = "">
<input type= "submit" name = "clear" value = "Clear filter">
</form>
</body>
</html>