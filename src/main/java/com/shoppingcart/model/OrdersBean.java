package com.shoppingcart.model;

/**
 * This class is used as Bean to Orders
 */

public class OrdersBean  implements java.io.Serializable {
    private int order_id;
    private int customer_id;
    private String time;
    private String date;
    private int delivery_person_id;
    private int total_bill;

    public OrdersBean() {
        this.order_id = 0;
        this.customer_id = 0;
        this.time = "";
        this.date = "";
        this.delivery_person_id = 0;
        this.total_bill = 0;
    }

    public OrdersBean(int order_id, int customer_id, String time, String date, int delivery_person_id, int total_bill) {
        this.order_id = order_id;
        this.customer_id = customer_id;
        this.time = time;
        this.date = date;
        this.delivery_person_id = delivery_person_id;
        this.total_bill = total_bill;
    }

    public OrdersBean(int customer_id, int delivery_person_id, int total_bill) {
        this.customer_id = customer_id;
        this.delivery_person_id = delivery_person_id;
        this.total_bill = total_bill;
    }

    // Copy Constructor
    public OrdersBean(OrdersBean other) {
        this.order_id = other.order_id;
        this.customer_id = other.customer_id;
        this.time = other.time;
        this.date = other.date;
        this.delivery_person_id = other.delivery_person_id;
        this.total_bill = other.total_bill;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getDelivery_person_id() {
        return delivery_person_id;
    }

    public void setDelivery_person_id(int delivery_person_id) {
        this.delivery_person_id = delivery_person_id;
    }

    public int getTotal_bill() {
        return total_bill;
    }

    public void setTotal_bill(int total_bill) {
        this.total_bill = total_bill;
    }

    @Override
    public String toString() {
        return "OrdersBean{" +
                "order_id=" + order_id +
                ", customer_id=" + customer_id +
                ", time='" + time + '\'' +
                ", date='" + date + '\'' +
                ", delivery_person_id=" + delivery_person_id +
                ", total_bill=" + total_bill +
                '}';
    }
}
