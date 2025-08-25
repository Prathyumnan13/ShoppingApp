package com.shoppingcart.controller;

import com.shoppingcart.service.*;
import com.shoppingcart.model.*;
import static com.shoppingcart.service.RegisterService.*;

/**
 * This class is used as DAO to Controller in MVC
 */

public class Controller {
    public static boolean checkPassEqual(String password, String rePassword) {
        return password.equals(rePassword);
    }
    
    public static boolean checkMobileNoExist(String mobileNumber) {
        return checkMobileNoExistDao(mobileNumber);
    }

    public static boolean append(CustomerBean bean){
       return appendDao(bean);
    }



    public static String getProducts(int ID, int quantity, int searchBy, String name, String sortOrder) {
            return ProductsService.getProducts(ID,quantity,searchBy,name,sortOrder);
    }

    public static String addToCart(CartBean cartBean) {
       return CartService.addToCart(cartBean);
    }


    public static String getCart(CustomerBean bean) {
        return CartService.getCart(bean);
    }

    public static String buy(OrderItemsBean bean, OrdersBean cartBean,boolean isFromCart) {
        return BuyService.buy(bean,cartBean,isFromCart);
    }

    public static int getDeliveryId(CustomerBean bean) {
        return BuyService.getDeliveryId(bean);
    }

    public static int getTotalAmount(int productID, int quantity) {
        return BuyService.getTotalAmount(productID,quantity);
    }

    public static String Checkout(CustomerBean bean) {
        return CartService.Checkout(bean);
    }

    public static String RemoveFromCart(CustomerBean bean, int productId) {
        return CartService.RemoveFromCart(bean,productId);
    }

    public static String getOrdersList(CustomerBean bean) {
        return OrdersService.getOrdersList(bean);
    }

    public static boolean CheckMnoDob(String mobileNumber, String dob) {
        return CustomerService.CheckMnoDob(mobileNumber,dob);
    }

    public static String setPassword(String newPass, String mobileNumber, String dob) {
        return CustomerService.setPassword(newPass,mobileNumber,dob);
    }

    public static String ReturnOrder(CustomerBean bean, int order_id) {
        return OrdersService.ReturnOrder(bean,order_id);
    }
    public static String ReturnOrder(CustomerBean bean, int order_id,int a) {
        return OrdersService.ReturnOrder(bean,order_id,a);
    }

    public static String getDeliveryOrders(CustomerBean bean) {
        return DeliveryPersonService.getDeliveryOrders(bean);
    }

    public static String changeStatus(CustomerBean bean,int id, int operation) {
        return DeliveryPersonService.changeStatus(bean,id,operation);
    }

    public static String AddProduct(Products products) {
        return ManagerService.AddProduct(products);
    }

    public static String getUserDetails() {
        return CustomerService.getUserDetails();
    }

    public static String changeRole(CustomerBean bean, int id, int operation) {
        return CustomerService.changeRole(bean,id,operation);
    }

    public static String getTopTen() {
        return  ProductsService.getTopTen();
    }
    
    public static String getTopTenweb() {
        return  ProductsService.getTopTenweb();
    }

    public static CustomerBean checkLogin(String mobileNumber, String password) {
        return CustomerService.checkLogin(mobileNumber,password);
    }

    public static String getProducts(int productID, int quantity, int i) {
        return ProductsService.getProducts(productID, quantity,i,"","");
    }
    
    public static String getCategories() {
        return ProductsService.getCategories();
    }
}
