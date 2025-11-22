package dao;

import conexion.BDConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Alumno;

public class AlumnoDAO {
    
    public List<Alumno> listar() {
        List<Alumno> lista = new ArrayList<>();

        String sql = "SELECT a.id_alumno, a.id_usuario, a.especialidad, a.semestre, a.turno, "
                   + "a.anio_ingreso, a.anio_egreso, a.codigo_matricula, "
                   + "u.nombres, u.apellidos "
                   + "FROM alumnos a "
                   + "INNER JOIN usuarios u ON a.id_usuario = u.id_usuario";

        try {
            Connection con = BDConnection.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Alumno a = new Alumno();

                a.setIdAlumno(rs.getString("id_alumno"));
                a.setIdUsuario(rs.getString("id_usuario"));
                a.setEspecialidad(rs.getString("especialidad"));
                a.setSemestre(rs.getString("semestre"));
                a.setTurno(rs.getString("turno"));
                a.setAnioIngreso(rs.getInt("anio_ingreso"));
                a.setAnioEgreso(rs.getInt("anio_egreso"));
                a.setCodigoMatricula(rs.getString("codigo_matricula"));

                // Nuevos campos del usuario
                a.setNombresUsuario(rs.getString("nombres"));
                a.setApellidosUsuario(rs.getString("apellidos"));

                lista.add(a);
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error en listar alumnos: " + e.getMessage());
        }

        return lista;
    }
    
    public void insertar(Alumno a) {

        String sql = "INSERT INTO alumnos (id_alumno, id_usuario, especialidad, semestre, turno, anio_ingreso, anio_egreso, codigo_matricula)"
            + " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = BDConnection.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            String nuevoID = generarNuevoID(con);
            a.setIdAlumno(nuevoID);

            ps.setString(1, a.getIdAlumno());
            ps.setString(2, a.getIdUsuario());
            ps.setString(3, a.getEspecialidad());
            ps.setString(4, a.getSemestre());
            ps.setString(5, a.getTurno());
            ps.setInt(6, a.getAnioIngreso());
            ps.setInt(7, a.getAnioEgreso());
            ps.setString(8, a.getCodigoMatricula());

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            System.out.println("Error al insertar alumno: " + e.getMessage());
        }
    }
    
    private String generarNuevoID(Connection con) throws Exception {
        String sql = "SELECT id_alumno FROM alumnos ORDER BY id_alumno DESC LIMIT 1";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String ultimo = rs.getString(1);
            int num = Integer.parseInt(ultimo.substring(3));
            num++;
            return String.format("ALM%03d", num);
        } else {
            return "ALM001";
        }
    }
}
