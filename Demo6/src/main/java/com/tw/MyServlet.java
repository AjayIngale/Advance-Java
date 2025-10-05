 package com.tw;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/MyServlet")
public class MyServlet  extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		  
		
		String firstName= req.getParameter("firstname");
		String lastName=req.getParameter("lastname");
		
		System.out.println(firstName);
		System.out.println(lastName);
		
	     PrintWriter out= resp.getWriter();
	     resp.setContentType("text/html");
	     
	
	     
	     out.println("<h2>Hello, " + firstName +  "!</h2>");
	     out.println(lastName);
		
		
	}
	
	

}
