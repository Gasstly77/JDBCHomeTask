package by.hometask.jdbchometask.config;

import java.sql.Connection;

public interface JdbcConnection {
    Connection getConnection();
}
