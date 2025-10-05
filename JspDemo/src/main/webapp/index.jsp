<%@page import="java.util.Date"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%! String name="Ajay"; %>
<%! int a=0; %>

<%!
   int square(){
	
	return a*a;
}

%>

<%
 String fullName="Ajay Ingale";
  out.println(fullName);
  out.println(name);
  
  int b=10;
  
    if(b<10){
    	out.println("Value is less than 10");
    }
    
    else{
    	out.println("Value is greater than 10");
    }
    
 
   session.setAttribute("Name","Ajay");
  

%>

<%=fullName %>
<%=b*b %>




 
</body>
</html>