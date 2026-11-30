<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.*" %>
<%@ page import="ru.pobegus.model.Transmission" %>

<jsp:useBean id="transmissionList" scope="request" type="java.util.ArrayList"/>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>JSP - Car Transmission</title>
    <link rel="stylesheet" href="styles.css">
</head>

<body>
<h1><%= "Car Transmission" %></h1>

<div>
    <table class="table">
        <thead>
        <tr>
            <th>ID&nbsp;<a class="sort" style="text-decoration: none;" href="transmission-servlet?sort=id">&darr;</a></th>
            <th>Type&nbsp;<a class="sort" style="text-decoration: none;" href="transmission-servlet?sort=type">&darr;</a></th>
            <th>SN</th>
            <th class="th-action">Action</th>
        </tr>
        </thead>
        <c:forEach var="transmission" items="${transmissionList}">
            <tr>
                <td>${transmission.getId()}</td>
                <td>${transmission.getType()}</td>
                <td>${transmission.getSn()}</td>
                <th class="th-action">
                    <button type="button" onClick="location.href='transmission-servlet?action=update&id=${transmission.getId()}';">Edit</button>&nbsp;
                    <button type="button" onClick="location.href='transmission-servlet?action=delete&id=${transmission.getId()}';">Delete</button>
                </th>
            </tr>
        </c:forEach>
    </table>
    <br>
    <button type="button" onclick="location.href='transmission-form.jsp';">Add</button>&nbsp;
    <a href="index.jsp"><span>Home</span></a>
</div>
</body>
</html>
