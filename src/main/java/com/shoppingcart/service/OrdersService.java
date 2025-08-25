package com.shoppingcart.service;

import com.shoppingcart.dao1.Connector;
import com.shoppingcart.dao1.OrderItemsDaoImpl;
import com.shoppingcart.dao1.OrdersDaoImpl;
import com.shoppingcart.dao1.ProductsDaoImpl;
import com.shoppingcart.model.CustomerBean;

import java.sql.*;
import java.time.Duration;
import java.time.LocalDate;

/**
 * This class is used as DAO to Orders
 */

public class OrdersService {
    public static String getOrdersList(CustomerBean bean) {
        try {
            ResultSet orders = OrdersDaoImpl.getOrdersOnly(bean.getCustomerId());
            StringBuilder stringBuilder = new StringBuilder();
            if(orders.next()){
                do{
                    stringBuilder.append("Order ID: "+orders.getInt(1));
                    stringBuilder.append(" - Time of order: "+orders.getTime(3));
                    stringBuilder.append(" - Date: "+orders.getDate(4));
                    stringBuilder.append(" - Total Amount: "+orders.getInt(6));
                    stringBuilder.append(" - <a href = 'returnOrder?oid="+orders.getInt(1)+"'>Return</a>");
                    stringBuilder.append("\n");

                    ResultSet set = OrderItemsDaoImpl.getOrderItems(orders.getInt(1));
                    if(!set.next()){
                        return "Something happend, please try again later";
                    }

                    do{
                        ResultSet set1 =ProductsDaoImpl.getProductName(set.getInt(3));
                        set1.next();
                        
                        int totalAmount = ProductsDaoImpl.getTotalAmount(set.getInt(3), set.getInt(5));

                        stringBuilder.append("Order Item ID: "+set.getInt(1));
                        stringBuilder.append(" - Product ID: "+set.getInt(3));
                        stringBuilder.append(" - Product Name:"+set1.getString(1));
                        stringBuilder.append(" - Status: "+set.getString(4));
                        stringBuilder.append(" - Quantity: "+set.getInt(5));
                        stringBuilder.append(" - Amount: "+totalAmount);
                        stringBuilder.append(" - <a href = 'return?oid="+set.getInt(1)+"'>Return</a>");
                        stringBuilder.append("\n");
                    }while (set.next());

                    stringBuilder.append("\n");
                    } while (orders.next());
                return stringBuilder.toString();
            }
            else {
                return "No orders found, please order something!!";
            }
        } catch (SQLException e) {
            //System.out.println("Something went wrong please try again later.");
            
        }
        return "";
    }

    public static String ReturnOrder(CustomerBean bean, int order_id) {
        try {

                 ResultSet set1 = OrdersDaoImpl.getStatus1(order_id);

                 if(set1.next()){
                     if(set1.getString(1).equals("Returned")){
                         return "You have already returned this order!!";
                     }
                 }
                 else {
                	 return "No Order ID found!!";
                 }
                 
                 ResultSet set = OrderItemsDaoImpl.getDate(order_id);
                 set.next();
                 System.out.print(set1.getString(1));

                 if(Duration.between(set.getDate(1).toLocalDate().atStartOfDay(),LocalDate.now().atStartOfDay()).toDays()>7){
                     return "Return not possible, it has passed a week";
                 }

                OrderItemsDaoImpl.updateStatus("Returned",order_id);

                ResultSet set2 = OrderItemsDaoImpl.getOrderItems(order_id);


                while(set2.next()) {

                    ProductsDaoImpl.updateStock(set2.getInt(5),set2.getInt(3),"+");

                }
                return "Order returned successfully!! Thanks for shopping with us.";
            
        } catch (SQLException e) {
            
            return "Something happened, please try again later.";
        }


    }
    
    public static String ReturnOrder(CustomerBean bean, int order_id,int a) {

        String query = "select * from orders where order_id = ? and customer_id = ?";

        try {
            Connection connection = Connector.getConnection(0);
            PreparedStatement statement = connection.prepareStatement(query);

            statement.setInt(1,order_id);
            statement.setInt(2,bean.getCustomerId());

            ////System.out.println(statement);
            ResultSet set = statement.executeQuery();

             if(set.next()){
                 if(Duration.between(set.getDate(4).toLocalDate().atStartOfDay(),LocalDate.now().atStartOfDay()).toDays()>7){
                     return "Return not possible, it has passed a week";
                 }
                 query = "select status from order_items where order_id = ?";

                 statement = connection.prepareStatement(query);
                 statement.setInt(1,order_id);

                 ResultSet set1 = statement.executeQuery();

//                 if(set1.next()){
//                     if(set1.getString(1).equals("Returned")){
//                         return "You have already returned this order!!";
//                     }
//                 }

                query = "update order_items set status = ('Returned') where order_id = ?";

                statement = connection.prepareStatement(query);

                statement.setInt(1,order_id);
                statement.execute();

                query = "select quantity,product_id from order_items where order_id = ?";
                statement = connection.prepareStatement(query);

                statement.setInt(1,order_id);
                ResultSet set2 = statement.executeQuery();

                query = "update products set stock = stock + ? where product_id = ?";

                while(set2.next()) {

                    statement = connection.prepareStatement(query);

                    statement.setInt(1,set2.getInt(1));
                    statement.setInt(2,set2.getInt(2));

                    ////System.out.println(statement);

                    statement.execute();

                }
                 statement.close();
                 connection.close();
                return "Order returned successfully!! Thanks for shopping with us.";
             }else {
                 statement.close();
                 return "No Order ID found!!";
             }

        } catch (SQLException e) {
            
            return "Something happened, please try again later.";
        }


    }


}
