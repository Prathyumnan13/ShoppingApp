package com.shoppingcart.service;

import com.shoppingcart.controller.Controller;
import com.shoppingcart.dao1.CartDaoImpl;
import com.shoppingcart.dao1.ProductsDaoImpl;
import com.shoppingcart.model.CartBean;
import com.shoppingcart.model.CustomerBean;
import com.shoppingcart.model.OrderItemsBean;
import com.shoppingcart.model.OrdersBean;
import com.shoppingcart.view.Cart;
import com.shoppingcart.view.Index;
import java.sql.*;

/**
 * This class is used as DAO to cart
 */

public class CartService {
    public static String getCart(CustomerBean bean) {
        try {
            ResultSet set1 = CartDaoImpl.getCart(bean);
            int Sum = 0;
            int SumDiscount = 0;

            int[] maxes = new int[10];

            if(!set1.next()){
                return "\nYour cart is empty, we have items to fill, pick your items\n";
            }
            //getting max length of value in each column of the table
            do {
                for(int i=0;i<10;i++){
                    if(maxes[i]<set1.getString(i+1).length()){
                        maxes[i]=set1.getString(i+1).length();
                    }
                }
            }while(set1.next());

            String[] columns = {"Product ID","Product Name","Amount per piece","Discount","Discounted price per piece","Quantity","Discounted Total Amount","Units","Savings","In stock"};

            for(int i=0;i<10;i++){
                if(maxes[i]<columns[i].length()){
                    maxes[i]=columns[i].length();
                }
            }
            ResultSet resultSet = CartDaoImpl.getCart(bean);//getting result set again
            StringBuilder stringBuilder = new StringBuilder("");

            //adding columns first:
            for(int i=1; i<11;i++){
                String column = columns[i-1];
                stringBuilder.append(column);

                //adding space to compensate the length of each column
                for(int j = 0; j<maxes[i-1]- column.length(); j++){
                    stringBuilder.append(" ");
                }
                stringBuilder.append("  ");
            }

            //to get the next row in next line
            stringBuilder.append("\n");

            //adding all rows of result set to string
            while (resultSet.next()) {
                SumDiscount +=resultSet.getInt(9);
                Sum += resultSet.getInt(7);
                if (resultSet.getInt(3) > 0) {
                    for (int i = 1; i < 11; i++) {
                        String valuesFromResult = resultSet.getString(i);
                        stringBuilder.append(valuesFromResult);
                        //adding space to compensate the length of each column
                        for (int j = 0; j < maxes[i - 1] - valuesFromResult.length(); j++) {
                            stringBuilder.append(" ");
                        }
                        stringBuilder.append("  ");
                    }
                    stringBuilder.append("<a href = 'removecart?id="+resultSet.getInt(1)+"'>Remove this item</a>");             //to get the next row in next line
                    stringBuilder.append("\n");
                }
            }
            stringBuilder.append("Total Amount: "+Sum+" (Yah, you SAVE "+SumDiscount+" Rupees in this order.)\n");
            return stringBuilder.toString();

        } catch (SQLException e) {
            //System.out.println("There was an error please try again later.");
            
            return "";
        }
    }

    public static String addToCart(CartBean cartBean) {
        if(CartDaoImpl.isThereInCart(cartBean.getCustomerID(),cartBean.getProductID())){
            return CartDaoImpl.UpdateCart(cartBean.getQuantity(),cartBean.getCustomerID(),cartBean.getProductID())?"Successfully added to cart":"Error, Please try again later";
        }
        else {
            return CartDaoImpl.insertIntoCart(cartBean.getProductID(), cartBean.getCustomerID(), cartBean.getQuantity()) ? "Successfully added to cart" : "Failed to add to cart";
        }
    }

    public static String Checkout(CustomerBean bean) {
        StringBuilder OutOfStock = new StringBuilder("The following items are out of stock: \n");

        int osFlag = 0;
        int isOrderIDInc = 0;

        try {
            ResultSet set = CartDaoImpl.getCartOnly(bean);

            if(set.next()){
                do{
                    int delivery_id= Controller.getDeliveryId(bean);
                    if ( delivery_id == -1 ){
                        return "No delivery persons available at your area, sorry can't order.";
                    }

                    OrdersBean orderBean =new OrdersBean( bean.getCustomerId(), delivery_id, Controller.getTotalAmount(set.getInt(1),set.getInt(3)));
                    OrderItemsBean orderItemsBean =new OrderItemsBean(set.getInt(1),set.getInt(3));

                    String status = Controller.buy(orderItemsBean, orderBean,!(isOrderIDInc++ == 0) );
                    if(status.contains("Out of stock")){
                        osFlag=1;

                        ResultSet set1 = ProductsDaoImpl.getProductName(orderItemsBean.getProduct_id());
                        if(set1.next()){
                            OutOfStock.append(set1.getString(1));
                        }
                    }
                    else{
                        CartDaoImpl.deleteFromCart(orderItemsBean.getProduct_id(),orderBean.getCustomer_id());
                    }
                }while (set.next());
                return osFlag==1?OutOfStock.toString()+"\nrest all the item's order are placed\n":"Order placed successfully"+"\n";
            }else {
                return "Your cart is empty, Please fill to checkout";
            }
        } catch (SQLException e) {
            //System.out.println("Something went wrong please try again later.");
            
        }
        return "Error: please try again later";
    }

    public static String RemoveFromCart(CustomerBean bean, int productId) {
        if(CartDaoImpl.isThereInCart(bean.getCustomerId(),productId)){
            return CartDaoImpl.deleteFromCart(productId,bean.getCustomerId())?"Removed successfully":"Something went wrong please try again later.";
        }else {
            return "Oops, No item found with the product id: "+productId+" please check and try again later";
        }

    }
}
