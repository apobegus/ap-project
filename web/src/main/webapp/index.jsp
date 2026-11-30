<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>JSP - Car Factory</title>
  <link rel="stylesheet" href="app.css">
</head>
<body>
<h1><%= "Car Factory" %></h1>

<div class="content">
  <table class="holder"><tbody>
  <tr>
    <td class="tdleft">

      <table class="caption"><tbody>
      <tr><td><h1>Web Application using Jakarta EE</h1></td></tr>
      </tbody></table>
      <br>
      <table class="description"><tbody>
      <tr><td><b>Autor:</b> Andrey Pobegus</td></tr>
      <tr><td><b>Date:</b> 25.04.2024</td></tr>
      </tbody></table>

    </td>
    <td class="tdright">

      <nav>
        <ul class="pages">
          <li>
            <a href="car-servlet">
              <span>Марки Автомобилей</span>
            </a>
          </li>
          <li>
            <a href="body-servlet">
              <span>Типы кузова автомобиля</span>
            </a>
          </li>
          <li>
            <a href="engine-servlet">
              <span>Двигатели автомобиля</span>
            </a>
          </li>
          <li>
            <a href="transmission-servlet">
              <span>Трансмиссии автомобиля</span>
            </a>
          </li>
        </ul>
      </nav>

    </td>
  </tr>
  </tbody></table>
  <hr>
</div>

</body>
</html>