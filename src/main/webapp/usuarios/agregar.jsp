<%-- 
    Document   : agregar
    Created on : 14 nov. 2025, 22:02:51
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Agregar Usuario</title>
    </head>
    <body>
        <h1>Registrar Nuevo Usuario</h1>

        <form action="<%= request.getContextPath() %>/UsuarioServlet" method="post">

            DNI: <input type="text" name="dni" required><br><br>
            Nombres: <input type="text" name="nombres" required><br><br>
            Apellidos: <input type="text" name="apellidos" required><br><br>
            Teléfono Casa: <input type="text" name="telefonoCasa"><br><br>
            Teléfono Celular: <input type="text" name="telefonoCelular"><br><br>
            Correo: <input type="email" name="correo" required><br><br>
            Dirección: <input type="text" name="direccion"><br><br>
            Urbanización: <input type="text" name="urbanizacion"><br><br>
            Distrito: <input type="text" name="distrito"><br><br>
            Tipo Usuario:
            <select name="tipoUsuario" required>
                <option value="">-- Seleccione --</option>
                <option value="Alumno">Alumno</option>
                <option value="Profesor">Profesor</option>
                <option value="Trabajador">Trabajador</option>
                <option value="Administrador">Administrador</option>
            </select>
            <br><br>

            <button type="submit">Guardar</button>
        </form>

        <br>
        <button onclick="location.href='<%= request.getContextPath() %>/UsuarioServlet'">Cancelar</button>
    </body>
</html>
