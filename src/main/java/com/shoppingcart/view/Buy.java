package com.shoppingcart.view;

import com.shoppingcart.ScannerInput;
import com.shoppingcart.controller.Controller;
import com.shoppingcart.model.CartBean;
import com.shoppingcart.model.CustomerBean;
import com.shoppingcart.model.OrderItemsBean;
import com.shoppingcart.model.OrdersBean;

/**
 * This class is ued to display buy page, either to add to cart or to buy.
 */

public class Buy {
    public static void buy(CustomerBean bean,String Status) {
        //System.out.println("-----Welcome to shopping cart app-----");

        if(!Status.isEmpty()){
            //System.out.println("\n"+Status+"\n");
        }

        //System.out.println("Enter the product_id:");
        int productID= ScannerInput.nextInt();

        //System.out.println("Enter the Quantity you want to buy:");
        int quantity=ScannerInput.nextInt();

        String result = Controller.getProducts(productID,quantity,0);
        //System.out.println(result);
        if((!result.equals("No id found with given input!!"))&&(!result.contains("Out Of Stock"))){

            //System.out.println("Enter 1 if you want to buy \nEnter 2 if you want to add to cart");
            //System.out.println("Enter 0 to get back to main menu \nEnter -1 to logout");
            int operation = ScannerInput.nextInt();

            if(operation==1){
                int delivery_id=Controller.getDeliveryId(bean);
                if ( delivery_id == -1 ){
                    Index.display("No delivery persons available at your area, sorry can't order.",bean);
                    return;
                }

                OrdersBean orderBean =new OrdersBean( bean.getCustomerId(), delivery_id, Controller.getTotalAmount(productID,quantity));
                OrderItemsBean orderItemsBean =new OrderItemsBean(productID,quantity);


                String status = Controller.buy(orderItemsBean, orderBean,false);
                if(!status.contains("Out of stock")){
                Orders.display(bean,status);}
                else {
                    Index.display(status,bean);
                }

            }
            if(operation==2){
                CartBean cartBean=new CartBean(productID, bean.getCustomerId(), quantity);
                String status = Controller.addToCart(cartBean);
                Cart.display(bean,status);
            }
            else if(operation==0){
                Index.display("",bean);
            } else if (operation==-1) {
                Home.display("Logged out successfully!!");
            }
        }else {
            Index.display(result,bean);
        }



    }
}
