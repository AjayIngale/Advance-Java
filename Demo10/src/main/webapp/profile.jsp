<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <%String name=  (String)session.getAttribute("key_name"); %>
     <h1>Welcome  <%=name%></h1>
     <a href="home.jsp">home</a>
        <a href="AboutUs.jsp">About us</a>
            <a href="logout.jsp">logout</a>
</body>
</html>