<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "com.shoppingcart.controller.Controller,com.shoppingcart.model.CustomerBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping App | Order History</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>

<%@ include file="header.jsp" %>

Order History:

<%
CustomerBean bean1 = (CustomerBean) session.getAttribute("CustomerBean");
out.println("<pre>"+Controller.getOrdersList(bean1)+"</pre>");%>

</body>
</html>