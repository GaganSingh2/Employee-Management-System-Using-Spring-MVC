<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="grey">

	<h1 align="center">Welcome To Employee Search Page</h1>

<form action="<%= request.getContextPath() %>/searchEmployee" method="post">

    <table align="center" border="5" cellpadding="10" cellspacing="10"
           bgcolor="lightblue" width="500">

        <tr>
            <td align="center">Employee ID:</td>
            <td align="center">
                <input type="text" name="empId" style="width:150px; height:30px;" required>
            </td>
        </tr>

        <tr>
            <td colspan="2" align="center">
                <input type="submit" value="Search"
                       style="width:150px; height:30px; background-color:yellow;">
            </td>
        </tr>

    </table>
</form>
</body>
</html>