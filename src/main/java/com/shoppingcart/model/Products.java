package com.shoppingcart.model;

/**
 * This class is used as Bean to Products
 */

public class Products  implements java.io.Serializable {
    private int product_id;
    private String product_name;
    private int stock;
    private int amount;
    private String units;
    private int discount;
    private boolean status;
    private String brand;
    private String category;
    private int buying_price;

    //No-arg Constructor
    public Products() {
        this.product_id = 0;
        this.product_name = "";
        this.stock = 0;
        this.amount = 0;
        this.units = "";
        this.discount = 0;
        this.status = false;
        this.brand = "";
        this.category = "";
        this.buying_price = 0;
    }


    public Products(String product_name, int stock, int amount, int discount, String brand, String category, int buying_price ,String units) {
        this.product_name = product_name;
        this.stock = stock;
        this.amount = amount;
        this.discount = discount;
        this.brand = brand;
        this.category = category;
        this.buying_price = buying_price;
        this.units = units;
    }

    // Copy Constructor
    public Products(Products other) {
        this.product_id = other.product_id;
        this.product_name = other.product_name;
        this.stock = other.stock;
        this.amount = other.amount;
        this.units = other.units;
        this.discount = other.discount;
        this.status = other.status;
        this.brand = other.brand;
        this.category = other.category;
        this.buying_price = other.buying_price;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getUnits() {
        return units;
    }

    public void setUnits(String units) {
        this.units = units;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getBuying_price() {
        return buying_price;
    }

    public void setBuying_price(int buying_price) {
        this.buying_price = buying_price;
    }

    @Override
    public String toString() {
        return "Products{" +
                "product_id=" + product_id +
                ", product_name='" + product_name + '\'' +
                ", stock=" + stock +
                ", amount=" + amount +
                ", units='" + units + '\'' +
                ", discount=" + discount +
                ", status=" + status +
                ", brand='" + brand + '\'' +
                ", category='" + category + '\'' +
                ", buying_price=" + buying_price +
                '}';
    }
}
