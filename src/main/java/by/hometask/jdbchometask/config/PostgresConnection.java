package by.hometask.jdbchometask.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgresConnection implements JdbcConnection{
    @Override
    public Connection getConnection() {
        try {
        String connectionUrl = "jdbc:postgresql://localhost:5432/postgres";
        String username = "admin";
        String password = "12345678";
            return DriverManager.getConnection(connectionUrl,username,password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
