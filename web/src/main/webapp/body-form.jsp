<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.*" %>

<%
    boolean isBody = false;
    if (request.getAttribute("body") != null) {
        isBody = true;
%>
<jsp:useBean id="body" scope="request" type="ru.pobegus.model.Body"/>
<%
    }
%>

<html>
<head>
    <title>JSP - Add/Update Car Body</title>
</head>
<body>
<h1><%= "Add/Update Car Body" %></h1>
<hr>
<div>
    <form action="body-servlet" method="post">
        <input type="hidden" id="key" name="key" <% if (isBody) { %> value=${body.getId()} <%}%>>
        <table>
            <tr>
                <th>Name</th>
                <th>Value</th>
            </tr>
            <tr>
                <td>Type</td>
                <td><input type="text" id="ftype" name="ftype" <% if (isBody) { %> value=${body.getType()} <%}%>></td>
            </tr>
            <tr>
                <td>Color</td>
                <td><input type="text" id="fcolor" name="fcolor" <% if (isBody) { %> value=${body.getColor()} <%}%>></td>
            </tr>
            <tr>
                <td>Doors</td>
                <td><input type="text" id="fdoors" name="fdoors" <% if (isBody) { %> value=${body.getDoors()} <%}%>></td>
            </tr>
            <tr>
                <td>VIN</td>
                <td><input type="text" id="fvin" name="fvin" <% if (isBody) { %> value=${body.getVin()} <%}%>></td>
            </tr>
        </table>
        <br>
        <input type="hidden" name="action" value="save">
        <input type="submit" value="Save">&nbsp;
        <a href="index.jsp"><span>Home</span></a>
    </form>
</div>
</body>
</html>