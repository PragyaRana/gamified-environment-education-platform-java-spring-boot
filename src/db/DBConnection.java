package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton JDBC connection manager.
 * Change DB_URL / USER / PASSWORD to match your MySQL setup.
 */
public class DBConnection {

    // ── Configuration ────────────────────────────────────────────────
    private static final String DB_URL  = "jdbc:mysql://localhost:3306/ecolearn_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root";          // ← change this
    // ─────────────────────────────────────────────────────────────────

    private static Connection connection = null;

    /** Private constructor prevents direct instantiation. */
    private DBConnection() {}

    /**
     * Returns the single shared {@link Connection}.
     * Reconnects automatically if the previous connection is closed.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load the MySQL JDBC driver (required for some environments)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. " +
                    "Add mysql-connector-java.jar to the classpath.", e);
        }

        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            System.out.println("[DBConnection] Connected to MySQL successfully.");
        }
        return connection;
    }

    /** Closes the shared connection (call on application exit). */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DBConnection] Connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("[DBConnection] Error closing connection: " + e.getMessage());
        }
    }
}
