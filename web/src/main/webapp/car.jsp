<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.*" %>
<%@ page import="ru.pobegus.model.Car" %>

<jsp:useBean id="carList" scope="request" type="java.util.ArrayList"/>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>JSP - Car Brand</title>
    <link rel="stylesheet" href="styles.css">
</head>

<body>
<h1><%= "Car Brand" %></h1>

<div>
    <table class="table">
        <thead>
        <tr>
            <th>ID&nbsp;<a class="sort" style="text-decoration: none;" href="car-servlet?sort=id">&darr;</a></th>
            <th>Brand&nbsp;<a class="sort" style="text-decoration: none;" href="car-servlet?sort=brand">&darr;</a></th>
            <th>Equipment</th>
            <th class="th-action">Action</th>
        </tr>
        </thead>
        <c:forEach var="car" items="${carList}">
            <tr>
                <td>${car.getId()}</td>
                <td>${car.getBrand()}</td>
                <td>
                    <div class="equipment">${car.getBody().toString()}</div>
                    <div class="equipment">${car.getEngine().toString()}</div>
                    <div class="equipment">${car.getTransmission().toString()}</div>
                </td>
                <th class="th-action">
                    <button type="button" onClick="location.href='car-servlet?action=update&id=${car.getId()}';">Edit</button>&nbsp;
                    <button type="button" onClick="location.href='car-servlet?action=delete&id=${car.getId()}';">Delete</button>
                </th>
            </tr>
        </c:forEach>
    </table>
    <br>
    <button type="button" onclick="location.href='car-servlet?action=add';">Add</button>&nbsp;
    <a href="index.jsp"><span>Home</span></a>
</div>
</body>
</html>
