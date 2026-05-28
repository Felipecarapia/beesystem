package com.example.voltguard.database;

import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.springframework.stereotype.Component;

@Component
public class ConexaoSupabase {

    private final DataSource dataSource;

    public ConexaoSupabase(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Connection getConnetion() throws SQLException {
        return dataSource.getConnection();
    }

    public Connection getConnection() throws SQLException {
        return getConnetion();
    }
}
