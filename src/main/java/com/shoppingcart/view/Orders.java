package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;

/**
 * This class is used to display and return orders
 */

public class Orders {
    public static void display(CustomerBean bean, String status) {
        //System.out.println("-----Welcome to shopping cart app-----");
        if(!status.isEmpty()) {
            //System.out.println("\n"+status+"\n");
        }
        //System.out.println(Controller.getOrdersList(bean));

        //System.out.println("Return allowed for orders and items that are ordered within 7 days \nEnter 1 to return an order \nEnter 0 to get back to main menu \nEnter -1 to logout");
        int operation = ScannerInput.nextInt();

        if(operation == 1){
            //System.out.println("Enter the order ID:");
            int orderID = ScannerInput.nextInt();

            Orders.display(bean,Controller.ReturnOrder(bean,orderID));
        }
        else if(operation == 0){
            Index.display("",bean);
        } else if (operation == -1) {
            Home.display("Logged out successfully!! Bye Bye");
        }else {
            Orders.display(bean,"Please enter correct option.");
        }

    }
}
