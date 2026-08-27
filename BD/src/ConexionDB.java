import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConexionDB {

    private static final String HOST_URL = "jdbc:mariadb://localhost:3306/";
    private static final String DB_NAME = "mysql";
    private static final String URL = HOST_URL + DB_NAME;
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static Connection conectar() {
        try {
            Class.forName("org.mariadb.jdbc.Driver");

            try (Connection connHost = DriverManager.getConnection(HOST_URL, USER, PASSWORD);
                 Statement st = connHost.createStatement()) {
                st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            }

            try (Connection connDb = DriverManager.getConnection(URL, USER, PASSWORD);
                 Statement st = connDb.createStatement()) {
                st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS estudiante ("
                        + "id INT PRIMARY KEY,"
                        + "nombre VARCHAR(100),"
                        + "carrera VARCHAR(100),"
                        + "facultad VARCHAR(100),"
                        + "indice DOUBLE,"
                        + "fechanacimiento VARCHAR(20),"
                        + "fechaingreso VARCHAR(20),"
                        + "sexo VARCHAR(10)"
                        + ")"
                );
            }

            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Error de conexion a MariaDB.");
            System.out.println("Verifica credenciales, permisos de usuario y estado del servidor MariaDB.");
            e.printStackTrace();
            return null;
        }
    }
}
