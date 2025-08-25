package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;


/**
 * This class is used to display Login page
 */

public class Login {
    static void display() {
        //System.out.println("-----Welcome to shopping cart app-----");

        //System.out.println("Enter your Mobile Number:");
        String mobileNumber = ScannerInput.nextMno();

        //System.out.println("Enter password:");
        String password =ScannerInput.nextLine();

        CustomerBean bean= Controller.checkLogin(mobileNumber,password);
        if (bean==null){
            Home.display("No user name found!!");
        }
        else if(bean.getCustomerId()==-1) {
            Home.display("Incorrect password.");
        }
        else{
                Index.display("Login success!!!",bean);
        }
    }
}
