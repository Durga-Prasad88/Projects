<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <%  String un=request.getParameter("un");
   String pwd=request.getParameter("pwd");
   %>
  <%if(un.equals("dhoni")&& pwd.equals("1234")){ %>
  <jsp:forward page="home.jsp"></jsp:forward>
  
<%}else{ %>
<%="Credentials are incorrect pleace enter again" %>
<%@ include file="login.jsp" %>
<%} %>

</body>
</html>