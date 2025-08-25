package com.shoppingcart.model;

/**
 * This class is used as Bean to OrderItems
 */

public class OrderItemsBean  implements java.io.Serializable {
    private int orderItemsID;
    private int order_id;
    private int product_id;
    private String status;
    private int quantity;
    private int amount;

    //No-arg constructor
    public OrderItemsBean() {
        this.orderItemsID = 0;
        this.order_id = 0;
        this.product_id = 0;
        this.status = "";
        this.quantity = 0;
        this.amount = 0;
    }

    // Copy Constructor
    public OrderItemsBean(OrderItemsBean other) {
        this.orderItemsID = other.orderItemsID;
        this.order_id = other.order_id;
        this.product_id = other.product_id;
        this.status = other.status;
        this.quantity = other.quantity;
        this.amount = other.amount;
    }

    public OrderItemsBean(int orderItemsID, int order_id, int product_id, String status, int quantity, int amount) {
        this.orderItemsID = orderItemsID;
        this.order_id = order_id;
        this.product_id = product_id;
        this.status = status;
        this.quantity = quantity;
        this.amount = amount;
    }

    public OrderItemsBean(int product_id,int quantity) {
        this.product_id = product_id;
        this.quantity = quantity;
    }

    public int getOrderItemsID() {
        return orderItemsID;
    }

    public void setOrderItemsID(int orderItemsID) {
        this.orderItemsID = orderItemsID;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "OrderItemsBean{" +
                "orderItemsID=" + orderItemsID +
                ", order_id=" + order_id +
                ", product_id=" + product_id +
                ", status='" + status + '\'' +
                ", quantity=" + quantity +
                ", amount=" + amount +
                '}';
    }
}
