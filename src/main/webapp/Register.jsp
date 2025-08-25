<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping App | Register</title>
</head>
<body>
<%response.setHeader("Cache-Control","no-cache,no-store,must-revalidate"); %>

<%
if(session.getAttribute("Status")!=null){
	out.print(session.getAttribute("Status"));
	session.invalidate();
	}
%>

<form action = "registercheck" Method = "POST">
Enter username:
<input type = "text" name = "username"><br>
Enter new password:
<input type = "password" name = "password" pattern = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[a-z]).{8,}$" title = "Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8."><br>
Re - Enter new password:
<input type = "password" name = "repassword" pattern = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[a-z]).{8,}$" title = "Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8."><br>
Enter Mobile number:
<input type = "text" name = "mobileNumber" pattern = "[0-9]{10}" title = "Enter 10 digit mobile number only" maxlength="10"><br>
Enter email:
<input type = "text" name = "email" pattern = ".+@.+[.]+.+" title = "Enter Your email in (a@b.c) format only"><br>
Enter date of birth:
<input type = "text" name = "dob" pattern = "[0-9]{4}-[0-9]{2}-[0-9]{2}" title = "Enter date in YYYY-MM-DD"><br>
Enter address:
<input type = "text" name = "address"><br>
Enter Pincode:
<input type = "text" name = "pincode" pattern = "[0-9]{6}" title = "Enter 10 digit mobile number only" maxlength="6"><br>
<input type = "submit" value = "Register">
</form><br>

already have an account?<a href = "login">login</a>
</body>
</html>