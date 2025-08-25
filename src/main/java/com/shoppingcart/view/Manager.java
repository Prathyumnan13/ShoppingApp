package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CustomerBean;
import com.shoppingcart.model.Products;

/**
 * This class is used as main page for manager
 */

public class Manager {
    public static void display(CustomerBean bean, String status) {
        //System.out.println("-----Welcome to shopping cart app-----");
        if(!status.isEmpty()) //System.out.println("\n"+status+"\n");

        //System.out.println("Enter product name to add:");
        String name = ScannerInput.nextLine();

        //System.out.println("Enter stock of product to add:");
        int stock = ScannerInput.nextInt();

        //System.out.println("Enter actual amount of product to add:");
        int amount = ScannerInput.nextInt();

        //System.out.println("Enter the percentage you want profit per product:");
        int percentage = ScannerInput.nextInt();

        //System.out.println("Enter discount percentage of product to add:");
        int discount = ScannerInput.nextInt();

        while(discount > 100){
            //System.out.println("Please enter in percentage:");

            //System.out.println("Enter discount percentage of product to add:");
            discount = ScannerInput.nextInt();
        }

        //System.out.println("Enter units of product to add:");
        String units = ScannerInput.nextLine();

        //System.out.println("Enter category of product to add:");
        String category = ScannerInput.nextLine();

        //System.out.println("Enter brand name of product to add:");
        String brand = ScannerInput.nextLine();

        int discountedAmount = amount + (amount*percentage)/100;
        int amountToDisplay = (discountedAmount*100)/(100-discount);

        //System.out.println("Buying amount: "+amount+" Actual selling amount: "+discountedAmount+" Actual displaying amount without discount: "+amountToDisplay);
        Products products = new Products(name,stock,amountToDisplay,discount,brand,category,amount,units);

        String Status = Controller.AddProduct(products);

        if(Status.contains("Product added successfully")){
            //System.out.println(Status);
            ListProducts.display(bean,"",-2);
        }
        else{
            display(bean,Status);
        }


    }
}
