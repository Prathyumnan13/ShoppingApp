package com.shoppingcart.view;

import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;

import static com.shoppingcart.ScannerInput.*;

/**
 * This class is used as the page after login and as a home page
 */

public class Index {
    public static void display(String s, CustomerBean bean) {
        //System.out.println("-----Welcome to shopping cart app-----");

        //System.out.println("Our top 10 customers and amount they have saved shopping with us:");
        //System.out.println(Controller.getTopTen());

        if(!s.isEmpty()) //System.out.println("\n"+s+"\n");

        //System.out.println("Enter 1 to show list of products and buy");
        //System.out.println("Enter 2 to show your profile");
        //System.out.println("Enter 3 to show you order history");
        //System.out.println("Enter 4 to show your cart and checkout");
        //System.out.println("Enter 5 to Logout");
        if( bean.getRole().equals("delivery")){
            //System.out.println("Enter 6 to show you delivery details and change the delivery status");
        }
        if( bean.getRole().equals("manager") || bean.getRole().equals("admin")){
            //System.out.println("Enter 6 to add products");
        }
        if( bean.getRole().equals("admin")){
            //System.out.println("Enter 7 to add the user status");
        }


        int operation = nextInt();

        if(operation==1){
            ListProducts.display(bean,"",-2);
        }
        else if(operation==2){
            Profile.display(bean);
        }
        else if(operation==3){
            Orders.display(bean,"");
        }
        else if(operation==4){
            Cart.display(bean,"");
        }
        else if(operation==5){
            Home.display("Logged Out Successfully!!!");
        }
        else if((bean.getRole().equals("delivery") && (operation==6))){
            Delivery.display(bean,"");
        }
        else if( bean.getRole().equals("manager") || bean.getRole().equals("admin") && (operation==6)){
            Manager.display(bean,"");
        }
        else if(bean.getRole().equals("admin") && (operation==7)){
            Admin.display(bean,"");
        }
        else {
            Index.display("Error:Please enter correct option",bean);
        }


    }
}
