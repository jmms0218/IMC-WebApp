<%-- 
    Document   : login
    Created on : 2 nov 2026, 12:20:21
    Author     : Juan Monsivais
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Login</title>
    </head>
    <body>
        <h2>Inicio de Sesión</h2>
        <%
        String mensaje =
        (String) request.getAttribute("mensaje");

        if(mensaje != null){
        %>
        <p style="color:red;">
            <%= mensaje %>
        </p>

        <%
        }
        %>
        <form action="LoginServlet"
            method="post">
            Usuario:
            <br>                <input type="text"
                accept=""name="nombreUsuario"
                accesskey=""required>
            <br><br>
            Contraseña:
            <br>
                <input type="password"
                accept=""name="password"
                required>
            <br><br>
            <button type="submit">
                Ingresar
            </button>
        </form>
        <br>
            <a href="registro.jsp">
            Registrarse
            </a>
    </body>
</html>
