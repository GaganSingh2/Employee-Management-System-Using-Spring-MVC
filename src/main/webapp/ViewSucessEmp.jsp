<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<body bgcolor="cyan">

<h2 align="center">Employee Details</h2>

<table border="1" align="center" cellpadding="10" bgcolor="lightblue">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Department</th>
    <th>Salary</th>
    <th>Joining Date</th>
    <th>Email</th>
</tr>

<c:if test="${empty empList}">
    <tr>
        <td colspan="6" align="center" style="color:red;">
            No employee records found
        </td>
    </tr>
</c:if>

<c:forEach var="emp" items="${empList}">
    <tr>
        <td>${emp.empId}</td>
        <td>${emp.empName}</td>
        <td>${emp.department}</td>
        <td>${emp.salary}</td>
        <td>${emp.joiningDate}</td>
        <td>${emp.email}</td>
    </tr>
</c:forEach>

</table>

</body>
</html>
