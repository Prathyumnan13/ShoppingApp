package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;

/**
 * this class is used to show get if login, register or forget password
 */

public class Home {
    public static void display(String status){
        //System.out.println("-----Welcome to shopping cart app-----");
        if (!status.isEmpty()){
            //System.out.println("\n"+ status +"\n");
        }

        //System.out.println("Enter 1 if you want  to login\nEnter 2 if you want to register\nEnter 3 if you forgot password");

        int option = ScannerInput.nextInt();

        if(option == 1){
            Login.display();
        }
        else if (option == 2) {
            Register.display("");
        }
        else if (option == 3) {
            ForgotPassword.display();
        }
        else{
            Home.display("Error:Enter the correct option:");
        }


    }
}
