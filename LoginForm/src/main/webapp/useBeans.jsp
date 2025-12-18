

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.giet.Student" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        
        
        <%
   String uname = "Auncle";
   int uage = 22;
   request.setAttribute("uname", uname);
   request.setAttribute("uage", uage);
%>

 <jsp:useBean id="stud" class="com.giet.Student" scope="request" />
 <jsp:setProperty name="stud" property="name" value="${uname}" />
<jsp:setProperty name="stud" property="age" value="${uage}" /> 
 

<%-- <% stud.setName("rakesh");%>
<% stud.setAge(30);%>
<br>
<%= stud.getName()%><br>
<%= stud.getAge()%><br> --%> 

Student Name: <jsp:getProperty name="stud" property="name" /><br>
Student Age: <jsp:getProperty name="stud" property="age" />

    </body>
</html>