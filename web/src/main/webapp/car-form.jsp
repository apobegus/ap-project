<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.*" %>
<%@ page import="ru.pobegus.model.Body" %>
<%@ page import="ru.pobegus.model.Engine" %>
<%@ page import="ru.pobegus.model.Transmission" %>

<%
  boolean isCar = false;
  if (request.getAttribute("car") != null) {
    isCar = true;
%>
<jsp:useBean id="car" scope="request" type="ru.pobegus.model.Car"/>
<%
  }
%>

<jsp:useBean id="bodyList" scope="request" type="java.util.ArrayList"/>
<jsp:useBean id="engineList" scope="request" type="java.util.ArrayList"/>
<jsp:useBean id="transmissionList" scope="request" type="java.util.ArrayList"/>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
  <title>JSP - Add/Update Car Brand</title>
</head>
<body>
<h1><%= "Add/Update Car Brand" %></h1>
<hr>
<div>
  <form action="car-servlet" method="post">
    <input type="hidden" id="key" name="key" <% if (isCar) { %> value=${car.getId()} <%}%>>
    <table>
      <tr>
        <th>Name</th>
        <th>Value</th>
      </tr>
      <tr>
        <td>Brand</td>
        <td><input type="text" id="fbrand" name="fbrand" <% if (isCar) { %> value=${car.getBrand()} <%}%>></td>
      </tr>
      <tr>
        <td>Body</td>
        <td>
          <select name="fbody">
            <option value="">--Please choose an option--</option>
            <c:forEach var="body" items="${bodyList}">
              <option value="${body.getId()}" <% if (isCar) { %>${body.getId() eq car.getBody().getId() ? 'selected' : ''}<%}%>>${body.toString()}</option>
            </c:forEach>
          </select>
        </td>
      </tr>
      <tr>
        <td>Engine</td>
        <td>
          <select name="fengine">
            <option value="">--Please choose an option--</option>
            <c:forEach var="engine" items="${engineList}">
              <option value="${engine.getId()}" <% if (isCar) { %>${engine.getId() eq car.getEngine().getId() ? 'selected' : ''}<%}%>>${engine.toString()}</option>
            </c:forEach>
          </select>
        </td>
      </tr>
      <tr>
        <td>Transmission</td>
        <td>
          <select name="ftransmission">
            <option value="">--Please choose an option--</option>
            <c:forEach var="transmission" items="${transmissionList}">
              <option value="${transmission.getId()}" <% if (isCar) { %>${transmission.getId() eq car.getTransmission().getId() ? 'selected' : ''}<%}%>>${transmission.toString()}</option>
            </c:forEach>
          </select>
        </td>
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