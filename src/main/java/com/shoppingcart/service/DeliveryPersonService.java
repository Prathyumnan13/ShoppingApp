package com.shoppingcart.service;

import com.shoppingcart.dao1.CustomersDaoImpl;
import com.shoppingcart.dao1.OrderItemsDaoImpl;
import com.shoppingcart.dao1.OrdersDaoImpl;
import com.shoppingcart.model.CustomerBean;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * This class is used as DAO to Delivery
 */

public class DeliveryPersonService {
    public static String getDeliveryOrders(CustomerBean bean) {
        try {
        	Map<Integer,String> operations = new HashMap<>();
        	
        	operations.put(0,"placed");
            operations.put(1,"package received");
            operations.put(2,"out for delivery");
            operations.put(3,"delivered");
            
            

            ResultSet set1 = OrdersDaoImpl.getOrders(bean.getCustomerId());
            int[] maxes = new int[8];

            int max = 8;
            //getting max length of value in each column of the table
            if (set1.next()) {
                do {
                    for (int i = 0; i < max; i++) {
                        if (maxes[i] < set1.getString(i + 1).length()) {
                            maxes[i] = set1.getString(i + 1).length();
                        }
                    }
                } while (set1.next());
            } else {
                return "\nNo orders assigned to you currently, please check after some time!!\n";
            }

            String[] columns = {"Order ID", "Order Item ID", "Status", "Product Name", "Quantity","Customer Name","Contact number","Address"};


            for (int i = 0; i < max; i++) {
                if (maxes[i] < columns[i].length()) {
                    maxes[i] = columns[i].length();
                }
            }

            ResultSet resultSet = OrdersDaoImpl.getOrders(bean.getCustomerId());//getting result set again
            StringBuilder stringBuilder = new StringBuilder("");

            //adding columns first:
            for (int i = 1; i < max + 1; i++) {
                    String column = columns[i - 1];
                    stringBuilder.append(column);

                    //adding space to compensate the length of each cloumn
                    for (int j = 0; j < maxes[i - 1] - column.length(); j++) {
                        stringBuilder.append(" ");
                    }
                    stringBuilder.append("  ");
            }
            

            //to get the next row in next line
            stringBuilder.append("\n");

            //adding all rows of result set to string
            while (resultSet.next()) {
                    for (int i = 1; i < max + 1; i++) {
                        String valuesFromResult ;
                        if (i == max-2) {


                            valuesFromResult = CustomersDaoImpl.getUsername(resultSet.getInt(max-2));

                            stringBuilder.append(valuesFromResult);
                        }
                        else if (i == max) {
                            valuesFromResult = CustomersDaoImpl.getAddress(resultSet.getInt(max-2));

                            stringBuilder.append(valuesFromResult);
                        }
                        else if (i == max-1) {

                            valuesFromResult = CustomersDaoImpl.getMobileNumber(resultSet.getInt(max-2));

                            stringBuilder.append(valuesFromResult);
                        }
                        else
                        {
                            valuesFromResult = resultSet.getString(i);
                            stringBuilder.append(valuesFromResult);

                        }
                        //adding space to compensate the length of each column
                        for (int j = 0; j < maxes[i - 1] - valuesFromResult.length(); j++) {
                            stringBuilder.append(" ");
                        }
                        stringBuilder.append("  ");
                    }
                    if(!resultSet.getString(3).equals("delivered")| resultSet.getString(3).equals("Returned")) {
                    int status = getUsingValue(operations,resultSet.getString(3));
                    stringBuilder.append("<a href = 'statuschange?id="+resultSet.getInt(2)+"&status="+operations.get(status+1)+"'>update status to:"+operations.get(status+1)+"</a>");
                    }
                    //to get the next row in next line
                    stringBuilder.append("\n");
            }
            return stringBuilder.toString();

        } catch (SQLException e) {
            //System.out.println("There was an error please try again later.");
            
            return "";
        }
    }
    
    static int getUsingValue(Map treeMap,String value){
        if(!treeMap.containsValue(value)){
            return -1;
        }
        for(Object s:treeMap.keySet()){
            if(value.equals(treeMap.get(s))){
                return (int)s;
            }
        }
        return -1;
    }
    
    public static String changeStatus(CustomerBean bean,int id, int operation) {
        Map<Integer,String> operations = new HashMap<>();

        operations.put(1,"delivered");
        operations.put(2,"package received");
        operations.put(3,"out for delivery");

        if (OrdersDaoImpl.checkIfOrderExistForDP(id,bean.getCustomerId())){

            if(OrderItemsDaoImpl.updateStatus(operations.get(operation),id))
                return "Status updated successfully";
            else return "Something went wrong please, try again later";

        }else {
            return "No order_id found";
        }
    }
    
    public static String changeStatus(CustomerBean bean,int id, String operation) {

        if (OrdersDaoImpl.checkIfOrderExistForDP(id,bean.getCustomerId())){

            if(OrderItemsDaoImpl.updateStatus(operation,id))
                return "Status updated successfully";
            else return "Something went wrong please, try again later";

        }else {
            return "No order_id found";
        }
    }
}
