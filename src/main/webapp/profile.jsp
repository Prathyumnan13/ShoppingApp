<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "com.shoppingcart.service.CustomerService, com.shoppingcart.model.CustomerBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping App | Profile</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>


<%@ include file="header.jsp" %>
Your profile details:

<%="<pre>"+session.getAttribute("CustomerBean")+"</pre>" %>

<%="Your total savings by just shopping with our page: "+CustomerService.getTotalSavings((CustomerBean)session.getAttribute("CustomerBean")) %>
</body>
</html>