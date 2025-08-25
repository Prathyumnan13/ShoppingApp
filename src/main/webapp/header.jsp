<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import = "com.shoppingcart.model.CustomerBean"%>
<!-- header.jsp -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="home">Shopping App</a>
                    <span class="navbar-toggler-icon"></span>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link" href="home">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="top10customers.jsp">Top 10 Customers</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="orders">Order History</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="cart">Cart</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="profile">Profile Details</a>
                </li>
                <% CustomerBean bean = (CustomerBean)session.getAttribute("CustomerBean");
                if(bean!=null){
                if("delivery".equals(bean.getRole())){ 
                out.write("<li class='nav-item'><a class='nav-link' href='delivery'>Delivery List</a></li>");}
                if( bean.getRole().equals("manager") || bean.getRole().equals("admin")){
                    out.write("<li class='nav-item'><a class='nav-link' href='addProducts'>Add Products</a></li>");}
                
                if( bean.getRole().equals("admin")){
                	out.write("<li class='nav-item'><a class='nav-link' href='editstatus'>Edit User Status</a></li>");}}%>
                <li class="nav-item">
                    <a class="nav-link" href=<%=bean==null?"login":"logout"%>><%=bean==null?"Login":"Logout"%></a>
                </li>
            </ul>
        </div>
    </div>
</nav>
