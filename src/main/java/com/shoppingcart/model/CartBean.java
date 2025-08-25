package com.shoppingcart.model;

/**
 * This class is used as Bean to Cart
 */

public class CartBean implements java.io.Serializable  {
    private int productID;
    private int customerID;
    private int quantity;

    //No-arg Constructor
    public CartBean() {
        this.productID = 0;
        this.customerID = 0;
        this.quantity = 0;
    }

    public CartBean(int productID, int customerID, int quantity) {
        this.productID = productID;
        this.customerID = customerID;
        this.quantity = quantity;
    }

    // Copy Constructor
    public CartBean(CartBean other) {
        this.productID = other.productID;
        this.customerID = other.customerID;
        this.quantity = other.quantity;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String toString() {
        return "CartBean{" +
                "productID=" + productID +
                ", customerID=" + customerID +
                ", quantity=" + quantity +
                '}';
    }
}
