package app.medicall.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionService {

    public static Connection getConnection() throws SQLException {
        final String user = PropertyService.getDatabaseUser();
        final String password = PropertyService.getDatabasePassword();
        final String url = PropertyService.getDatabaseUrl();
        final String driver = "org.postgresql.Driver";

        try {
            Class.forName(driver);
            return DriverManager.getConnection(url, user, password);
        }
        catch (SQLException e) {
            throw e;
        }
        catch (ClassNotFoundException e) {
            throw new SQLException("Driver for PostgreSQL not found");
        }
    }
}
