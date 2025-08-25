package com.shoppingcart;

import com.shoppingcart.view.Home;
import java.sql.Date;
import java.util.Scanner;

public class ScannerInput {
    static Scanner scanner=new Scanner(System.in);

    public static int nextInt(){
        try{
        return Integer.parseInt(nextLine());}
        catch (Exception e){
            //System.out.println("Enter integers only:");
            return nextInt();
        }
    }
    
    public static boolean validatePincode(String a){
        try{
        Integer.parseInt(a);
        return true;}
        catch (Exception e){
            //System.out.println("Enter 6 integers only:");
            return false;
        }
    }

    public static String nextMno(){
        String s=nextLine();
        if(s.matches("\\d{10}")){
            return s;
        }
        else{
            //System.out.println("Enter 10 digit mobile number only:");
            return nextMno();
        }

    }
    
    
    public static boolean validateMno(String Mno){
        if(Mno.matches("\\d{10}")){
            return true;
        }
        else{
            return false;
        }

    }
    
    public static boolean nextMno(String mno){
        String s=mno;
        if(s.matches("\\d{10}")){
            return true;
        }
        else{
            return false;
        }

    }
    
    public static String nextEmail(){
        String s=nextLine();
        if(s.matches("^.+@.+[.](\\w)+$")){
            return s;
        }
        else{
            //System.out.println("Enter Your email in (a@b.c) format:");
            return nextEmail();
        }

    }
    
    public static boolean validateEmail(String email){
        String s=email;
        if(s.matches(".+@.+[.]+.+")){
            return true;
        }
        else{
            //System.out.println("Enter Your email in (a@b.c) format:");
            return false;
        }

    }

    public static String nextPassword(){
        String s=nextLine();
        if(s.matches("^(?=.*[A-Z])(?=.*[0-9])(?=.*[a-z]).{8,}$")){
            return s;
        }
        else {
            //System.out.println("Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
            return nextPassword();
        }
    }
    
    
    
    public static boolean validatePassword(String password){
        if(password.matches("^(?=.*[A-Z])(?=.*[0-9])(?=.*[a-z]).{8,}$")){
            return true;
        }
        else {
            //System.out.println("Password is not in given format: should contain capital,small and digit all atleast once\nand total length should be minimum 8.");
            return false;
        }
    }

    public static String nextLine(){
        String s = scanner.nextLine();

        if(s.equals("-100")){
            Home.display("Force exit");
        }
        else if(s.equals("-1000")){
            //System.out.println("Force Quit");
            System.exit(0);
        }
        return s;
    }

    public static String nextDate() {
        String a = nextLine();
        String[] date=a.split("-");

//        //System.out.println(Arrays.toString(date));
        if(date.length!=3){
            //System.out.println("Enter the date in only DD-MM-YYYY format:");
            return nextDate();
        }
        try {
            int yearInt=Integer.valueOf(date[0]);
            if(Integer.valueOf(date[1])==2){
                if((yearInt % 4 == 0) && (yearInt % 100 != 0))
                {
                    if(Integer.valueOf(date[2])>29){
                        //System.out.println("February has only 29 days as it is a leap year. Enter again:");
                        return nextDate();
                    }
                }

                //checking if given year is century year and a leap year
                else if((yearInt % 100 == 0) && (yearInt % 400 == 0))
                {
                    if(Integer.valueOf(date[2])>29){
                        //System.out.println("February has only 29 days as it is a leap year. Enter again:");
                        return nextDate();
                    }
                }
                else
                {
                    if(Integer.valueOf(date[2])>28){
                        //System.out.println("February has only 28 days as it is not a leap year. Enter again:");
                        return nextDate();
                    }
                }
            }
            if(Integer.valueOf(date[1])>12){
                //System.out.println("month is greater than 12, Enter the date in only YYYY-MM-DD format:");
                return nextDate();
            }
            if(Integer.valueOf(date[1])<=7){
                if(Integer.valueOf(date[1])%2==0){
                    if(Integer.valueOf(date[2])>30){
                        //System.out.println("date not correct only 30 days in this month, Enter the date in only YYYY-MM-DD format:");
                        return nextDate();
                    }
                }
                else{
                    if(Integer.valueOf(date[2])>31){
                        //System.out.println("date not correct only 31 days in this month, Enter the date in only YYYY-MM-DD format:");
                        return nextDate();
                    }
                }
            }else
            {
                if(Integer.valueOf(date[1])%2==0){
                    if(Integer.valueOf(date[2])>31){
                        //System.out.println("date not correct only 31 days in this month.");
                        return nextDate();
                    }
                }
                else{
                    if(Integer.valueOf(date[2])>30){
                        //System.out.println("date not correct only 30 days in this month.");
                        return nextDate();
                    }
                }
            }}
        catch (NumberFormatException nfe){
            //System.out.println("Enter in integer values only not in word format, as YYYY-MM-DD");
            return nextDate();
        }

        try {
            Date date1 = Date.valueOf(a);
        } catch (Exception e) {
            //System.out.println("invalid date please enter again");
            return nextDate();
        }

        return a;
    }
    
    public static boolean validateDate(String a) {
    	try {
            Date date1 = Date.valueOf(a);
            return true;
        } catch (Exception e) {
            //System.out.println("invalid date please enter again");
            return false;
        }
    }
}
