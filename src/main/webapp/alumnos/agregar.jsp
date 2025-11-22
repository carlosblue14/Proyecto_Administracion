<%-- 
    Document   : agregar
    Created on : 20 nov. 2025, 18:14:36
    Author     : User
--%>

<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
        <form action="<%= request.getContextPath() %>/AlumnoServlet" method="post">

            ID del Alumno:
            
            <select name="id_usuario" required>
                <option value="">-- Seleccione --</option>
                <% 
                    List<modelo.Usuario> usuarios = 
                        (List<modelo.Usuario>) request.getAttribute("usuarios");

                    if (usuarios != null) {
                        for (modelo.Usuario u : usuarios) {
                %>
                            <option value="<%= u.getIdUsuario() %>">
                                <%= u.getIdUsuario() %>
                            </option>
                <% 
                        }
                    }
                %>
            </select>
            
            <br><br>
            Especialidad: <input type="text" name="especialidad" required><br><br>
            Semestre: 
            
            <select name="semestre" required>
                <option value="">-- Seleccione --</option>
                <option value="1"> I </option>
                <option value="2"> II </option>
                <option value="3"> III </option>
                <option value="4"> IV </option>
                <option value="5"> V </option>
                <option value="6"> VI </option>
            </select>
            
            <br><br>
            Turno:
            
            <select name="turno" required>
                <option value="">-- Seleccione --</option>
                <option value="diurno"> D </option>
                <option value="nocturno"> N </option>
            </select>
            
            <br><br>
            Año Ingreso: <input type="number" name="anio_ingreso"><br><br>
            Año Egreso <input type="number" name="anio_egreso" required><br><br>
            Codigo de Matricula: <input type="text" name="codigo_matricula"><br><br>

            <button type="submit">Agregar</button>
        </form>

        <br>
        <button onclick="location.href='<%= request.getContextPath() %>/AlumnoServlet'">Cancelar</button>
    </body>
</html>