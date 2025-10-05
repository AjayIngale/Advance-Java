package com.tw;

import java.io.IOException;

import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/setcookie")
public class SetCookieServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
     
        response.setContentType("text/html");

        // Create cookie
        Cookie userCookie = new Cookie("username", username);  
            userCookie.setValue(username.toUpperCase());
        Cookie cook=new Cookie("Age", "21");
      

        // Add cookie to response
        response.addCookie(userCookie);
        response.addCookie(cook);
        
        PrintWriter out = response.getWriter();
      
        out.println("<h2>Cookie has been set with username = " + username + "</h2>");
        out.println("<a href='index.html'>Back to Home</a>");
    }
    
   
}