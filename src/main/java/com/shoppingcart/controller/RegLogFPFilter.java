package com.shoppingcart.controller;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.shoppingcart.model.CustomerBean;

/**
 * Servlet Filter implementation class RegLogFPFilter
 */

public class RegLogFPFilter extends HttpFilter implements Filter {
    
	private static final long serialVersionUID = 1L;

	public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
		// TODO Auto-generated method stub
		// place your code here
		HttpSession session = ((HttpServletRequest)req).getSession();
		CustomerBean bean = (CustomerBean) session.getAttribute("CustomerBean");
		//System.out.print("RegLogFPFilter1");
		////System.out.println(bean);
		if(bean != null){
			session.setAttribute("Status","You are already loggd in please logout first.");
			((HttpServletResponse)resp).sendRedirect("home");
			}
		else {
			chain.doFilter(req,resp);
		}
	
	}
}
