package dao;

import conexion.BDConnection;
import modelo.Usuario;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class UsuarioDAO {
    
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try {
            Connection con = BDConnection.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();

                u.setIdUsuario(rs.getString("id_usuario"));
                u.setDni(rs.getString("dni"));
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                u.setTelefonoCasa(rs.getString("telefono_casa"));
                u.setTelefonoCelular(rs.getString("telefono_celular"));
                u.setCorreoElectronico(rs.getString("correo_electronico"));
                u.setDireccion(rs.getString("direccion"));
                u.setUrbanizacion(rs.getString("urbanizacion"));
                u.setDistrito(rs.getString("distrito"));
                u.setTipoUsuario(rs.getString("tipo_usuario"));

                lista.add(u);
            }

        } catch (Exception e) {
            System.out.println("Error en listar usuarios: " + e.getMessage());
        }
        
        return lista;
    }
    
    public void insertar(Usuario u) {

        String sql = "INSERT INTO usuarios (id_usuario, dni, nombres, apellidos, telefono_casa, telefono_celular, correo_electronico, direccion, urbanizacion, distrito, tipo_usuario)"
               + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = BDConnection.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            
            String nuevoID = generarNuevoID(con);
            u.setIdUsuario(nuevoID);
            
            ps.setString(1, u.getIdUsuario());
            ps.setString(2, u.getDni());
            ps.setString(3, u.getNombres());
            ps.setString(4, u.getApellidos());
            ps.setString(5, u.getTelefonoCasa());
            ps.setString(6, u.getTelefonoCelular());
            ps.setString(7, u.getCorreoElectronico());
            ps.setString(8, u.getDireccion());
            ps.setString(9, u.getUrbanizacion());
            ps.setString(10, u.getDistrito());
            ps.setString(11, u.getTipoUsuario());

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            System.out.println("Error al insertar usuario: " + e.getMessage());
        }
    }
    
    private String generarNuevoID(Connection con) throws Exception {
        String sql = "SELECT id_usuario FROM usuarios ORDER BY id_usuario DESC LIMIT 1";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String ultimo = rs.getString(1);
            
            int num = Integer.parseInt(ultimo.substring(3));

            num++;
            
            return String.format("USR%03d", num);
        } else {
            return "USR001";
        }
    }
}