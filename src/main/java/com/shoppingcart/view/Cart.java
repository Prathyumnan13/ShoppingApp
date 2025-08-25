package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;

/**
 * This class is used to display to cart
 */

public class Cart {
    public static void display(CustomerBean bean,String status) {
        //System.out.println("-----Welcome to shopping cart app-----");

        if(!status.isEmpty()){
            //System.out.println("\n"+status+"\n");
        }

        //System.out.println("Your cart details:");
        //System.out.println(Controller.getCart(bean));

        //System.out.println("Enter 1 to checkout and place order:");
        //System.out.println("Enter 2 to remove an item:");
        //System.out.println("Enter 0 to get back to main menu \nEnter -1 to logout");


        int operation = ScannerInput.nextInt();

        if(operation == 1){
            display(bean,Controller.Checkout(bean));
        } else if (operation == 2) {
            //System.out.println("Enter product id to remove:");
            int product_id = ScannerInput.nextInt();
            String Status = Controller.RemoveFromCart(bean,product_id);

            Cart.display(bean,Status);


        } else if(operation == 0){
            Index.display("",bean);
        } else if (operation == -1) {
            Home.display("Logged out successfully!! Bye Bye");
        }else {
            Cart.display(bean,"Please enter correct option:");
        }

    }
}
