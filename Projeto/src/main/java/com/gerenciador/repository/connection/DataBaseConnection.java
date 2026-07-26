package com.gerenciador.repository.connection;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Objects;

public class DataBaseConnection {
    public static Connection getConnection() throws SQLException {

        String url = "jdbc:postgresql://localhost:5433/postgres";
        String user = "postgres";

        Dotenv dotenv = Dotenv.load();

        String password = dotenv.get("DB_PASSWORD");
        return DriverManager.getConnection(url, user, password);
    }
}