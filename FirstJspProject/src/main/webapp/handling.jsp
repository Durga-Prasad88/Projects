<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%!int a=2; %>
<%if(100%a==0){
	%>
	<h1><%="it is even number" %></h1>
	
	<%} else{ %>
	
	<h1><%="this is not a even number" %></h1>
	<%} %>

</body>
</html>