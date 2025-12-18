<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Handling Login</title>
</head>
<body>

<%
    String username = request.getParameter("username");
    String password = request.getParameter("password");
    String role = request.getParameter("role");

    if(username == null || username.trim().isEmpty() ||
    	       password == null || password.trim().isEmpty() ||
    	       role == null || role.trim().isEmpty()) {
%>
        <h3 style="color:red;">All fields are required!</h3>
        <a href="login.jsp">Go Back to Login</a>
<%
    } else {
       

        request.setAttribute("username", username); 

        if("Admin".equalsIgnoreCase(role)) {
          
%>
            <jsp:forward page="admin.jsp">
                <jsp:param name="username" value="<%= username %>" />
            </jsp:forward>
<%
        } else if("Guest".equalsIgnoreCase(role)) {
        
%>
            <jsp:forward page="guest.jsp" />
<%
        }else{
        	%>
        	<jsp:include page="user.jsp" />
        	<%
        }
    }
%>

</body>
</html>
