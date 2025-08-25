package com.shoppingcart.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.shoppingcart.model.Products;

/**
 * Servlet implementation class processProduct
 */
@WebServlet("/processProduct")
public class processProduct extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        HttpSession session = request.getSession();        
        int stock = Integer.valueOf(request.getParameter("stock"));

        int amount = Integer.valueOf(request.getParameter("amount"));

        int percentage = Integer.valueOf(request.getParameter("percentage"));
        
        if(percentage > 100){
            session.setAttribute("Status","Please enter Profit in percentage");
            response.sendRedirect("addProducts");
            return;
        }
        int discount = Integer.valueOf(request.getParameter("discount"));

        if(discount > 100){
            session.setAttribute("Status","Please enter discount in percentage");
            response.sendRedirect("addProducts");
            return;
        }

        String units = request.getParameter("units");

        String category = request.getParameter("category");

        String brand = request.getParameter("brand");

        int discountedAmount = amount + (amount*percentage)/100;
        int amountToDisplay = (discountedAmount*100)/(100-discount);

        ////System.out.println("Buying amount: "+amount+" Actual selling amount: "+discountedAmount+" Actual displaying amount without discount: "+amountToDisplay);
        Products products = new Products(name,stock,amountToDisplay,discount,brand,category,amount,units);

        String Status = Controller.AddProduct(products);
        
        session.setAttribute("Status", Status);
        if(Status.contains("Product added successfully")){
            response.sendRedirect("home");
            return;
        }
        else{
        	response.sendRedirect("/addProducts");
        }
        
	}

}
