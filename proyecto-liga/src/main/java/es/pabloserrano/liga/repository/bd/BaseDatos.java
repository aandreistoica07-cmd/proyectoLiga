package es.pabloserrano.liga.repository.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * FASE 5. Todo lo que tiene que ver con conectarse a MariaDB y con las tablas.
 * Las tablas ya se crean solas (crearTablas está hecho). Tú solo tienes que hacer getConnection().
 */
public class BaseDatos {

    // Datos de conexión de XAMPP. La base de datos "liga" se crea sola la primera vez.
    private static final String URL = "jdbc:mariadb://localhost:3306/liga?createDatabaseIfNotExist=true";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "dam2026";

    /*
     * Abre una conexión con DriverManager.getConnection usando las tres constantes de arriba.
     * Quien pide la conexión se encarga de cerrarla (con try-with-resources).
     */
    public static Connection getConnection() throws SQLException {
        
        Connection con = DriverManager.getConnection(URL,USUARIO,PASSWORD);


       return con;
    }

    /**
     * YA HECHO. Crea las tablas si todavía no existen. Se llama al arrancar la aplicación en modo BD.
     * Como usamos IF NOT EXISTS, si las tablas ya están no se toca nada y los datos se conservan.
     *
     * El orden importa: jugador apunta a equipo, y traspaso apunta a las dos,
     * así que equipo tiene que crearse primero.
     */
    public static void crearTablas() {
        try (Connection con = getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS equipo (
                        id     INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(50) NOT NULL,
                        ciudad VARCHAR(50) NOT NULL
                    )""");

            st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS jugador (
                        id        INT AUTO_INCREMENT PRIMARY KEY,
                        nombre    VARCHAR(50) NOT NULL,
                        dorsal    INT NOT NULL,
                        posicion  VARCHAR(30) NOT NULL,
                        edad      INT NOT NULL,
                        equipo_id INT NOT NULL,
                        FOREIGN KEY (equipo_id) REFERENCES equipo(id)
                    )""");

            st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS traspaso (
                        id                INT AUTO_INCREMENT PRIMARY KEY,
                        jugador_id        INT NOT NULL,
                        equipo_origen_id  INT NOT NULL,
                        equipo_destino_id INT NOT NULL,
                        fecha             TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        FOREIGN KEY (jugador_id)        REFERENCES jugador(id),
                        FOREIGN KEY (equipo_origen_id)  REFERENCES equipo(id),
                        FOREIGN KEY (equipo_destino_id) REFERENCES equipo(id)
                    )""");

        } catch (SQLException e) {
            throw new RuntimeException("No se pueden crear las tablas. ¿Está arrancado MariaDB en XAMPP? "
                    + e.getMessage());
        }
    }
}
