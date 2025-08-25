package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;

/**
 * This class is used to list products and perform operations
 */

public class ListProducts {
    public static void display(CustomerBean bean, String status, int diaplayAll) {
        //System.out.println("-----Welcome to shopping cart app-----");
        //System.out.println("\nOur top 10 customers and amount they have saved shopping with us:");
        //System.out.println(Controller.getTopTen());
        //System.out.println("Products list:\n");

        if(!status.isEmpty()) {
            //System.out.println(status + "\n");
        }

        if(diaplayAll == -2){
            //System.out.println(Controller.getProducts(0,0,0, "",""));}

        //System.out.println("Enter 1 to buy ");
        //System.out.println("Enter 2 to search by id " +
                "\n Enter 3 to search by name " +
                "\n Enter 4 to search by category " +
                "\nEnter 5 to search by brand" +
                "\nEnter 6 to sort by increasing amount" +
                "\nEnter 7 to sort by decreasing amount " +
                "\nEnter -2 to display all items list " +
                "\nEnter 0 to get back to main menu ");
        //System.out.println("Enter -1 to "+(bean==null?"login":"logout"));
        int operation = ScannerInput.nextInt();

        if(operation == 1){
            if(bean == null){
                Home.display("Please login to buy.");
            }
            else {
                Buy.buy(bean, "");
            }
        }
        else if(operation == 2){
            //System.out.println("Enter Product ID:");
            int productID = ScannerInput.nextInt();

            display(bean,Controller.getProducts(0,0,2, String.valueOf(productID),""),0);
        }
        else if(operation == -2){
            display(bean,"",-2);
        }
        else if(operation == 3){
            //System.out.println("Enter Product Name:");
            String Name = ScannerInput.nextLine();

            display(bean,Controller.getProducts(0,0,3,Name,""),0);
        }
        else if(operation == 4){
            //System.out.println("Enter Product Category:");
            String category = ScannerInput.nextLine();

            display(bean,Controller.getProducts(0,0,4, category,""),0);
        }
        else if(operation == 5){
            //System.out.println("Enter Product brand:");
            String brand = ScannerInput.nextLine();

            display(bean,Controller.getProducts(0,0,5, brand,""),0);
        }
//        else if(operation == 6){
//            display(bean,Controller.getProducts(0,0,6, ""),0);
//        }
//        else if(operation == 7){
//            display(bean,Controller.getProducts(0,0,7, ""),0);
//        }
        else if(operation==0){
            if(bean == null){
                Home.display("");
            }
            else {
                Index.display("", bean);
            }
        } else if (operation==-1) {
            if (bean == null) {
                Login.display();
            } else {
                Home.display("Logged out successfully!!");
            }
        }
        else {
            //System.out.println("Please enter correct option:");
            ListProducts.display(bean,"",-2);
        }
    }
}
