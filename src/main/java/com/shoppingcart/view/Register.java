package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;
import static com.shoppingcart.controller.Controller.*;

/**
 * This class is used to Get registration details
 */

public class Register {
    public static void display(String Status) {
        //System.out.println("-----Welcome to shopping cart app-----");

        if(!Status.isEmpty()){
            //System.out.println("\n"+Status+"\n");
        }

        //System.out.println("Enter Username");
        String userName= ScannerInput.nextLine();

        //System.out.println("Enter Password:");
        String password= ScannerInput.nextPassword();

        //System.out.println("Re-Enter Password:");
        String rePassword= ScannerInput.nextLine();

        while(!checkPassEqual(password,rePassword)){
            //System.out.println("Error: Passwords dosen't match");
            //System.out.println("Re-Enter Password:");
            rePassword= ScannerInput.nextLine();
        }

        //System.out.println("Enter Mobile Number:");
        String mobileNumber= ScannerInput.nextMno();

        while (checkMobileNoExist(mobileNumber)){
            //System.out.println("Error: Mobile Number already exists.");
            //System.out.println("Enter another Mobile Number:");
            mobileNumber= ScannerInput.nextMno();
        }

        //System.out.println("Enter Email Id:");
        String email= ScannerInput.nextEmail();

        //System.out.println("Enter Date of Birth:(YYYY-MM-DD)");
        String dob= ScannerInput.nextDate();

        //System.out.println("Enter address:");
        String address= ScannerInput.nextLine();

        //System.out.println("Enter Pincode:");
        int pincode= ScannerInput.nextInt();

        CustomerBean bean = new CustomerBean(userName,password,mobileNumber,email,dob,address,pincode);

        if(Controller.append(bean)) {
            Home.display("Registration Successfull!! Happy shopping!!");
        }
        else {
            //System.out.println("Registration Failed!! try again later.");
        }

    }
}
