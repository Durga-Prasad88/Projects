<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
    <% 
        out.println("This is getdata page"); 
       out.println("Data added to getdata page"); 
   
    
    String uname=request.getParameter("un");
    String pwd=request.getParameter("pwd");
    
    Cookie ck1=new Cookie("un",uname);
    response.addCookie(ck1);
    
    Cookie ck2=new Cookie("pwd",pwd);
    response.addCookie(ck2);
    
    %>
    <a href="collectdata.jsp">Click Next page</a>
    
    
</body>
</html>
