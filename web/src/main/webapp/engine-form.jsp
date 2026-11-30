<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.*" %>

<%
    boolean isEngine = false;
    if (request.getAttribute("engine") != null) {
        isEngine = true;
%>
<jsp:useBean id="engine" scope="request" type="ru.pobegus.model.Engine"/>
<%
    }
%>

<html>
<head>
    <title>JSP - Add/Update Car Engine</title>
</head>
<body>
<h1><%= "Add/Update Car Engine" %></h1>
<hr>
<div>
    <form action="engine-servlet" method="post">
        <input type="hidden" id="key" name="key" <% if (isEngine) { %> value=${engine.getId()} <%}%>>
        <table>
            <tr>
                <th>Name</th>
                <th>Value</th>
            </tr>
            <tr>
                <td>Type</td>
                <td><input type="text" id="ftype" name="ftype" <% if (isEngine) { %> value=${engine.getType()} <%}%>></td>
            </tr>
            <tr>
                <td>Capacity</td>
                <td><input type="text" id="fcapacity" name="fcapacity" <% if (isEngine) { %> value=${engine.getCapacity()} <%}%>></td>
            </tr>
            <tr>
                <td>Power</td>
                <td><input type="text" id="fpower" name="fpower" <% if (isEngine) { %> value=${engine.getPower()} <%}%>></td>
            </tr>
            <tr>
                <td>SN</td>
                <td><input type="text" id="fsn" name="fsn" <% if (isEngine) { %> value=${engine.getSn()} <%}%>></td>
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