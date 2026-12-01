<%-- 
    Document   : resultado
    Created on : 2 nov 2026, 15:15:51
    Author     : Juan Monsivais
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Resultado IMC</title>
    </head>
    <body>
        <h2>Resultado del IMC</h2>
        <p>
            IMC:
            <strong>
                ${imc}
            </strong>
        </p>
        <p>
            Categoría:
            <strong>
                ${categoria}
            </strong>
        </p>
        <br>
        <a href="principal.jsp">
            Volver
        </a>
    </body>
</html>
