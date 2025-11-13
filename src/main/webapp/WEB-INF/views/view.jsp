<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1"/>
<title>Employee Details</title>
</head>
<body>
<header>
<h1>Employee Details</h1>
<nav>
<a href= "${pageContext.request.contextPath}/employees">back</a>
</nav>
</header>
<main>
<section>
<div>
<a href="${pageContext.request.contextPath}/employees/edit?id=${employee.id}">Edit</a>
<a href="${pageContext.request.contextPath}/employees/delete?id=${employee.id}">Delete</a>
</div>
<table>
	<tr>
		<td>Employee Name</td>
		<td>${employee.name}</td>
	</tr>
	
	<tr>
		<td>Employee Email</td>
		<td>${employee.email}</td>
	</tr>
	
	<tr>
		<td>Employee Salary</td>
		<td>${employee.salary}</td>
	</tr>
	
	<tr>
		<td>Employee Department</td>
		<td>${employee.department}</td>
	</tr>
	
	<tr>
		<td>Created Date</td>
		<td>${employee.createdAt}</td>
	</tr>
</table>
</section>
</main>
<footer>
&copy; Employee Crud App
</footer>
</body>
</html>