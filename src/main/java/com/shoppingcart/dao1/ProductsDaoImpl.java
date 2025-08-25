package com.shoppingcart.dao1;

import com.shoppingcart.model.Products;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductsDaoImpl {
    public static boolean addProduct(Products products) {
        try {
            Connection connection = Connector.getConnection(0);

            String query = "INSERT INTO products (product_name, stock, amount, discount, units, brand, categories, buying_price)\n" +
                    "VALUES\n" +
                    "(?,?,?,?,?,?,?,?);";

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1,products.getProduct_name());
            statement.setInt(2,products.getStock());
            statement.setInt(3,products.getAmount());
            statement.setInt(4,products.getDiscount());
            statement.setString(5,products.getUnits());
            statement.setString(6,products.getBrand());
            statement.setString(7,products.getCategory());
            statement.setInt(8,products.getBuying_price());

            statement.execute();

            statement.close();
            connection.close();

            return true;

        } catch (SQLException e) {

            return false;

        }
    }

    public static ResultSet getProductName(int productId) {

        try {
            Connection connection = Connector.getConnection(0);
            String query = "select product_name from products where product_id = ?";

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1,productId);
            ResultSet set1 = statement.executeQuery();
            connection.close();
            return set1;
        } catch (SQLException e) {
            return null;
        }


    }

    public static void updateStock(int quantity, int productId,String plusMinus) {

        String query3 = "update products set stock = stock "+plusMinus+" ? where product_id = ?";// updating available stocks in products table
        try {
            Connection connection = Connector.getConnection(0);
            PreparedStatement statement3 = connection.prepareStatement(query3);
            statement3.setInt(1,quantity);
            statement3.setInt(2,productId);
            statement3.execute();
            connection.close();
        } catch (SQLException e) {
            //System.out.println("Something went wrong please try again later.");
            e.printStackTrace();
        }
    }

    public static ResultSet getStockDiscountAmount(int productId) {
        

        String query4 = "Select stock,discount,amount from products where product_id = ?";// getting stock of that object

        PreparedStatement statement5 ;
        try {
        	Connection connection = Connector.getConnection(0);
            statement5 = connection.prepareStatement(query4);
            statement5.setInt(1,productId);
            ResultSet set = statement5.executeQuery();
            connection.close();
            return set;
        } catch (SQLException e) {
            //System.out.println("Something went wrong please try again later.");
            e.printStackTrace();
            return null;
        }

    }

    public static int getTotalAmount(int productID, int quantity) {
        

        String query = "select (amount-(discount*amount/100))*"+quantity+" from products where product_id = ?";

        try {
        	Connection connection = Connector.getConnection(0);
            PreparedStatement statement= connection.prepareStatement(query);
            statement.setInt(1,productID);

            ResultSet set=statement.executeQuery();
            if(set.next()){
            	int result = set.getInt(1);
            	connection.close();
                return result;
            }
        } catch (SQLException e) {

            //System.out.println("Something happend please try again later.");
        }
        return -1;
    }

    public static String getAllProducts(int id, int quantity, int searchBy, String name, String sortOrder) {
        int max = 9;
        int savings = 0;
        try {
        	Connection connection = Connector.getConnection(0);
        	String get_details;
            PreparedStatement statement;
            if((id==0)) {
                get_details = "select product_id,product_name, stock, amount, units, discount, status, brand,amount-(discount*amount/100) as final_price from products";
                if ("asc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price ASC");
                } else if ("desc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price DESC");
                }
                statement= connection.prepareStatement(get_details);

            }else{
                get_details = "select product_id,product_name, stock, amount, units, discount, status, brand,amount-(discount*amount/100),"+quantity+",(amount-(discount*amount/100))*"+quantity+",(discount*amount/100)*"+quantity+" as final_price from products where product_id=?";
                if ("asc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price ASC");
                } else if ("desc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price DESC");
                }
                statement= connection.prepareStatement(get_details);
                statement.setInt(1,id);
                max=11;
            }

            if(searchBy == 2){
                get_details = "select product_id,product_name, stock, amount, units, discount, status, brand,amount-(discount*amount/100) as final_price from products where product_Id = ?";
                if ("asc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price ASC");
                } else if ("desc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price DESC");
                }
                statement= connection.prepareStatement(get_details);
                statement.setInt(1, Integer.parseInt(name));
                max = 9;
            }
            else if(searchBy == 3){
                get_details = "select product_id,product_name, stock, amount, units, discount, status, brand,amount-(discount*amount/100) as final_price from products where product_name Ilike ?";
                if ("asc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price ASC");
                } else if ("desc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price DESC");
                }
                statement= connection.prepareStatement(get_details);
                statement.setString(1,"%"+name+"%");
                max = 9;
            }
            else if(searchBy == 4){
                get_details = "select product_id,product_name, stock, amount, units, discount, status, brand,amount-(discount*amount/100) as final_price from products where Categories Ilike ?";
                if ("asc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price ASC");
                } else if ("desc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price DESC");
                }
                statement= connection.prepareStatement(get_details);
                statement.setString(1,"%"+name+"%");
                max = 9;
            }
            else if(searchBy == 5){
                get_details = "select product_id,product_name, stock, amount, units, discount, status, brand,amount-(discount*amount/100) as final_price from products where brand Ilike ?";
                if ("asc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price ASC");
                } else if ("desc".equalsIgnoreCase(sortOrder)) {
                	get_details+=(" ORDER BY final_price DESC");
                }
                statement= connection.prepareStatement(get_details);
                statement.setString(1,"%"+name+"%");
                max = 9;
            }
