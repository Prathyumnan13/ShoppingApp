package com.shoppingcart.service;

import com.shoppingcart.dao1.CustomersDaoImpl;
import com.shoppingcart.model.CustomerBean;

/**
 * This class is used as DAO to Register
 */

public class RegisterService {
    public static boolean checkMobileNoExistDao(String mobileNumber) {
        return CustomersDaoImpl.checkMobileNumber(mobileNumber);
    }

    public static boolean appendDao(CustomerBean bean){
       return CustomersDaoImpl.addCustomer(bean);
    }
}
