package com.shoppingcart.controller;

import static com.shoppingcart.controller.Controller.checkPassEqual;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.shoppingcart.ScannerInput;
import com.shoppingcart.service.CustomerService;

@WebServlet("/forgotpasswordcheck")
public class ForgotPasswordController extends HttpServlet{
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String mobileNumber = req.getParameter("mobileNumber");
        HttpSession session = req.getSession();
		////System.out.println("Enter your mobile number:"+mobileNumber);


        if(Controller.checkMobileNoExist(mobileNumber)){
            String dob = req.getParameter("dob");
            ////System.out.println("Enter your Date of Birth:"+dob);


            if(Controller.CheckMnoDob(mobileNumber,dob)){
                String newPass = req.getParameter("password");
                ////System.out.println("Enter the New Password:"+newPass);
                if(!ScannerInput.validatePassword(newPass)){
                    ////System.out.println("Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
                    session.setAttribute("Status","Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
                    resp.sendRedirect("forgotpassword");
            		////System.out.println();
                    return;
                }
                
                String ReNewPass = req.getParameter("repassword");
                ////System.out.println("Re-Enter the New Password:"+ReNewPass);
                if(!ScannerInput.validatePassword(ReNewPass)){
                    ////System.out.println("Re-Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
                    session.setAttribute("Status","Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
                    resp.sendRedirect("forgotpassword");
            		////System.out.println();
                    return;
                }

                if(!checkPassEqual(newPass,ReNewPass)){
                    ////System.out.println("Password doesn't match each other. Please Re-Enter properly.");
                    session.setAttribute("Status","Password doesn't match each other. Please Re-Enter properly.");
                }
                else 
                {
                ////System.out.println(Controller.setPassword(newPass,mobileNumber,dob));
                Controller.setPassword(newPass,mobileNumber,dob);
                session.setAttribute("Status","Password Re-Set SuccessFul.");
        		////System.out.println();
                resp.sendRedirect("login");
                return;
                }

            }
            else {
                ////System.out.println("incorrect date of birth, please try again.");
                session.setAttribute("Status","incorrect date of birth, please try again.");

            }
        }
        else {
            ////System.out.println("No user found please register.");
            session.setAttribute("Status","No user found please register.");

        }
		////System.out.println();
        resp.sendRedirect("forgotpassword");
	}
	
	public static boolean CheckMnoDob(String mobileNumber, String dob) {
        return CustomerService.CheckMnoDob(mobileNumber,dob);
    }
}
