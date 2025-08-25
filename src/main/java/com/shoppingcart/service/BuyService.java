package com.shoppingcart.service;


import com.shoppingcart.dao1.*;
import com.shoppingcart.model.*;


import java.sql.*;

/**
 * This class is used as DAO to buy
 */

public class BuyService {

    public static String buy(OrderItemsBean bean, OrdersBean ordersBean,boolean isFromCart) {

        int order_id = 1;
        int total_savings = 0;

        try {
            ResultSet set = ProductsDaoImpl.getStockDiscountAmount(bean.getProduct_id());

            if(set.next()){
                total_savings = set.getInt(2)*set.getInt(3)* bean.getQuantity()/100;
                //System.out.println(set.getInt(1)+" "+bean.getQuantity());
                if(set.getInt(1)<bean.getQuantity()){
                	//System.out.println("Out of stock, only "+ set.getInt(1)+" available, please try again later");
                    return "Out of stock, only "+ set.getInt(1)+" available, please try again later";
                }
            }

            //if it is not from cart adding into orders table, because if it is from cart it is a group order
            if (!isFromCart){
            OrdersDaoImpl.addToOrders(ordersBean);
            }

            //getting the last order_id
            ResultSet set1 = OrdersDaoImpl.getOrderid();
            if(set1.next()){
                if(set1.getInt(1)>0){
                order_id = set1.getInt(1);}
            }

            //adding order items
            OrderItemsDaoImpl.addOrderItems(order_id,bean);

            //updating stock
            ProductsDaoImpl.updateStock(bean.getQuantity(),bean.getProduct_id(),"-");

            //updating savings of customer
            CustomersDaoImpl.updateSavings(total_savings,ordersBean.getCustomer_id());

            return "Order Placed successfully!!!";
        } catch (SQLException e) {
            //System.out.println("Error please try again after sometime.");
            
        }

        return "";
    }

    public static int getDeliveryId(CustomerBean bean) {
        return CartDaoImpl.getDeliveryId(bean);
    }

    public static int getTotalAmount(int productID, int quantity) {
        return ProductsDaoImpl.getTotalAmount(productID,quantity);
    }
}
