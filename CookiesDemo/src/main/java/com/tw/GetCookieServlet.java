package com.tw;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/getcookie")
public class GetCookieServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html"); // tell browser it's HTML
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Cookie Reader</title>");
        out.println("</head>");
        out.println("<body style='font-family:Arial; background:#f4f4f4;'>");

        out.println("<h2 style='color:blue;'>Reading Cookies:</h2>");
        
        Cookie[] cookies = request.getCookies();
        
        if (cookies != null) {
            for (    Cookie c : cookies) {
                out.println("<p><b>Cookie Name:</b> " + c.getName() + 
                            ", <b>Value:</b> " + c.getValue() + "</p>");
            }
        } else {
            out.println("<p>No cookies found!</p>");
        }
        
        out.println("<br><a href='index.html'>Back to Home</a>");
        out.println("</body>");
        out.println("</html>");
    }
}

