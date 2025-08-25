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
 * Servlet implementation class AdminEditStatus
 */
@WebServlet("/AdminEditStatus")
public class AdminEditStatus extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		CustomerBean cBean = (CustomerBean) session.getAttribute("CustomerBean");
		int id = 0;
		id = Integer.valueOf(request.getParameter("id"));
		if(id == cBean.getCustomerId()){
		    session.setAttribute("Status","You can't edit your own power.");
		    response.sendRedirect("editstatus");
		    return;
		}
		else if(request.getParameter("operation") != null){
		int operation =  Integer.valueOf(request.getParameter("operation"));
		session.setAttribute("Status",Controller.changeRole(cBean,id,operation));
		response.sendRedirect("editstatus");}
	}

}
