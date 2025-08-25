	package com.shoppingcart.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.shoppingcart.model.CustomerBean;


public class LoginCheckFilter implements Filter {
	public void doFilter(ServletRequest req, ServletResponse resp,
			FilterChain chain) throws IOException, ServletException {
		HttpSession session = ((HttpServletRequest)req).getSession();
		CustomerBean bean = (CustomerBean) session.getAttribute("CustomerBean");
		String path = ((HttpServletRequest)req).getRequestURI();
        
		//System.out.print("logincheck1");
		////System.out.println(bean);
        if (	path.endsWith("/login") || 
        		path.endsWith("/register") || 
        		path.endsWith("/forgotpassword") || 
        		path.endsWith("/logincheck") || 
        		path.endsWith("/forgotpasswordcheck") || 
        		path.endsWith("/logout")||
        		path.endsWith("/home")||
        		path.endsWith("/")||
        		path.endsWith("/top10customers.jsp")||
        		path.endsWith("/registercheck")) {
            chain.doFilter(req, resp); 
            return;
        }

		if(bean == null){
			session.setAttribute("Status","Please login first.");
			((HttpServletResponse)resp).sendRedirect("login");
		}else {
			chain.doFilter(req,resp);
		}
		
		
	}
}
