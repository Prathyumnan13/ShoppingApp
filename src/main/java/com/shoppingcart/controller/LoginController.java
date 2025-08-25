package com.shoppingcart.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.model.CustomerBean;
import com.shoppingcart.service.CustomerService;

/**
 * Servlet implementation class LoginController
 */
@WebServlet("/logincheck")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CustomerBean bean = checkLogin(request.getParameter("mobilenumber"),request.getParameter("password"));
		HttpSession session =request.getSession();
		//System.out.print("loginController");
		//System.out.print("login:("+request.getParameter("username")+","+request.getParameter("password")+") status:");

		if(!ScannerInput.validateMno(request.getParameter("mobilenumber"))) {
			session.setAttribute("Status","Enter 10 digit mobile number only:");
            ////System.out.println("Enter 10 digit mobile number only:");
            response.sendRedirect("login");
    		////System.out.println();
			return;
		}
		if (bean==null){
			session.setAttribute("Status", "No user name found, please register!!");
			////System.out.println("no user");
        }
        else if(bean.getCustomerId()==-1) {
        	session.setAttribute("Status", "Incorrect password for given username.");
        	////System.out.println("password wrong");
        	}
        else{
        	session.setAttribute("CustomerBean", bean);
        	
        	session.setAttribute("Status", "Logged in successfully,Happy shopping!!");
        	////System.out.println("loggedin");
			response.sendRedirect("home");
			return;
        }
		////System.out.println();
		response.sendRedirect("login");
	}
	
	public static CustomerBean checkLogin(String mobileNumber, String password) {
        return CustomerService.checkLogin(mobileNumber,password);
    }

}
