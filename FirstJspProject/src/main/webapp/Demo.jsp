<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor=skyblue>

<%! 
String name(int age){
    if(age>=18){
    	return "you are eligible for vote";
    }
    else{
    	
    	return "you are not eligible for vote";
    }
}
%>

<h1 style="font-size:20px;"><%= name(30) %></h1>


<%
for(int i=0;i<=5;i++){
	%>
	<p>number <%= i %></p>
    <% 
}
%>



<%! int count; %>

<h1>page refreshed <%= count++ %> number of times</h1>
<%! String name = "ajf lighnlivuhn"; %>
<h1><%= name %></h1> 

<%! Date d = new Date(); %>
<p style="width:300px;height:300px;font-size:50px;">
  <%=d.getDay() %> : <%= d.getHours() %> : <%= d.getMinutes() %> : <%= d.getSeconds() %>
</p>

</body>
</html>
