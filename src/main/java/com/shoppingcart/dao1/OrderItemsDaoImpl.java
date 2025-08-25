package com.shoppingcart.dao1;

import com.shoppingcart.model.OrderItemsBean;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderItemsDaoImpl {
    public static void addOrderItems(int orderId, OrderItemsBean bean) {
        

        String query1 = "insert into order_items(order_id ,product_id,quantity)values(?,?,?)";// to insert into order_items table

        PreparedStatement statement1 ;
        try {
        	Connection connection = Connector.getConnection(0);
            statement1 = connection.prepareStatement(query1);
            statement1.setInt(1,orderId);
            statement1.setInt(2,bean.getProduct_id());
            statement1.setInt(3,bean.getQuantity());

            statement1.execute();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
            //System.out.println("Something went wrong, please try again later.");
        }

    }

    public static boolean updateStatus(String operation, int orderItemID) {
        Connection connection = Connector.getConnection(0);
        String query = "update order_items set status = ? where order_item_id = ?";

        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(query);
            statement.setString(1,operation);
            statement.setInt(2,orderItemID);
            //System.out.println("Statement:"+statement);
            statement.execute();
            statement.close();
            connection.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    public static ResultSet getOrderItems(int orderID) {
        
        String query = "select * from order_items where order_id = ?"; // getting order items

        PreparedStatement statement = null;
        try {
        	Connection connection = Connector.getConnection(0);
            statement = connection.prepareStatement(query);
            statement.setInt(1,orderID);

            ResultSet set = statement.executeQuery();
            connection.close();
            return set;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

    }

	public static ResultSet getDate(int order_id) {
		String query = "select orders.date from orders inner join order_items on orders.order_id = order_items.order_id where order_item_id = ?"; // getting order items

        PreparedStatement statement = null;
        try {
        	Connection connection = Connector.getConnection(0);
            statement = connection.prepareStatement(query);
            statement.setInt(1,order_id);

            ResultSet set = statement.executeQuery();
            connection.close();
            return set;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
	}
}