//            else if(searchBy == 6){
//                get_details = "select product_id,product_name, stock, amount, units, discount, status, brand,amount-(discount*amount/100) as final_price from products order by final_price";
//                statement= connection.prepareStatement(get_details);
//                max = 9;
//            }
//            else if(searchBy == 7){
//                get_details = "select product_id,product_name, stock, amount, units, discount, status, brand,amount-(discount*amount/100) as final_price from products order by final_price desc";
//                statement= connection.prepareStatement(get_details);
//                max = 9;
//            }

            ResultSet set1;

            set1=statement.executeQuery();


            int[] maxes = new int[11];

            //getting max length of value in each column of the table
            if(set1.next()){
                do{
                    for(int i=0;i<max;i++){
                        if(maxes[i]<set1.getString(i+1).length()){
                            maxes[i]=set1.getString(i+1).length();
                        }
                    }}while (set1.next());
            }
            else{
                return "No Item found with given input!!";
            }

            String[] columns = {"Product ID","Product Name","Stock Left","Amount","Units","Discount","Status","Brand","Discounted price per piece","Quantity","Final price"};


            for(int i=0;i<max;i++){
                if(maxes[i]<columns[i].length()){
                    maxes[i]=columns[i].length();
                }
            }

            ResultSet resultSet = statement.executeQuery();//getting result set again
            StringBuilder stringBuilder = new StringBuilder("<table>");
            stringBuilder.append("<thead>");
            stringBuilder.append("<tr>");
            //adding columns first:
            for(int i=1; i<max+1;i++){
            	stringBuilder.append("<th>");
                if(i!=7){
                	
                    String column = columns[i-1];
                    stringBuilder.append(column);

                    //adding space to compensate the length of each cloumn
                    for(int j = 0; j<maxes[i-1]- column.length(); j++){
                        stringBuilder.append(" ");
                    }
                    
                    stringBuilder.append("  ");
                    stringBuilder.append("</th>");
                }
            }
            
            //to get the next row in next line
            stringBuilder.append("</tr>");
            stringBuilder.append("</thead>");
            stringBuilder.append("<tbody>");
            
            //adding all rows of result set to string
            while (resultSet.next()) {
            	stringBuilder.append("<tr>");
                if (resultSet.getInt(3) < quantity) {
                    ////System.out.println(resultSet.getInt(3));
                    return "Out Of Stock, only "+resultSet.getInt(3)+" available, please try again later";
                }
                else{
                    if(resultSet.getBoolean(7)){
                    	
                        for (int i = 1; i < max+1; i++) {
                        	stringBuilder.append("<td>");
                        	if (i == 2) {
                        		String valuesFromResult = resultSet.getString(i);
                        		String value = "<a href='buy?id=" + resultSet.getInt(1) + "'>" + valuesFromResult + " </a>";
                        		stringBuilder.append(value);
                            }
                            if((i!=7) &&(i!=2)){
                                String valuesFromResult = resultSet.getString(i);
                                stringBuilder.append(valuesFromResult);
                                
                                //adding space to compensate the length of each column
                                for (int j = 0; j < maxes[i - 1] - valuesFromResult.length(); j++) {
                                    stringBuilder.append(" ");
                                }
                                stringBuilder.append("  ");
                                stringBuilder.append("</td>");
                            }
                        }

                        //to get the next row in next line
                    	stringBuilder.append("</tr>");
                    }
                }
               
                if(max==11){
                	savings = resultSet.getInt(12);
                }
                
            }
            stringBuilder.append("</tbody>");
            stringBuilder.append("</table><br>");
            if(savings != 0 ){
                stringBuilder.append("You save "+savings+" on this item, Happy shopping!!\n");
            }
            statement.close();
            connection.close();
            return stringBuilder.toString();

        } catch (SQLException e) {
            //System.out.println("There was an error please try again later.");

            return "";
        }
    }

	public static String getCategories() {
		try {
            Connection connection = Connector.getConnection(0);
            String query = "select distinct(categories) from products";

            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet set1 = statement.executeQuery();
            connection.close();
            StringBuilder stringbuilder = new StringBuilder();
            while(set1.next()) {
            	stringbuilder.append(set1.getString(1)+"\n");
            }
            return stringbuilder.toString();
        } catch (SQLException e) {
            return null;
        }

	}
}
