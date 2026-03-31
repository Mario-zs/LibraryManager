package util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Statement;
import java.io.File;

public class Conexion {

    private static final String URL = "jdbc:sqlite:data/libreria.db";
    private static String insertarUsuario
            = "INSERT OR IGNORE INTO usuario (username, password) VALUES ('admin', '"
            + Seguridad.generarHash("1234") + "')";
    private static Connection cn;

    public static Connection conectar() {

        try {

            File carpeta = new File("data");
            if (!carpeta.exists()) {
                carpeta.mkdir();
            }

            // Conectar con SQLite
            cn = DriverManager.getConnection(URL);

            // Activar Foreing keys
            try (Statement st = cn.createStatement()) {
                st.execute("PRAGMA foreign_keys = ON");
            } catch (SQLException e) {
                throw new RuntimeException("Error al activar Foreing keys " + e);
            }

            // Crear tablas sis no existen
            crearTablas();

        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar con la base de datos.", e);
        }
        return cn;
    }

    private static void crearTablas() {

        // Tabla usuario
        String tablaUsuario
                = "CREATE TABLE IF NOT EXISTS usuario ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "username TEXT NOT NULL UNIQUE, "
                + "password TEXT NOT NULL"
                + ");";

        // Tabla Libros
        String tablaLibros
                = "CREATE TABLE IF NOT EXISTS libros ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "isbn TEXT NOT NULL UNIQUE, "
                + "titulo TEXT NOT NULL, "
                + "autor TEXT NOT NULL, "
                + "editorial TEXT, "
                + "precio REAL NOT NULL, "
                + "stock INTEGER NOT NULL"
                + ");";

        try (Statement st = cn.createStatement()) {

            st.execute(tablaUsuario);
            st.execute(tablaLibros);
            st.execute(insertarUsuario);

        } catch (SQLException e) {
            throw new RuntimeException("Error al generar tablas " + e);
        }

    }

}
