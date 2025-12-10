package com.sakila.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Gestor de conexiones MySQL (Singleton).
 */
public class DatabaseManager {

    private static DatabaseManager instance;
    private String url;
    private String username;
    private String password;
    private String driver;

    private DatabaseManager() {
        try {
            loadDatabaseProperties();
            Class.forName(driver);
            System.out.println("✅ Driver MySQL cargado correctamente");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error: No se encontró el driver MySQL JDBC");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("❌ Error: No se pudo cargar database.properties");
            e.printStackTrace();
        }
    }

    private void loadDatabaseProperties() throws IOException {
        Properties props = new Properties();

        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("database.properties")) {

            if (input == null) {
                throw new IOException("No se encontró database.properties");
            }

            props.load(input);

            this.url = props.getProperty("db.url");
            this.username = props.getProperty("db.username");
            this.password = props.getProperty("db.password");
            this.driver = props.getProperty("db.driver");

            System.out.println("✅ Configuración de BD cargada:");
            System.out.println("   URL: " + url);
            System.out.println("   Usuario: " + username);
        }
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            synchronized (DatabaseManager.class) {
                if (instance == null) {
                    instance = new DatabaseManager();
                }
            }
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Conexión establecida con la base de datos Sakila");
            return conn;
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar con la base de datos:");
            System.err.println("   " + e.getMessage());
            throw e;
        }
    }

    public void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("✅ Conexión cerrada");
            } catch (SQLException e) {
                System.err.println("⚠️ Error al cerrar conexión: " + e.getMessage());
            }
        }
    }

    public boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("❌ Test de conexión fallido: " + e.getMessage());
            return false;
        }
    }
}
