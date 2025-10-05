package com.techworld;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get parameters from form
        String firstName = request.getParameter("firstname");
        String lastName = request.getParameter("lastname");
          
           firstName=firstName.toUpperCase();
           lastName=lastName.toUpperCase();
        
        // Set response type
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        System.out.println(firstName);
        System.out.println(lastName);
        
        // Display result on browser
        out.println("<html><body>");
        out.println("<h2>Hello, " + firstName + " " + lastName + "!</h2>");
        out.println("</body></html>");
    }
}
