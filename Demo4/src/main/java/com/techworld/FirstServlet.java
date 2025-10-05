package com.techworld;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class FirstServlet  implements Servlet{

	 ServletConfig config = null;

	    // 1. Called once when servlet is initialized
	    @Override
	    public void init(ServletConfig config) throws ServletException {
	        this.config = config;
	        System.out.println("Servlet initialized");
	    }

	    // 2. Service method handles request
	    @Override
	    public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();
	        out.print("<h2>Hello from Servlet Interface Implementation!</h2>");
	    }

	    // 3. Called when servlet is being destroyed
	    @Override
	    public void destroy() {
	        System.out.println("Servlet destroyed");
	    }

	    // Extra methods of Servlet interface
	    @Override
	    public ServletConfig getServletConfig() {
	        return config;
	    }

		@Override
		public String getServletInfo() {
			// TODO Auto-generated method stub
			return null;
		}


}
