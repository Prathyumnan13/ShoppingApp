<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import = "com.shoppingcart.controller.Controller"%>
<!DOCTYPE html>
<html>
<head>
    <title>Shopping App | Add Product</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>
<%@ include file="header.jsp" %>

Categories available now:
<pre>
<%=Controller.getCategories() %></pre><br>

You can enter new category if you want:<br>
    <h1>Add Product</h1>
    <form action="processProduct" method="post">
        Product Name: <input type="text" name="name" required><br>
        Stock: <input type="number" name="stock" required><br>
        Actual Amount: <input type="number" name="amount" required><br>
        Profit Percentage(in %): <input type="number" name="percentage" required><br>
        Discount Percentage(in %): <input type="number" name="discount" required><br>
        Units: <input type="text" name="units" required><br>
        Category: <input type="text" name="category" required><br>
        Brand: <input type="text" name="brand" required><br>
        <button type="submit">Add Product</button>
    </form>
</body>
</html>
