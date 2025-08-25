package com.shoppingcart.model;

/**
 * This class is used as Bean to Customers
 */

public class CustomerBean  implements java.io.Serializable {
    private int customerId;
    private String userame;
    private String password;
    private String role;
    private String mobileNumber;
    private String Email;
    private String dob;
    private String address;
    private int pincode;
    private int total_Savings;

    //No arg constructor
    public CustomerBean() {
        this.customerId = -1;
        this.userame = null;
        this.password = null;
        this.role = null;
        this.mobileNumber = null;
        Email = null;
        dob = "";
        address = "";
        pincode = 0;
        total_Savings = 0;
    }

    public CustomerBean(String userame, String password, String mobileNumber, String email) {
        this.userame = userame;
        this.password = password;
        this.mobileNumber = mobileNumber;
        Email = email;
    }

    // Copy Constructor
    public CustomerBean(CustomerBean other) {
        this.customerId = other.customerId;
        this.userame = other.userame;
        this.password = other.password;
        this.role = other.role;
        this.mobileNumber = other.mobileNumber;
        this.Email = other.Email;
        this.dob = other.dob;
        this.address = other.address;
        this.pincode = other.pincode;
        this.total_Savings = other.total_Savings;
    }

    public CustomerBean(int customerId, String userame, String password, String role, String mobileNumber, String email) {
        this.customerId = customerId;
        this.userame = userame;
        this.password = password;
        this.role = role;
        this.mobileNumber = mobileNumber;
        Email = email;
    }

    public CustomerBean( String userame, String password,  String mobileNumber, String email, String dob, String address, int pincode) {
        this.userame = userame;
        this.password = password;
        this.mobileNumber = mobileNumber;
        Email = email;
        this.dob = dob;
        this.address = address;
        this.pincode = pincode;
    }

    public CustomerBean(int customerId, String userame, String password, String role, String mobileNumber, String email, String dob, String address, int pincode) {
        this.customerId = customerId;
        this.userame = userame;
        this.password = password;
        this.role = role;
        this.mobileNumber = mobileNumber;
        Email = email;
        this.dob = dob;
        this.address = address;
        this.pincode = pincode;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getUserame() {
        return userame;
    }

    public void setUserame(String userame) {
        this.userame = userame;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return  "Your Customer ID = " + customerId +
                "\nYour Username = " + userame +
                "\nYour Mobile Number = " + mobileNumber +
                "\nYour Email = " + Email +
                "\nYour Date of Birth = " + dob +
                ",\nYour Address = " + address + " - "+ pincode ;
    }
}
