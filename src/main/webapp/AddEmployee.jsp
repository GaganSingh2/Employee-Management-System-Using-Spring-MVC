<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Registration</title>
</head>
<body bgcolor="cyan">
	<h1 align="center">Welcome To Employee Registration Page</h1>

<form action="<%= request.getContextPath() %>/addEmployee" method="post">

    <table align="center" border="5" cellpadding="10" cellspacing="10"
           bgcolor="lightblue" width="500">

        <caption>Employee Registration Form</caption>

        <tr>
            <td align="center">Employee Id:</td>
            <td align="center">
                <input type="number" name="empId" style="width:150px; height:30px;" required>
            </td>
        </tr>

        <tr>
            <td align="center">Employee Name:</td>
            <td align="center">
                <input type="text" name="empName" style="width:150px; height:30px;" required>
            </td>
        </tr>
        
        <tr>
            <td align="center">Employee Email:</td>
            <td align="center">
                <input type="email" name="email" style="width:150px; height:30px;" required>
            </td>
        </tr>
        
         <tr>
            <td align="center">Employee Salary:</td>
            <td align="center">
                <input type="number" name="salary" style="width:150px; height:30px;" step="1000" min="1000" max="100000" required>
            </td>
        </tr>

        <tr>
            <td align="center">Department:</td>
            <td align="center">
                <select name="department" required style="width:150px; height:30px;">
                    <option value="">-- Select Department --</option>
                    <option value="Software Developer">Software Developer</option>
                    <option value="Senior SoftWare Engineer">Senior SoftWare Engineer</option>
                    <option value="FrontEnd Developer">FrontEnd Developer</option>
                    <option value="BackEnd Developer">BackEnd Developer</option>
                    <option value="DevOps Developer">DevOps Developer</option>
                    <option value="SalesForce Developer">SalesForce Developer</option>
                    <option value="Testing Engineer">Testing Engineer</option>
                </select>
            </td>
        </tr>

        <tr>
            <td align="center">Employee Joining Date:</td>
            <td align="center">
                <input type="date" name="joiningDate" style="width:150px; height:30px;" required>
            </td>
        </tr>

        
        <tr>
            <td colspan="2" align="center">
                <input type="submit" value="Submit"
                       style="width:150px; height:40px; background-color:yellow;" onclick="return confirm('Are you sure you want to Add?')">
            </td>
        </tr>

    </table>
</form>
</body>
</html>