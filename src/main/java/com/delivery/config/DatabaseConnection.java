
package com.delivery.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:postgresql://localhost:5432/burger_delivery";

    private static final String USUARIO = "postgres";

    private static final String SENHA = "123456";

    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection(
            URL,
            USUARIO,
            SENHA
        );
    }
}
