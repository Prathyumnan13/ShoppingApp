package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;

/**
* This class is ued to display for changing status by admin
 */

public class Admin {
    public static void display(CustomerBean bean, String s) {
        //System.out.println("-----Welcome to shopping cart app-----");
        if(!s.isEmpty()) //System.out.println("\n"+s+"\n");

        //System.out.println(Controller.getUserDetails());

        //System.out.println("Enter the id of customer you want to edit: \nEnter 0 to go to main menu \nEnter -1 to logout");
        int id = ScannerInput.nextInt();

        while(id == bean.getCustomerId()){
            //System.out.println("You can't edit your own power.");
            //System.out.println("Enter the id of customer you want to edit:");
            id = ScannerInput.nextInt();
        }

        if(id==0){
            Index.display("",bean);
        } else if (id==-1) {
            Home.display("Logged out successfully!!");
        }

        //System.out.println("Enter 1 to change to user");
        //System.out.println("Enter 2 to change to delivery person");
        //System.out.println("Enter 3 to change to manager");
        //System.out.println("Enter 4 to change to admin");

        int operation = ScannerInput.nextInt();

        while(operation>4){
            //System.out.println("\nPlease enter correct option:");
            //System.out.println("Enter 1 to change to user");
            //System.out.println("Enter 2 to change to delivery person");
            //System.out.println("Enter 3 to change to manager");
            //System.out.println("Enter 4 to change to admin");

            operation = ScannerInput.nextInt();
        }

        display(bean,Controller.changeRole(bean,id,operation));
    }
}
