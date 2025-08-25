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
 * Servlet implementation class removecart
 */
@WebServlet("/removecart")
public class removecart extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		int product_id = 0;
		CustomerBean bean = (CustomerBean) session.getAttribute("CustomerBean");
		try {
        product_id = Integer.valueOf(request.getParameter("id"));
		}catch(Exception e) {
			session.setAttribute("Status","Enter integer status only:");
			response.sendRedirect("cart");
			return;
		}
        String Status = Controller.RemoveFromCart(bean,product_id);
        session.setAttribute("Status",Status);
        response.sendRedirect("cart");
		return;
	}

}
