package com.shoppingcart.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.shoppingcart.model.CustomerBean;

/**
 * Servlet implementation class Return
 */
@WebServlet("/returnOrder")
public class ReturnOrder extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		int orderID = 0;
		
		////System.out.println("\n\n"+request.getRequestURL()+"\n\n");
		CustomerBean bean = (CustomerBean) session.getAttribute("CustomerBean");
		try {
        orderID = Integer.valueOf(request.getParameter("oid"));
		}catch(Exception e) {
			session.setAttribute("Status","Enter integer status only:");
			response.sendRedirect("cart");
			return;
		}
        String Status = Controller.ReturnOrder(bean,orderID,0);
        session.setAttribute("Status",Status);
        response.sendRedirect("orders");
		return;
	}

}
