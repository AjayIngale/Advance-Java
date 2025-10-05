 package com.tw;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class Login extends HttpServlet {
	 @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        String email = req.getParameter("email1");
	        String password = req.getParameter("password1");

	        System.out.println(email);
	        System.out.println(password);

	        if ("ajay@gmail.com".equals(email) && "123".equals(password)) {
	            RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
	            rd.forward(req, resp);
	        } else {
	            RequestDispatcher rd = req.getRequestDispatcher("/index.html");
	            rd.forward(req, resp);
	        }
	    }

}
