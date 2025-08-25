<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "com.shoppingcart.controller.Controller, com.shoppingcart.model.CustomerBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping App | Delivery </title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>

<%@ include file = "header.jsp"%>

<%="<pre>"+Controller.getDeliveryOrders((CustomerBean)session.getAttribute("CustomerBean")) +"</pre>"%>

</body>
</html>