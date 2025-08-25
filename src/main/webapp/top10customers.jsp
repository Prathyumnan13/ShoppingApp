<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.shoppingcart.controller.Controller" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Top 10 Customers | Shopping App</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>

<%@ include file="header.jsp" %>

<!-- Main Content -->
<div class="container">
    <h2 class="mb-4 text-center">Top 10 Customers</h2>
    <div class="table-responsive">
        <table class="table table-hover table-bordered">
            <thead>
                <tr>
                    <th>Rank</th>
                    <th>Username</th>
                    <th>Savings</th>
                </tr>
            </thead>
            <tbody>
                <% 
                // Fetching top 10 customers from the controller
                String topTenCustomers = Controller.getTopTenweb();
                String[] customersArray = topTenCustomers.split("\n");
                int rank = 1;

                // Loop starts from the second element (skip the first row)
                for (int i = 1; i < customersArray.length; i++) {
                    String customer = customersArray[i].trim();
                    String[] customerDetails = customer.split("\\s+", 2);
                    if (customerDetails.length < 2) continue;
                    String username = customerDetails[0];
                    String savings = customerDetails[1];
                %>
                <tr>
                    <td><%= rank++ %></td>
                    <td><%= username %></td>
                    <td>$<%= savings %></td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
