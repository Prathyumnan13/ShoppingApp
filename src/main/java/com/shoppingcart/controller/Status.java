package com.shoppingcart.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Servlet Filter implementation class Status
 */
@WebFilter("/Status")
public class Status extends HttpFilter implements Filter {
       
	private static final long serialVersionUID = 1L;

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpSession session = ((HttpServletRequest)request).getSession();
		
		////System.out.print(session.getAttribute("Status"));
		
		if(session.getAttribute("Status")!=null){
			PrintWriter out = response.getWriter();
			out .print(session.getAttribute("Status")+"<br>");
			session.removeAttribute("Status");
			}
		chain.doFilter(request, response);
	}

}
