<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "com.shoppingcart.controller.Controller,com.shoppingcart.model.CustomerBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping app | Product Review</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>
<%@ include file="header.jsp" %>

Product details:

<%String id = request.getParameter("id");
if(id!=null){
out.println("<pre>"+Controller.getProducts(Integer.valueOf(id),1,0)+"</pre>");
session.setAttribute("ProductID", id);
}
else{
	out.print("No item found!!");
}
%>

<form action = "order" method = "POST">
Enter quantity:
<input type = "text" name = "quantity">
<input type = "submit" name = "buy" value = "add to cart">
<input type = "submit" name = "buy" value = "buy">
</form>

</body>
</html>