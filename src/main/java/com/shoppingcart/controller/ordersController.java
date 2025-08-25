package com.shoppingcart.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.shoppingcart.model.CartBean;
import com.shoppingcart.model.CustomerBean;
import com.shoppingcart.model.OrderItemsBean;
import com.shoppingcart.model.OrdersBean;


/**
 * Servlet implementation class ordersController
 */
@WebServlet("/order")
public class ordersController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//System.out.print("Controller");
		HttpSession session = request.getSession();
		CustomerBean bean = (CustomerBean) session.getAttribute("CustomerBean");
		//System.out.print(bean);
        int productID = Integer.valueOf((String) request.getSession().getAttribute("ProductID"));
        
        int quantity = 0;
        
        try {
        ////System.out.println("Enter the Quantity you want to buy:");
        ////System.out.println(request.getParameter("quantity"));
        quantity = Integer.valueOf(request.getParameter("quantity"));
        }
        catch(Exception e) {
        	session.setAttribute("Status", "Enter integer quantity only");
        	response.sendRedirect("buy?id="+productID);
        	return;
        }
        
        String result = Controller.getProducts(productID,quantity,0);
        session.setAttribute("Status", result);
        if((!result.equals("No id found with given input!!"))&&(!result.contains("Out Of Stock"))){
            String operation = request.getParameter("buy");

            if(operation.equalsIgnoreCase("buy")){
                int delivery_id=Controller.getDeliveryId(bean);
                if ( delivery_id == -1 ){
                	session.setAttribute("Status", "No delivery persons available at your area, sorry can't order.");
                	response.sendRedirect("home");
                    return;
                }

                OrdersBean orderBean =new OrdersBean( bean.getCustomerId(), delivery_id, Controller.getTotalAmount(productID,quantity));
                OrderItemsBean orderItemsBean =new OrderItemsBean(productID,quantity);

                String status = Controller.buy(orderItemsBean, orderBean,false);
                session.setAttribute("Status", status);
            	response.sendRedirect("home");
                return;

            }
            if(operation.equalsIgnoreCase("add to cart")){
                CartBean cartBean=new CartBean(productID, bean.getCustomerId(), quantity);
                String status =  Controller.addToCart(cartBean);
                 session.setAttribute("Status", status);
             	 response.sendRedirect("home");
                 return;
                 }
        }else {
        	response.sendRedirect("home");
            return;
        }
	}

}
