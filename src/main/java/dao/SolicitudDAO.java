package dao;

import conexion.BDConnection;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;
import modelo.Solicitud;

public class SolicitudDAO {
    
    public List<Solicitud> listar() {
        List<Solicitud> lista = new ArrayList<>();

        String sql = "SELECT * FROM solicitudes";

        try {
            Connection con = BDConnection.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Solicitud s = new Solicitud();

                s.setIdSolicitud(rs.getString("id_solicitud"));
                s.setIdUsuario(rs.getString("id_usuario"));
                s.setFechaSolicitud(rs.getDate("fecha_solicitud"));
                s.setAsunto(rs.getString("asunto"));
                s.setFundamentacion(rs.getString("fundamentacion"));
                s.setEstado(rs.getString("estado"));
                s.setObservaciones(rs.getString("observaciones"));

                lista.add(s);
            }

        } catch (Exception e) {
            System.out.println("Error en listar usuarios: " + e.getMessage());
        }
        
        return lista;
    }
}