<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.*" %>

<%
    boolean isTransmission = false;
    if (request.getAttribute("transmission") != null) {
        isTransmission = true;
%>
<jsp:useBean id="transmission" scope="request" type="ru.pobegus.model.Transmission"/>
<%
    }
%>

<html>
<head>
    <title>JSP - Add/Update Car Transmission</title>
</head>
<body>
<h1><%= "Add/Update Car Transmission" %></h1>
<hr>
<div>
    <form action="transmission-servlet" method="post">
        <input type="hidden" id="key" name="key" <% if (isTransmission) { %> value=${transmission.getId()} <%}%>>
        <table>
            <tr>
                <th>Name</th>
                <th>Value</th>
            </tr>
            <tr>
                <td>Type</td>
                <td><input type="text" id="ftype" name="ftype" <% if (isTransmission) { %> value=${transmission.getType()} <%}%>></td>
            </tr>
            <tr>
                <td>SN</td>
                <td><input type="text" id="fsn" name="fsn" <% if (isTransmission) { %> value=${transmission.getSn()} <%}%>></td>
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