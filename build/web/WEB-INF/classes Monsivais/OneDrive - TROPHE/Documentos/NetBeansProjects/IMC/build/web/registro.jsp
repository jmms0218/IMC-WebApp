<%-- 
    Document   : registro
    Created on : 2 nov 2026, 11:46:07
    Author     : Juan Monsivais
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro de Usuario</title>
</head>
<body>
<h2>Registro de Usuario</h2>
<%
    String mensaje = (String) request.getAttribute("mensaje");

    if (mensaje != null) {
%>
<p style="color:red;">
    <%= mensaje %>
</p>
<%
    }
%>
<form action="RegistroUsuarioServlet" method="post">
    Nombre Completo:
    <br>
    <input type="text"
           name="nombreCompleto"
           required>
    <br><br>
    Nombre de Usuario:
    <br>
    <input type="text"
           name="nombreUsuario"
           required>
    <br><br>
    Contraseña:
    <br>
    <input type="password"
           name="password"
           required>
    <br><br>
    Edad:
    <br>
    <input type="number"
           name="edad"
           min="15"
           required>
    <br><br>
    Sexo:
    <br>
    <select name="sexo">
        <option value="M">Masculino</option>
        <option value="F">Femenino</option>
        <option value="O">Otro</option>
    </select>
    <br><br>
    Estatura (m):
    <br>
    <input type="number"
           step="0.01"
           min="1.00"
           max="2.50"
           name="estatura"
           required>
    <br><br>
    <button type="submit">
        Registrarme
    </button>
</form>
</body>
</html>
