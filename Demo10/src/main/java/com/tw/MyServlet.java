package com.tw;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String myemail = req.getParameter("email1");
		String myPass = req.getParameter("password1");

		System.out.println(myemail);
		System.out.println(myPass);

		PrintWriter out=resp.getWriter();
        

		if (myemail.equals("ajay@gmail.com") && myPass.equals("123")) {
			
               // req.setAttribute("key_name", "Ajay");
			
			 HttpSession session=req.getSession();
			 session.setAttribute("key_name", "Ajay");
			 

			RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
		

			rd.forward(req, resp);

		}

		else {
  		     resp.setContentType("text/html");
			 out.print("<h3 style='color:red'> Username or password is Invalid</h3>");
			  RequestDispatcher rd=req.getRequestDispatcher("/index.html");
			  rd.include(req, resp);
			
		}

	

	}

}
