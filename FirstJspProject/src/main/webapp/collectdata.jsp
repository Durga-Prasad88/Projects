<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
  <%
     out.println("This is collected data page");
     out.println("<br/>Data collected and displaying:<br/>");
  %>
  
  Username: ${cookie.un.value}<br/>
  Password: ${cookie.pwd.value}<br/>
  
</body>
</html>
