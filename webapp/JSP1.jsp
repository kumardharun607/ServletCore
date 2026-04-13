<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%RequestDispatcher r=request.getRequestDispatcher("/header");
r.include(request, response);%>
<%="This is JSP File" %>
<input type="text" name="name" value="" placeholder="Enter a name">


<%!String name=""; %>

<% name=request.getParameter("name"); %>
<a href="http://localhost:8080/servlet1/JSP1.jsp?name="+<%=name %>><input type="submit"></a>
<%if(name!=null)
	{%>
	<%="This is your name "+name %>
	<%System.out.println(name); %>
	
	<%}
	%>


</body>
</html>