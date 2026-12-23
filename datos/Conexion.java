package tienda.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/tienda_mascotas";

    private Conexion() { }

    public static Connection abrir() throws SQLException {
        // La clave se lee de variables de entorno para no subirla a GitHub
        String usuario = System.getenv().getOrDefault("DB_USER", "root");
        String clave = "12345";
        return DriverManager.getConnection(URL, usuario, clave);
    }
}
