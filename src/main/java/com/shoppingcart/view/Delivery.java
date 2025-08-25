package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;

/**
 * This class is used to show delivery person his details and change status
 */

public class Delivery {
    public static void display(CustomerBean bean,String status) {
        //System.out.println("-----Welcome to shopping cart app-----");
        if(!status.isEmpty()) //System.out.println("\n"+status+"\n");

        //System.out.println("Your orders:");
        //System.out.println(Controller.getDeliveryOrders(bean));

        //System.out.println("Enter the Order Item ID to change the status: \nEnter 0 to go to main menu\n Enter -1 to logout");
        int id = ScannerInput.nextInt();

        if(id==0){
            Index.display("",bean);
            return;
        } else if (id==-1) {
            Home.display("Logged out successfully!!");
            return;
        }

        //System.out.println("Enter 1 to change to delivered \nEnter 2 to change to package received \nEnter 3 to change to out for delivery");
        int operation = ScannerInput.nextInt();

        while (operation > 3){
            //System.out.println("Please enter correct option:");
            //System.out.println("Enter 1 to change to deliverd \nEnter 2 to change to package recived \nEnter 3 to change to out for delivery");
            operation = ScannerInput.nextInt();
        }

        Delivery.display(bean,Controller.changeStatus(bean,id,operation));

    }
}
