<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix = "c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>
	<c:choose>
			<c:when test="${not empty employee}"> Edit Employee Records </c:when> 
			<c:otherwise>Create New Employee</c:otherwise>
	</c:choose>
</title>
</head>
<body>
<h1><c:choose>
			<c:when test="${not empty employee}"> Edit Employee</c:when> 
			<c:otherwise>New Employee</c:otherwise>
	</c:choose>
</h1>
<nav>
	<a href="${pageContext.request.contextPath}/employees">back</a>
</nav>

<div>
	<c:choose>
		<c:when test="${not empty employee}">
			<c:set var="formAction" value="/employees/update" />
		</c:when>
		<c:otherwise>
			<c:set var="formAction" value="/employees/insert" />
		</c:otherwise>
	</c:choose>

	<form action="${pageContext.request.contextPath}${formAction}" method="post">
	
	<c:if test="${not empty employee}">
		<input type="hidden" name="id" value="${employee.id}">
	</c:if>
		<table>
			<tr>
					<td>Name: </td>
					<td><input type="text" name="name" required value="${employee.name }" placeholder="Employee Name"></td>
			</tr>
			<tr>
					<td>Email: </td>
					<td><input type="email" name="email" required value="${employee.email}" placeholder="Employee Email"></td>
			</tr>
			<tr>
					<td>Salary: </td>
					<td><input type="number" name="salary" step="0.01" min="0" required value="${employee.salary}" placeholder="Employee Salary"></td>		
			</tr>
			<tr>
					<td>Department: </td>
					<td><input type="text" name="department" required value="${employee.department}" placeholder="Employee Department"></td>		
			</tr>
			<tr>
				<td><button type="submit">Save</button></td>
				<td><a href="${pageContext.request.contextPath}/employees">Cancel</a></td>
			</tr>
		</table>
	</form>
</div>
</body>
</html>