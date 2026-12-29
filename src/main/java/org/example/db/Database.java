package org.example.db;
import java.sql.*;

public class Database {
    private final Connection connection;
    private final Statement statement;

    public Database() throws SQLException {
        this.connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/Student_Management_System",
                "postgres",
                "DB_PASSWORD"
        );
        this.statement = this.connection.createStatement();
    }

    public Statement getStatement() {return statement;}
}
