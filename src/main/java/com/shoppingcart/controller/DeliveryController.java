package com.shoppingcart.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.shoppingcart.model.CustomerBean;
import com.shoppingcart.service.DeliveryPersonService;

/**
 * Servlet implementation class DeliveryController
 */
@WebServlet("/statuschange")
public class DeliveryController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		CustomerBean bean = (CustomerBean) session.getAttribute("CustomerBean");
		//System.out.print(bean);
        int id = Integer.valueOf(request.getParameter("id"));
        String operation = request.getParameter("status");
        
        session.setAttribute("Status", DeliveryPersonService.changeStatus(bean,id,operation));
        response.sendRedirect("delivery");
	}
}
