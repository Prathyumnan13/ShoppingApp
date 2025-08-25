package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.service.CustomerService;
import com.shoppingcart.model.CustomerBean;

/**
 * This class is used to display profile details
 */

public class Profile {
    public static void display(CustomerBean bean) {
        //System.out.println("-----Welcome to shopping cart app-----");

        //System.out.println("\nYour profile details:\n");
        //System.out.println(bean);

        //System.out.println("\nYour total savings by just shopping with our page: "+getTotalSavings(bean));

        //System.out.println("\nEnter 0 to get back to main menu \nEnter -1 to logout");
        int operation = ScannerInput.nextInt();

        if(operation==0){
            Index.display("",bean);
        } else if (operation==-1) {
            Home.display("Logged out successfully!!");
        }
        else {
            //System.out.println("Please enter correct option:");
            Profile.display(bean);
        }
    }

    private static String getTotalSavings(CustomerBean bean) {
        return CustomerService.getTotalSavings(bean);
    }
}
