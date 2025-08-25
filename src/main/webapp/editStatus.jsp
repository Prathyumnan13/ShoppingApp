<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import = "com.shoppingcart.controller.Controller, com.shoppingcart.model.CustomerBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping App | Role Edit</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>


<%@ include file = 'header.jsp' %>
User Details:
<pre><%=Controller.getUserDetails() %></pre>

<form action = "AdminEditStatus" method = "Post">
Enter the id of customer you want to change:
<input type = "text" name = "id"><br>
Enter the status you want to change to:

<select name="operation" id="cars">
    <option value="1">user</option>
    <option value="2">delivery person</option>
    <option value="3">manager</option>
     <option value="4">admin</option>
  </select><br>
<input type = "submit" value = "Change Status">
</form>

</body>
</html>