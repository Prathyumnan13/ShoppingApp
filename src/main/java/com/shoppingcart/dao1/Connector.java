package com.shoppingcart.dao1;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * This class is used to get connection object
 */

public class Connector {
    public static Connection getConnection(int times){
        //trying to reconnect.
        if(times==10){
            //System.out.println("There was a problem please try to reconnect later.");
            return null;
        }

        //getting connections
        Connection c = null;
            try {
            Class.forName("org.postgresql.Driver");
            c = DriverManager
                    .getConnection("jdbc:postgresql://localhost:5432/test",
                            "postgres", "root");
        } catch (Exception e) {
            System.err.println("Couldn't connect to db due to following reason:"+e.getClass().getName()+": "+e.getMessage());
            //System.out.println("Trying to re connect.");
            return getConnection(times+1);
        }
            return c;
        }

}
