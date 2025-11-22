<%-- 
    Document   : listar
    Created on : 13 nov. 2025, 17:45:43
    Author     : User
--%>

<%@page import="java.util.List"%>
<%@page import="modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Usuarios Registrados</h1>
        
        <button onclick="location.href='<%= request.getContextPath() %>/usuarios/agregar.jsp'">
            Agregar Usuario
        </button>

        <br><br>
        
        <table border="1" cellpadding="8">
            <tr>
                <th>ID</th>
                <th>DNI</th>
                <th>Nombres</th>
                <th>Apellidos</th>
                <th>Telf. Casa</th>
                <th>Telf. Celular</th>
                <th>Correo</th>
                <th>Direccion</th>
                <th>Urbanizacion</th>
                <th>Distrito</th>
                <th>Tipo</th>
            </tr>

            <%
                List<Usuario> lista = (List<Usuario>) request.getAttribute("listaUsuarios");
                if (lista != null) {
                    for (Usuario u : lista) {
            %>
            <tr>
                <td><%= u.getIdUsuario() %></td>
                <td><%= u.getDni() %></td>
                <td><%= u.getNombres() %></td>
                <td><%= u.getApellidos() %></td>
                <td><%= u.getTelefonoCasa() %></td>
                <td><%= u.getTelefonoCelular() %></td>
                <td><%= u.getCorreoElectronico() %></td>
                <td><%= u.getDireccion() %></td>
                <td><%= u.getUrbanizacion() %></td>
                <td><%= u.getDistrito() %></td>
                <td><%= u.getTipoUsuario() %></td>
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