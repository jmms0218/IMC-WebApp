<%-- 
    Document   : historial
    Created on : 2 nov 2026, 15:40:13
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
    <title>Historial IMC</title>
</head>
<body>
    <h2>
        Historial IMC de
        <%= usuario.getNombreCompleto() %>
    </h2>
    <table border="1">
       <thead>
            <tr>
                <th>Fecha</th>
                <th>Peso (kg)</th>
                <th>IMC</th>
                <th>Categoría</th>
            </tr>
        </thead>
        <tbody id="tablaHistorial">
        </tbody>
    </table>
    <br>
    <a href="principal.jsp">
        Regresar
    </a>
    <script>
        const idUsuario =
                <%= usuario.getIdUsuario() %>;
        fetch('/IMC/api/historial/' + idUsuario)
            .then(response => response.json())
            .then(data => {
    console.log("JSON recibido:", data);
    let tabla =
            document.getElementById(
                    "tablaHistorial");
    tabla.innerHTML = "";
    data.forEach(registro => {
let fila =
        document.createElement("tr");
fila.innerHTML =
        "<td>" + registro.fechaMedicion + "</td>" +
        "<td>" + registro.peso + "</td>" +
        "<td>" + registro.imc + "</td>" +
        "<td>" + registro.categoria + "</td>";
        tabla.appendChild(fila);
    });
})
.catch(error => {
    console.error(error);
    alert(
        "Error al cargar historial: "
        + error.message);
});
    </script>
</body>
</html>
