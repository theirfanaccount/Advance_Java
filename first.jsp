<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
		<h1 style = "color : red">
			<%
			int number = Integer.parseInt(request.getParameter("n"));
			
			for(int i = 0 ; i<number ;i++){
				for(int j = 0 ; j < number ; j++){	
			%>
				<%= "* " %>
			<% 
				}
				out.println("<br>");
			}
			%>
		
		</h1>
		
		
</body>
</html>