package cafeteria.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Esta clase solo se encarga de la conexión JDBC con SQLite.
// No sabe nada de la ventana, solo devuelve un mensaje.
public class ConexionBD {

    private static final String DRIVER = "org.sqlite.JDBC";
    private static final String URL = "jdbc:sqlite:cafeteria.db";

    // Prueba la conexión y hace una consulta simple.
    // El try-with-resources cierra la conexión solo.
    public String probarConexion() {
        try {
            // carga el driver (si falta el .jar sale ClassNotFoundException)
            Class.forName(DRIVER);

            try (Connection conexion = DriverManager.getConnection(URL);
                 Statement sentencia = conexion.createStatement();
                 ResultSet resultado = sentencia.executeQuery("SELECT sqlite_version()")) {

                String version = resultado.next() ? resultado.getString(1) : "desconocida";
                return "[OK] Conexión exitosa a la base de datos local (SQLite " + version + ").";
            }

        } catch (ClassNotFoundException e) {
            return "[ERROR] No se encontró el driver JDBC de SQLite (" + DRIVER + "). "
                    + "Agrega sqlite-jdbc.jar al classpath. Detalle: " + e.getMessage();
        } catch (SQLException e) {
            return "[ERROR] No se pudo conectar a la base de datos. "
                    + "Código: " + e.getErrorCode() + ". Detalle: " + e.getMessage();
        }
    }
}
