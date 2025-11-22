<%-- 
    Document   : listar
    Created on : 13 nov. 2025, 17:45:49
    Author     : User
--%>

<%@page import="modelo.Solicitud"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Solicitudes Registradas</h1>

        <table border="1" cellpadding="8">
            <tr>
                <th>ID</th>
                <th>ID Usuario</th>
                <th>Fecha</th>
                <th>Asunto</th>
                <th>Fundamentación</th>
                <th>Estado</th>
                <th>Observaciones</th>
            </tr>

            <%
                List<Solicitud> solicitudes = (List<Solicitud>) request.getAttribute("listaSolicitudes");
                if (solicitudes != null) {
                    for (Solicitud s : solicitudes) {
            %>
                <tr>
                    <td><%= s.getIdSolicitud() %></td>
                    <td><%= s.getIdUsuario() %></td>
                    <td><%= s.getFechaSolicitud() %></td>
                    <td><%= s.getAsunto() %></td>
                    <td><%= s.getFundamentacion() %></td>
                    <td><%= s.getEstado() %></td>
                    <td><%= s.getObservaciones() %></td>
                </tr>
            <% 
                    }
                }
            %>

        </table>

        <br>
        <button onclick="location.href='<%= request.getContextPath() %>/index.html'">Volver</button>
    </body>
</html>
