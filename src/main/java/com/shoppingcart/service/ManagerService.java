package com.shoppingcart.service;

import com.shoppingcart.dao1.ProductsDaoImpl;
import com.shoppingcart.model.Products;

/**
 * This class is used as DAO to Manager
 */

public class ManagerService {
    public static String AddProduct(Products products) {
        return ProductsDaoImpl.addProduct(products)?"Product added successfully":"There was a problem please try again later";
    }
}
