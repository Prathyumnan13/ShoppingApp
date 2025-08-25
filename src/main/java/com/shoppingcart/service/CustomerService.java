package com.shoppingcart.service;

import com.shoppingcart.dao1.CustomersDaoImpl;
import com.shoppingcart.model.CustomerBean;

import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import static com.shoppingcart.dao1.CustomersDaoImpl.*;

public class CustomerService {
    public static CustomerBean checkLogin(String mobileNumber, String password) {
        return CustomersDaoImpl.getCustomer(mobileNumber,password);
    }

    public static String getTotalSavings(CustomerBean bean) {
        return CustomersDaoImpl.getTotalSavings(bean.getMobileNumber());
    }

    public static String getUserDetails() {
        try {
            ResultSet set1 = getAllCustomers();
            int[] maxes = new int[10];

            int max = 10;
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
                return "No id found with given input!!";
            }

            String[] columns = {"Customer ID", "Customer Name", "Password", "Role", "Mobile Number", "Email", "Date Of Birth", "Address", "Pincode", "Savings"};


            for (int i = 0; i < max; i++) {
                if (maxes[i] < columns[i].length()) {
                    maxes[i] = columns[i].length();
                }
            }

            ResultSet resultSet = getAllCustomers();//getting result set again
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
                    String valuesFromResult = resultSet.getString(i);
                    stringBuilder.append(valuesFromResult);

                    //adding space to compensate the length of each column
                    for (int j = 0; j < maxes[i - 1] - valuesFromResult.length(); j++) {
                        stringBuilder.append(" ");
                    }
                    stringBuilder.append("  ");
                }

                //to get the next row in next line
                stringBuilder.append("\n");
            }

            return stringBuilder.toString();
        } catch (Exception e) {
            e.printStackTrace();
            //System.out.println("Something happened please try again later.");
            return "";
        }
    }

    public static String changeRole(CustomerBean bean, int id, int operation) {
        Map<Integer,String> operations = new HashMap<>();

        operations.put(1,"user");
        operations.put(2,"delivery");
        operations.put(3,"manager");
        operations.put(4,"admin");

        if (checkCustomerThere(id)){
            updateCustomer(id,operations.get(operation));
            return "Status updated successfully";

        }else {
            return "No Customer ID found";
        }
    }
    public static boolean CheckMnoDob(String mobileNumber, String dob) {
        return CustomersDaoImpl.checkMobilenumberAndDob(mobileNumber,dob);
    }

    public static String setPassword(String newPass, String mobileNumber, String dob) {
        return CustomersDaoImpl.setPassword(newPass, mobileNumber, dob) ? "Password changed successfully." : "Failed to change the password.";
    }
}
