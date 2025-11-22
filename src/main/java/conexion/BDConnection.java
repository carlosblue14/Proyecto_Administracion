package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class BDConnection {
    
    private static Connection con = null;

    private static final String user = "root";
    private static final String pass = "";
    private static final String bd = "bd_josepardo";
    private static final String ip = "localhost";
    private static final String puerto = "3306";

    private static final String url = "jdbc:mysql://" + ip + ":" + puerto + "/" + bd
            + "?useSSL=false&serverTimezone=UTC";
    private static final String driver = "com.mysql.cj.jdbc.Driver";

    public static Connection conectar() {
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Se logró la conexión a MySQL");
        } catch (Exception e) {
            System.out.println("ERROR CONEXIÓN: " + e.getMessage());
        }

        return con;
    }
}
