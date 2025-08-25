package com.shoppingcart.dao1;

import com.shoppingcart.model.CustomerBean;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CartDaoImpl {
    public static boolean isThereInCart(int customerID, int productID) {

        String query1="Select * from carts where customer_id=? and product_id=?";

        try {
        	Connection connection = Connector.getConnection(0);
            PreparedStatement statement1=connection.prepareStatement(query1);
            statement1.setInt(1,customerID);
            statement1.setInt(2,productID);

            ResultSet set=statement1.executeQuery();
            boolean result = set.next();
            connection.close();
        return result;
        }
        catch (SQLException e) {
            return false;
        }
    }

    public static boolean UpdateCart(int quantity, int customerID, int productID) {
        

        try {
        	Connection connection = Connector.getConnection(0);
            String query1="update carts\n" +
                "set quantity=quantity+?\n" +
                "where customer_id = ? and product_id = ?;";
            PreparedStatement statement1= connection.prepareStatement(query1);
        //System.out.println(statement1);

        statement1.setInt(1,quantity);
        statement1.setInt(2,customerID);
        statement1.setInt(3,productID);
        statement1.execute();
        connection.close();
        return true;}
        catch (SQLException e) {
                return false;
            }
    }

    public static boolean insertIntoCart(int productID, int customerID, int quantity) {
        
        String query = "insert into carts(product_id,customer_id,quantity)values(?,?,?);";
        try {
        	Connection connection = Connector.getConnection(0);
            PreparedStatement statement = connection.prepareStatement(query);

            statement.setInt(1,productID);
            statement.setInt(2,customerID);
            statement.setInt(3,quantity);

            statement.execute();
            connection.close();
            return true;
        } catch (SQLException e) {
            //System.out.println("Error in entering into cart please try again later.");

            return false;
        }
    }

    public static ResultSet getCart(CustomerBean bean) {

        String get_details = "select products.product_id,products.product_name,products.amount,products.discount,products.amount-(products.discount*products.amount/100),Carts.quantity,(products.amount-(products.discount*products.amount/100))*Carts.quantity,products.units,(products.discount*products.amount*carts.quantity/100),products.stock >=carts.quantity from products inner join carts on carts.product_id=products.product_id where carts.customer_id= "+bean.getCustomerId();

        try {
            Connection connection = Connector.getConnection(0);

            PreparedStatement statement= connection.prepareStatement(get_details);
            ResultSet set1=statement.executeQuery();
            connection.close();
            return set1;
        }
        catch (SQLException e){
            return null;
        }
    }

    public static int getDeliveryId(CustomerBean bean) {
        String query = "select* from customers where pincode = ? and roles = 'delivery'";

        try {
        	Connection connection = Connector.getConnection(0);
            PreparedStatement statement= connection.prepareStatement(query);
            statement.setInt(1,bean.getPincode());

            ResultSet set=statement.executeQuery();
            connection.close();
            if(set.next()){
                return set.getInt(1);
            }
        } catch (SQLException e) {

            //System.out.println("Something happend please try again later.");
        }
        return -1;
    }

    public static boolean deleteFromCart(int productId, int customerId) {
       

        try {
        	 Connection connection = Connector.getConnection(0);
        String query = "delete from carts where product_id = ? and customer_id = ?";

        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1,productId);
        statement.setInt(2,customerId);

        statement.execute();
        connection.close();
        return true;
        } catch (SQLException e) {
            //System.out.println("Something went wrong please try again later.");
            return false;
        }
    }

    public static ResultSet getCartOnly(CustomerBean bean) {
        String query = "select * from carts where customer_id = ?";
        try {
        	Connection connection = Connector.getConnection(0);
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1,bean.getCustomerId());
            ResultSet set = statement.executeQuery();
            connection.close();
            return set;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }



    }
}
