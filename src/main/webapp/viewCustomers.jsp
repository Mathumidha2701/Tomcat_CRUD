<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Customer" %>
<%  List<Customer> list = (List<Customer>) request.getAttribute("customers");%>
<!DOCTYPE html>
<html>
<head>
    <title>View Customers</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <h2>Customer List</h2>
    <table>
        <tr>
            <th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Actions</th>
        </tr>
        <c:forEach var="cust" items="${customers}">
            <tr>
                <td>${cust.id}</td>
                <td>${cust.name}</td>
                <td>${cust.email}</td>
                <td>${cust.phone}</td>
                <td>
                    <a href="edit?id=${cust.id}">Edit</a> |
                    <a href="delete?id=${cust.id}">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <br>
    <a href="index.jsp">Back</a>
</body>
</html>
