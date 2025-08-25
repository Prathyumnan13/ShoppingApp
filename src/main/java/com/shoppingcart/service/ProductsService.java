package com.shoppingcart.service;

import com.shoppingcart.dao1.CustomersDaoImpl;
import com.shoppingcart.dao1.ProductsDaoImpl;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * This class is used as DAO to List products
 */

public class ProductsService {
    public static String getProducts(int id, int quantity, int searchBy, String name, String sortOrder) {
        return ProductsDaoImpl.getAllProducts(id,quantity,searchBy,name,sortOrder);
    }

    public static String getTopTen() {


        try {

            ResultSet set1 = CustomersDaoImpl.getTopTen();

            int[] maxes = new int[2];

            int max = 2;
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
                return "\nThere are not customers currently.\n";
            }

            String[] columns = {"Customer Username", "Savings"};


            for (int i = 0; i < max; i++) {
                if (maxes[i] < columns[i].length()) {
                    maxes[i] = columns[i].length();
                }
            }

            ResultSet resultSet = CustomersDaoImpl.getTopTen();//getting result set again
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

                    valuesFromResult = resultSet.getString(i);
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
        } catch (SQLException e) {
            return  "Something went wrong please try again later";
        }
    }
    
    public static String getTopTenweb() {


        try {

            ResultSet set1 = CustomersDaoImpl.getTopTen();

            int[] maxes = new int[2];

            int max = 2;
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
                return "<br>There are not customers currently.<br>";
            }

            String[] columns = {"Customer Username", "Savings"};


            for (int i = 0; i < max; i++) {
                if (maxes[i] < columns[i].length()) {
                    maxes[i] = columns[i].length();
                }
            }

            ResultSet resultSet = CustomersDaoImpl.getTopTen();//getting result set again
            StringBuilder stringBuilder = new StringBuilder("");
            stringBuilder.append("<pre>");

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

                    valuesFromResult = resultSet.getString(i);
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
            stringBuilder.append("</pre>");
            System.out.print(stringBuilder);
            return stringBuilder.toString();
        } catch (SQLException e) {
            return  "Something went wrong please try again later";
        }
    }

	public static String getCategories() {
		// TODO Auto-generated method stub
		return ProductsDaoImpl.getCategories();
	}
}
