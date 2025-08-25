package com.vistaSerena.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class JdbcTestRunner implements CommandLineRunner {

    private final DataSource dataSource;

    public JdbcTestRunner(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception {
        try (Connection connection = dataSource.getConnection()) {
            if (connection != null && !connection.isClosed()) {
                System.out.println("✅ Conexión a la base de datos exitosa!");
            } else {
                System.out.println("❌ No se pudo conectar a la base de datos.");
            }
        }
    }
}
