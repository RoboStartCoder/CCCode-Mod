package ru.robo.cccode.utils;

import ru.robo.cccode.Constants;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.nio.file.Path;

public class DatabaseManager {
    private static DatabaseManager instance;

    public static DatabaseManager getInstance() {
        return instance;
    }

    private Connection connection;

    public DatabaseManager(Path dbPath) {
        if (instance != null) {
            throw new RuntimeException("Double database manager creation");
        }
        instance = this;
        try {
            Class.forName("org.sqlite.JDBC");
            String url = "jdbc:sqlite:" + dbPath.toAbsolutePath().toString();
            Constants.LOG.debug("Database: {}", url);
            connection = DriverManager.getConnection(url);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            instance = null;
        }
    }
}
