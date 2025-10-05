package com.tw.java;



import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class HelloServlet extends HttpServlet {
	 private String output = "";

	    @Override
	    public void init() throws ServletException {
	    	System.out.println("Hello Initiated");
	        output = "Advance Java Concepts";
	    }

	    @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
	        throws ServletException, IOException {
	        resp.setContentType("text/html");
	        try (PrintWriter out = resp.getWriter()) {
	            out.println(output); // Thread-safe
	        }
	    }

	    @Override
	    public void destroy() {
	        System.out.println("Servlet destroyed");
	    }}
