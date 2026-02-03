
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="org.ManagementPages.Employee" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="orange">

	<h2 align="center">Employee Details</h2>
	
	<%
	Employee emp = (Employee) request.getAttribute("employee");

	if (emp == null) {
	%>
    	<h3 align="center" style="color:red;">Employee not found</h3>
	<%
	}	
	else {
	%>
    	<!-- table code here -->
    	<table border="1" align="center" cellpadding="10" bgcolor="lightblue">
    	<tr>
        	<th>Employee ID</th>
        	<th>Name</th>
        	<th>Department</th>
        	<th>Salary</th>
        	<th>Year</th>
        	<th>Email</th>
    	</tr>

    	<tr>
        	<td><%= emp.getEmpId() %></td>
        	<td><%= emp.getEmpName() %></td>
        	<td><%= emp.getDepartment() %></td>
        	<td><%= emp.getSalary() %></td>
        	<td><%= emp.getJoiningDate() %></td>
        	<td><%= emp.getEmail() %></td>
    	</tr>
		</table>
	<%
	}
	%>
	
</body>
</html>