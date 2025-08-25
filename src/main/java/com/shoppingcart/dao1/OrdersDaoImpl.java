package com.shoppingcart.dao1;

import com.shoppingcart.model.OrdersBean;

import java.sql.*;

public class OrdersDaoImpl {
    public static ResultSet getOrderid() {

        String query2 = "select max(order_id) from orders";// getting order_id
        Statement statement2 = null;
        try {
            Connection connection = Connector.getConnection(0);
            statement2 = connection.createStatement();
            ResultSet set1 = statement2.executeQuery(query2);
            connection.close();
            return set1;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void addToOrders(OrdersBean ordersBean) {
        String query = "insert into orders(customer_id ,delivery_person_id,total_amount)values(?,?,?)";//to insert into orders table

        PreparedStatement statement;
        try {
            Connection connection = Connector.getConnection(0);

            statement = connection.prepareStatement(query);
            statement.setInt(1,ordersBean.getCustomer_id());
            statement.setInt(2,ordersBean.getDelivery_person_id());
            statement.setInt(3,ordersBean.getTotal_bill());

            statement.execute();
            connection.close();
        } catch (SQLException e) {
            //System.out.println("Something went wrong please try again later.");
            e.printStackTrace();
        }
    }

    public static ResultSet getOrders(int customerId) {
        String query = "select order_items.order_id, order_items.order_item_id, order_items.status, products.product_name, order_items.quantity, orders.customer_id,orders.customer_id,orders.customer_id from orders inner join order_items on orders.order_id = order_items.order_id inner join products on products.product_id = order_items.product_id where delivery_person_id = ? and order_items.status != 'Returned'";

        PreparedStatement statement ;

        try {
            Connection connection = Connector.getConnection(0);

            statement = connection.prepareStatement(query);
            statement.setInt(1,customerId);

            ResultSet set1 = statement.executeQuery();
            connection.close();
            return set1;
        } catch (SQLException e) {
            e.printStackTrace();
            //System.out.println("Something went wrong, Please try again later.");
            return  null;
        }
    }

    public static boolean checkIfOrderExistForDP(int orderItemID, int deliveryPersonId) {

        String query = "Select * from orders as o inner join order_items as o1 on o.order_id = o1.order_id where order_item_id = ? and delivery_person_id = ?";
        PreparedStatement statement = null;
        try {
        	Connection connection = Connector.getConnection(0);
            statement = connection.prepareStatement(query);
            statement.setInt(1,orderItemID);
            statement.setInt(2, deliveryPersonId);
            ResultSet set = statement.executeQuery();
            
            connection.close();
            return set.next();
        } catch (SQLException e) {
            e.printStackTrace();
            //System.out.println("Some error occurred,please try again later.");
            return false;
        }

    }

    public static ResultSet getOrdersOnly(int customerId) {
        Connection connection= Connector.getConnection(0);

        String query = "select * from orders where customer_id = ?"; // getting orders

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, customerId);
            return statement.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ResultSet getSepcificOrder(int orderId, int customerId) {

        String query = "select * from orders where order_id = ? and customer_id = ?";

        try {
        	Connection connection = Connector.getConnection(0);
            PreparedStatement statement = connection.prepareStatement(query);

            statement.setInt(1,orderId);
            statement.setInt(2,customerId);


            ////System.out.println(statement);
            ResultSet set = statement.executeQuery();
            connection.close();
            return set;
        }catch (SQLException e){
            e.printStackTrace();
            return null;
        }
    }

    public static ResultSet getStatus(int orderId) {
        
        String query = "select status from order_items where order_id = ?";


        PreparedStatement statement = null;
        try {
        	Connection connection = Connector.getConnection(0);
            statement = connection.prepareStatement(query);
            statement.setInt(1,orderId);

            ResultSet set1 = statement.executeQuery();
            connection.close();
            return set1;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
public static ResultSet getStatus1(int orderId) {
        
        String query = "select status from order_items where order_item_id = ?";


        PreparedStatement statement = null;
        try {
        	Connection connection = Connector.getConnection(0);
            statement = connection.prepareStatement(query);
            statement.setInt(1,orderId);

            ResultSet set1 = statement.executeQuery();
            connection.close();
            return set1;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
