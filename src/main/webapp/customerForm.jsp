<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Customer Form</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

    <h2>
        <c:choose>
            <c:when test="${not empty customer}">Update</c:when>
            <c:otherwise>Add</c:otherwise>
        </c:choose>
        Customer
    </h2>

    <form action="add" method="post">
        
        <input type="hidden" name="id" value="${customer.id}" />

        <label>Name:</label>
        <input type="text" name="name" value="${customer.name}" required><br>

        <label>Email:</label>
        <input type="email" name="email" value="${customer.email}" required><br>

        <label>Phone:</label>
        <input type="text" name="phone" value="${customer.phone}" required><br>

        <!-- Correctly use c:choose to render full <input> tags -->
        <c:choose>
            <c:when test="${not empty customer}">
                <input type="submit" value="Update Customer">
            </c:when>
            <c:otherwise>
                <input type="submit" value="Add Customer">
            </c:otherwise>
        </c:choose>
        
    </form>
</body>
</html>
