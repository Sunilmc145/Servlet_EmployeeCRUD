<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix = "c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>
</head>
<body>
<h1>Employee List</h1>
<nav>
<button onclick="window.location.href='${pageContext.request.contextPath}/employees/new'">Add New Employee</button>
<div>
<h2>All Employees</h2>
<c:choose>
	<c:when test="${empty employees}">
		<p>No employee Records Found. Create a new Employee using the Add New Employee Link</p>
	</c:when>
	<c:otherwise>
	<table border="1" cellpadding="8" cellspacing="0" >
	<thead>
		<tr>
			<th>Emp Id</th>	
			<th>Emp Name</th>
			<th>Email</th>
			<th>Salary</th>
			<th>Department</th>
			<th>Created At</th>
			<th>Actions</th>
		</tr>
		</thead>
		<tbody>
		<c:forEach var="e" items="${employees}">
			<tr>
				<td align="center">${e.id}</td>
				<td>
					<a href="${pageContext.request.contextPath}/employees/view?id=${e.id}">${e.name}</a>
				</td>
				<td>${e.email}</td>
				<td align="right">${e.salary}</td>
				<td>${e.department}</td>	
				<td>${e.createdAt}</td>
				<td align="center">
				<a href="${pageContext.request.contextPath}/employees/edit?id=${e.id}">Edit</a>
				&nbsp;|&nbsp;
				<a href="${pageContext.request.contextPath}/employees/delete?id=${e.id}" onClick = "return confirm('Do you want to delete this employee?');">Delete</a>
				</td>
			</tr>
		</c:forEach>
		</tbody>
	</table>
	</c:otherwise>
</c:choose>
</div>
</body>
</html>