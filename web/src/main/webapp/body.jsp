<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.*" %>
<%@ page import="ru.pobegus.model.Body" %>

<jsp:useBean id="bodyList" scope="request" type="java.util.ArrayList"/>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>JSP - Car Body</title>
    <link rel="stylesheet" href="styles.css">
</head>

<body>
<h1><%= "Car Body" %></h1>

<div>
    <table class="table">
        <thead>
        <tr>
            <th>ID&nbsp;<a class="sort" style="text-decoration: none;" href="body-servlet?sort=id">&darr;</a></th>
            <th>Type&nbsp;<a class="sort" style="text-decoration: none;" href="body-servlet?sort=type">&darr;</a></th>
            <th>Color&nbsp;<a class="sort" style="text-decoration: none;" href="body-servlet?sort=color">&darr;</a></th>
            <th>Doors</th>
            <th>VIN</th>
            <th class="th-action">Action</th>
        </tr>
        </thead>
        <c:forEach var="body" items="${bodyList}">
            <tr>
                <td>${body.getId()}</td>
                <td>${body.getType()}</td>
                <td>${body.getColor()}</td>
                <td>${body.getDoors()}</td>
                <td>${body.getVin()}</td>
                <th class="th-action">
                    <button type="button" onClick="location.href='body-servlet?action=update&id=${body.getId()}';">Edit</button>&nbsp;
                    <button type="button" onClick="location.href='body-servlet?action=delete&id=${body.getId()}';">Delete</button>
                </th>
            </tr>
        </c:forEach>
    </table>
    <br>
    <button type="button" onclick="location.href='body-form.jsp';">Add</button>&nbsp;
    <a href="index.jsp"><span>Home</span></a>
</div>
</body>
</html>
