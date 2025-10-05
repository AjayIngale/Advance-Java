package com.tw;

import java.io.IOException;

import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet{
	 private String output = "";

	    @Override
	    public void init() throws ServletException {
	    	System.out.println("Hello Initiated");
	        output = "Hello AJay  ";
	    }

	    @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
	        throws ServletException, IOException {
	    	System.out.println("Service method called");
	        resp.setContentType("text/html");
	        try (PrintWriter out = resp.getWriter()) {
	            out.println(output); // Thread-safe
	        }
	    }

	    @Override
	    public void destroy() {
	        System.out.println("Servlet destroyed");
	    }}



