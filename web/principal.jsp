<%-- 
    Document   : principal
    Created on : 2 nov 2026, 14:44:17
    Author     : Juan Monsivais
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.imc.model.Usuario"%>

<%
    Usuario usuario =
            (Usuario) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Principal</title>
</head>

<body>
    <h2>
        Bienvenido <%= usuario.getNombreCompleto() %>
    </h2>
    <p>
        Usuario:
        <%= usuario.getNombreUsuario() %>
    </p>
    <p>
        Estatura:
        <%= usuario.getEstatura() %> m
    </p>
    <hr>
    <%
        String mensaje =
                (String) request.getAttribute("mensaje");
        if (mensaje != null) {
    %>
    <p style="color:red;">
        <%= mensaje %>
    </p>
    <%
        }
    %>
    <h3>Calcular IMC</h3>
    <form action="CalculoIMCServlet" method="post">
        <label for="peso">
            Peso (kg)
        </label>
        <br>
        <input type="number"
               id="peso"
               name="peso"
               step="0.01"
               required>
        <br><br>
        <button type="submit">
            Calcular IMC
        </button>
    </form>
    <br><br>
    <a href="historial.jsp">
        Ver Historial IMC
    </a>
    <br><br>
    <a href="LogoutServlet">
        Cerrar Sesión
    </a>
</body>
</html>
