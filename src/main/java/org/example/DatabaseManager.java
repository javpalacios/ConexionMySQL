package org.example;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

class DatabaseManager {
    private Connection connection;

    public DatabaseManager(String url, String user, String password) {
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            throw new RuntimeException("Error al conectar a la base de datos", e);
        }
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "nombre VARCHAR(100), " +
                "correo VARCHAR(100))";
        executeUpdate(sql);
    }

    public void insertData() {
        String sql = "INSERT INTO usuarios (nombre, correo) VALUES " +
                "('Juan Perez', 'juan@example.com'), " +
                "('Maria Gomez', 'maria@example.com') " +
                "ON DUPLICATE KEY UPDATE nombre=VALUES(nombre), correo=VALUES(correo)";
        executeUpdate(sql);
    }

    public void queryData() {
        String sql = "SELECT * FROM usuarios";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" + rs.getString("nombre") + "\t" + rs.getString("correo"));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al consultar datos", e);
        }
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al cerrar la conexión", e);
        }
    }

    private void executeUpdate(String sql) {
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (Exception e) {
            throw new RuntimeException("Error al ejecutar actualización", e);
        }
    }
}
