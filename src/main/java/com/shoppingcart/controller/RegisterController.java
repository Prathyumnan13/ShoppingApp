package com.shoppingcart.controller;

import static com.shoppingcart.controller.Controller.checkMobileNoExist;
import static com.shoppingcart.controller.Controller.checkPassEqual;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.shoppingcart.ScannerInput;
import com.shoppingcart.model.CustomerBean;

/**
 * Servlet implementation class RegisterController
 */
@WebServlet("/registercheck")
public class RegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session =request.getSession();
		String userName = request.getParameter("username");
		////System.out.println("Enter Username: "+userName);
		
        String password= request.getParameter("password");
        ////System.out.println("Enter Password: "+password);
        if(!ScannerInput.validatePassword(password)){
            ////System.out.println("Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
            session.setAttribute("Status","Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
            response.sendRedirect("register");
    		////System.out.println();
            return;
        }
        
        String rePassword= request.getParameter("repassword");
        ////System.out.println("Re-Enter Password: "+rePassword);
        if(!ScannerInput.validatePassword(rePassword)){
            ////System.out.println("Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
            session.setAttribute("Status","Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
            response.sendRedirect("register");
    		////System.out.println();
            return;
        }
        
        if(!checkPassEqual(password,rePassword)){
            ////System.out.println("Error: Passwords dosen't match");
			session.setAttribute("Status","Error: Passwords dosen't match");
            response.sendRedirect("register");
    		////System.out.println();
            return;
        }
        
        
        String mobileNumber = request.getParameter("mobileNumber");
        ////System.out.println("Enter Mobile Number:"+mobileNumber);

        if (checkMobileNoExist(mobileNumber)){
            ////System.out.println("Error: Mobile Number already exists.");
            ////System.out.println("Enter another Mobile Number:");
            session.setAttribute("Status","Error: Mobile Number already exists.");
            response.sendRedirect("register");
    		////System.out.println();
            return;
        }
        
        String email = request.getParameter("email");
        ////System.out.println("Enter Email Id: "+email);
        if(!ScannerInput.validateEmail(email)) {
            session.setAttribute("Status","Enter Your email in (a@b.c) format");
            response.sendRedirect("register");
    		////System.out.println();
            return;
        }
        
        String dob = request.getParameter("dob");
        ////System.out.println("Enter Date of Birth:(YYYY-MM-DD)");
        if(!ScannerInput.validateDate(dob)) {
            session.setAttribute("Status","Enter date only in YYYY-MM-DD format, should be within a decet atleast");
            response.sendRedirect("register");
    		////System.out.println();
            return;
        }
        
        String address= request.getParameter("address");
        ////System.out.println("Enter address: "+address);
        
        String pincode= request.getParameter("pincode");
        ////System.out.println("Enter Pincode: "+pincode);
        if(!ScannerInput.validatePincode(pincode)) {
            session.setAttribute("Status","Enter 6 digit pincode only");
            response.sendRedirect("register");
    		////System.out.println();
            return;
        }
        

        CustomerBean bean = new CustomerBean(userName,password,mobileNumber,email,dob,address,Integer.valueOf(pincode));

        if(Controller.append(bean)) {
            session.setAttribute("Status","Registration Successfull!! Happy shopping!!");
            response.sendRedirect("login");
    		////System.out.println();
            return;
        }
        else {
            ////System.out.println("Registration Failed!! try again later.");
            session.setAttribute("Status","Registration Failed!! try again later.");
            response.sendRedirect("register");
    		////System.out.println();
            return;

        }
	}

}
