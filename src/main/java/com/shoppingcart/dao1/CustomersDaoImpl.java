package com.shoppingcart.dao1;

import com.shoppingcart.model.CustomerBean;

import java.sql.*;

import static com.shoppingcart.dao1.Connector.getConnection;

public class CustomersDaoImpl {

    public static ResultSet getAllCustomers() {
        Connection connection = getConnection(0);
        String query = "Select * from customers order by customer_id";

        try {
            PreparedStatement statement = connection.prepareStatement(query);

            ResultSet set1 = statement.executeQuery();

            return set1;
        } catch (SQLException e) {
            e.printStackTrace();
            //System.out.println("There was an error please try again later.");
            return null;
        }

    }

    public static boolean checkCustomerThere(int id){
        String query = "Select * from customers where customer_id = ?";


        try {
        	Connection connection = getConnection(0);
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1,id);
            boolean isPresent = statement.executeQuery().next();
            connection.close();
            return isPresent;
        } catch (SQLException e) {
            e.printStackTrace();
            //System.out.println("Something went wrong please try again later");
            return false;
        }

    }

    public static void updateCustomer(int id,String operation){
        String query = "update customers set roles = ? where customer_id = ?";

        try {
        	Connection connection = getConnection(0);
        PreparedStatement statement = connection.prepareStatement(query);


            statement.setString(1,operation);

        statement.setInt(2,id);

        statement.execute();
        statement.close();
        connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
            //System.out.println("Something happend please try again later.");
        }
    }

    public static boolean checkMobilenumberAndDob(String mobileNumber, String dob) {
        String query = "select * from customers where mobile_no = ?::Bigint and dob = ?";

        try {
        	Connection connection = getConnection(0);
            PreparedStatement statement = connection.prepareStatement(query);

            statement.setString(1,mobileNumber);
            statement.setDate(2, Date.valueOf(dob));

            ResultSet set = statement.executeQuery();

            connection.close();
            return set.next();
        } catch (SQLException e) {
            System.out.println("Something went wrong while fetching mobile number and dob.");

            return false;
        }
    }

    public static boolean setPassword(String newPass, String mobileNumber, String dob) {
        String query = "update customers set pass =? where mobile_no = ?::Bigint and dob = ?";

        try {
        	Connection connection = getConnection(0);
            PreparedStatement statement = connection.prepareStatement(query);

            statement.setString(1,newPass);
            statement.setString(2,mobileNumber);
            statement.setDate(3, Date.valueOf(dob));

            statement.execute();

            statement.close();
            connection.close();

            return true;
        } catch (SQLException e) {
            System.out.println("Something went wrong while fetching mobile number and dob.");

            return false;
        }
    }

    public static CustomerBean getCustomer(String mobileNumber, String password) {
        CustomerBean bean = null;
        String getPass="select * from customers where mobile_no = ?::BIGINT";
        PreparedStatement statement;
        try {
        	Connection connection = getConnection(0);
            statement = connection.prepareStatement(getPass);
            statement.setString(1,mobileNumber);
            ResultSet resultSet = statement.executeQuery();

            if( resultSet.next() ){
                if( resultSet.getString(3).equals( password ) ){
                    bean=new CustomerBean(resultSet.getInt(1),resultSet.getString(2),resultSet.getString(3),resultSet.getString(4),resultSet.getString(5),resultSet.getString(6),resultSet.getString(7),resultSet.getString(8),resultSet.getInt(9));
                    statement.close();
                    connection.close();
                    return bean;
                }
                else {
                    statement.close();
                    connection.close();
                    return new CustomerBean();
                }
            }
            else {
                statement.close();
                connection.close();
                return bean;
            }
        } catch (SQLException e) {
            System.out.println("There was an sql exception.");

        }
        return bean;
    }

    public static String getTotalSavings(String mobileNumber) {
        Connection connection = getConnection(0);

        String getPass="select savings from customers where mobile_no = ?::BIGINT";
        PreparedStatement statement ;
        try {
            statement = connection.prepareStatement(getPass);
            statement.setString(1, mobileNumber);
            ResultSet resultSet = statement.executeQuery();
            resultSet.next();

            String savings = resultSet.getString(1);

            statement.close();
            resultSet.close();
            connection.close();
            return savings;
        } catch (SQLException e) {
            System.out.println("There was an sql exception.");

            return "error";
        }
    }

    public static void updateSavings(int totalSavings, int customerId) {
        String query5 = "update customers set savings = savings + ? where customer_id = ? ";

        PreparedStatement statement3;
        try {
        	Connection connection = getConnection(0);
            statement3 = connection.prepareStatement(query5);
            statement3.setInt(1,totalSavings);
            statement3.setInt(2,customerId);

            statement3.execute();
            connection.close();
        } catch (SQLException e) {
            System.out.println("Something happend please try again later.");
            e.printStackTrace();
        }

    }

    public static ResultSet getAll(int anInt) {
        

        String query1 = "select * from customers where customer_id = ?";


        try {
        	Connection connection = getConnection(0);
            PreparedStatement statement1 = connection.prepareStatement(query1);
            statement1.setInt(1,anInt);
            ResultSet set =statement1.executeQuery();
            connection.close();
            return set;
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong, please try again later.");
            return null;
        }



    }

    public static String getUsername(int anInt) {
        ResultSet set = getAll(anInt);

        try {
            if(set.next()){
                return set.getString(2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
           System.out.println("some error occured, please try again later");
        }
        return "";
    }

    public static String getAddress(int anInt) {
        ResultSet set = getAll(anInt);

        try {
            if(set.next()){
                return set.getString(8);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("some error occured, please try again later");
        }
        return "";
    }

    public static String getMobileNumber(int anInt) {
        ResultSet set = getAll(anInt);

        try {
            if(set.next()){
                return set.getString(5);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("some error occured, please try again later");
        }
        return "";
    }

    public static boolean checkMobileNumber(String mobileNumber) {

        String get_details = "select * from customers where mobile_no = ?::BIGINT";

        try {
        	Connection connection = getConnection(0);
            PreparedStatement statement = connection.prepareStatement(get_details);
            statement.setString(1,mobileNumber);
            ResultSet resultSet = statement.executeQuery();

            if(resultSet.next()){
                statement.close();
                connection.close();
                return true;
            }
            else {
                statement.close();
                connection.close();
                return false;
            }
        } catch (SQLException e) {
            System.out.println("There was an error please try again later.");
            return false;
        }
    }

    public static boolean addCustomer(CustomerBean bean) {
        Connection connection= getConnection(0);


        String insertOperation = "insert into customers (" +
                "username," +
                "pass," +
                "mobile_no," +
                "email," +
                "dob,"+
                "address,"+
                "pincode"+
                ") values (" +
                "?,?,?::Bigint,?,?,?,?" +
                ")";


        try {
            ResultSet set = CustomersDaoImpl.getAllCustomers();

            boolean isFirst = !set.next();
            if(isFirst){
                insertOperation = "insert into customers (" +
                        "username," +
                        "pass," +
                        "mobile_no," +
                        "email," +
                        "dob,"+
                        "address,"+
                        "pincode,"+
                        "roles"+
                        ") values (" +
                        "?,?,?::Bigint,?,?,?,?,?" +
                        ")";
            }

            PreparedStatement statement = connection.prepareStatement(insertOperation);

            if(isFirst){
                statement.setString(8,"admin");
            }

            statement.setString(1,bean.getUserame());
            statement.setString(2,bean.getPassword());
            statement.setString(3,bean.getMobileNumber());
            statement.setString(4,bean.getEmail());
            statement.setDate(5, Date.valueOf(bean.getDob()));
            statement.setString(6,bean.getAddress());
            statement.setInt(7,bean.getPincode());
            statement.execute();

            statement.close();
            connection.close();
            return true;

        } catch (SQLException e) {
            System.out.println("There was an error please try again after some time.");

            return false;
        }
    }

    public static ResultSet getTopTen() {
        try {
            Connection connection = getConnection(0);

            String query = "select username,savings from customers order by savings desc limit 10";

            PreparedStatement statement = connection.prepareStatement(query);

            ResultSet set1 = statement.executeQuery();
            connection.close();
            return set1;
        }
        catch (SQLException e){
            e.printStackTrace();
            return null;
        }
    }
}
