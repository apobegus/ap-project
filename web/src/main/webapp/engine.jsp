<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.*" %>
<%@ page import="ru.pobegus.model.Engine" %>

<jsp:useBean id="engineList" scope="request" type="java.util.ArrayList"/>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>JSP - Car Engine</title>
    <link rel="stylesheet" href="styles.css">
</head>

<body>
<h1><%= "Car Engine" %></h1>

<div>
    <table class="table">
        <thead>
        <tr>
            <th>ID&nbsp;<a class="sort" style="text-decoration: none;" href="engine-servlet?sort=id">&darr;</a></th>
            <th>Type&nbsp;<a class="sort" style="text-decoration: none;" href="engine-servlet?sort=type">&darr;</a></th>
            <th>Capacity&nbsp;<a class="sort" style="text-decoration: none;" href="engine-servlet?sort=capacity">&darr;</a></th>
            <th>Power&nbsp;<a class="sort" style="text-decoration: none;" href="engine-servlet?sort=power">&darr;</a></th>
            <th>SN</th>
            <th class="th-action">Action</th>
        </tr>
        </thead>
        <c:forEach var="engine" items="${engineList}">
            <tr>
                <td>${engine.getId()}</td>
                <td>${engine.getType()}</td>
                <td>${engine.getCapacity()}</td>
                <td>${engine.getPower()}</td>
                <td>${engine.getSn()}</td>
                <th class="th-action">
                    <button type="button" onClick="location.href='engine-servlet?action=update&id=${engine.getId()}';">Edit</button>&nbsp;
                    <button type="button" onClick="location.href='engine-servlet?action=delete&id=${engine.getId()}';">Delete</button>
                </th>
            </tr>
        </c:forEach>
    </table>
    <br>
    <button type="button" onclick="location.href='engine-form.jsp';">Add</button>&nbsp;
    <a href="index.jsp"><span>Home</span></a>
</div>
</body>
</html>
