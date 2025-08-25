<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping App | Login</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>

<%
if(session.getAttribute("Status")!=null){
	out.print(session.getAttribute("Status"));
	session.invalidate();
	}
%>

<form action = "logincheck" method = "POST">
Enter Mobile number:
<input type = "text" name = "mobilenumber" pattern = "[0-9]{10}" title = "Enter 10 digit mobile number only" maxlength="10"><br>
Enter Password:
<input type = "Password" name = "password" ><br>
<input type = "submit" value = "Start shopping!!"> 
</form>

<br>

<a href = "forgotpassword">Forgot Password</a><br>

didn't register yet? no worries click below link to register:<br>
<a href = "register">Register</a><br>

wanna just check out product?click below link:<br>
<a href = "home">Home</a>
</body>
</html>