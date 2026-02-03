<html>
<head>
	<title>Admin Page</title>
</head>
<body bgcolor="orange">
<!--<h2><%= "Hello World!" %></h2>-->

	<h1 align="center"><%= "Welcome To Admin Page" %></h1>
	<table align="center" border="5" cellpadding="10" cellspacing="10"
           bgcolor="lightblue" width="500">

        <tr bgcolor="orange">
            <th>Task</th>
            <th>Navigate Page</th>
        </tr>

        <tr>
            <td align="center">Add Employee 👉</td>
            <td align="center">
                <a href="<%= request.getContextPath() %>/AddEmployee.jsp">Add</a>
            </td>
        </tr>

        <tr>
            <td align="center">View Employee 👉</td>
            <td align="center">
                <a href="<%= request.getContextPath() %>/ViewEmployee.jsp">View</a>
            </td>
        </tr>

        <tr>
            <td align="center">Update Employee 👉</td>
            <td align="center">
                <a href="<%= request.getContextPath() %>/UpdateEmployee.jsp">Update</a>
            </td>
        </tr>

        <tr>
            <td align="center">Search Employee 👉</td>
            <td align="center">
                <a href="<%= request.getContextPath() %>/SearchEmployee.jsp">Search</a>
            </td>
        </tr>

        <tr>
            <td align="center">Delete Employee 👉</td>
            <td align="center">
                <a href="<%= request.getContextPath() %>/DeleteEmployee.jsp">Delete</a>
            </td>
        </tr>

    </table>

</body>
</html>
