<%-- 
    Document   : listar
    Created on : 15 nov. 2025, 10:00:59
    Author     : User
--%>

<%@page import="modelo.Alumno"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Usuarios Registrados</h1>
        
        <button onclick="location.href='AlumnoServlet?accion=agregar'">Agregar Alumno</button>

        <br><br>
        
        <table border="1" cellpadding="8">
            <tr>
                <th>ID Alumno</th>
                <th>Nombres</th>
                <th>Apellidos</th>
                <th>Especialidad</th>
                <th>Semestre</th>
                <th>Turno</th>
                <th>Año Ingreso</th>
                <th>Año Egreso</th>
                <th>Código Matrícula</th>
            </tr>

            <%
                List<Alumno> lista = (List<Alumno>) request.getAttribute("listaAlumnos");
                if (lista != null) {
                    for (Alumno a : lista) {
            %>
            <tr>
                <td><%= a.getIdAlumno() %></td>
                <td><%= a.getNombresUsuario() %></td>
                <td><%= a.getApellidosUsuario() %></td>
                <td><%= a.getEspecialidad() %></td>
                <td><%= a.getSemestre() %></td>
                <td><%= a.getTurno() %></td>
                <td><%= a.getAnioIngreso() %></td>
                <td><%= a.getAnioEgreso() %></td>
                <td><%= a.getCodigoMatricula() %></td>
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
