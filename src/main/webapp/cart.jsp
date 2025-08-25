<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "com.shoppingcart.controller.Controller,com.shoppingcart.model.CustomerBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping App | Cart</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>

<%@ include file="header.jsp" %>
<%
CustomerBean bean2 = (CustomerBean) session.getAttribute("CustomerBean");
out.println("<pre>"+Controller.getCart(bean2)+"</pre>"); %>
<form action = "checkout" method = "post">
<input type = 'submit' value = "place order">
</form>
</body>
</html>