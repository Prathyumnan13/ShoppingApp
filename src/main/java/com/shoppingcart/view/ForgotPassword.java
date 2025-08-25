package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;

import static com.shoppingcart.controller.Controller.checkPassEqual;

/**
 * this class is used to set password is forget
 */
public class ForgotPassword {
    public static void display() {
        //System.out.println("-----Welcome to shopping cart app-----");

        //System.out.println("Enter your mobile number:");
        String mobileNumber = ScannerInput.nextMno();

        if(Controller.checkMobileNoExist(mobileNumber)){
            //System.out.println("Enter your Date of Birth:");
            String dob = ScannerInput.nextDate();

            if(Controller.CheckMnoDob(mobileNumber,dob)){
                //System.out.println("Enter the New Password:");
                String newPass = ScannerInput.nextPassword();

                //System.out.println("Re-Enter the New Password:");
                String ReNewPass = ScannerInput.nextPassword();

                while(!checkPassEqual(newPass,ReNewPass)){
                    //System.out.println("Password doesn't match each other. Please Re-Enter properly.");
                    //System.out.println("Enter the New Password:");
                    newPass = ScannerInput.nextPassword();

                    //System.out.println("Re-Enter the New Password:");
                    ReNewPass = ScannerInput.nextPassword();
                }
                //System.out.println(Controller.setPassword(newPass,mobileNumber,dob));

            }
            else {
                //System.out.println("incorrect date of birth, please try again.");

            }
        }
        else {
            //System.out.println("No user found please register.");
        }

        Home.display("");

    }
}
