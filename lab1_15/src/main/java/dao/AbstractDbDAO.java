package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

abstract class AbstractDbDAO {
    protected Connection getConnection() throws SQLException {
        try { Class.forName(ConnectionProperty.getProperty("db.driver.class")); }
        catch (ClassNotFoundException e) { throw new SQLException("JDBC-драйвер не найден", e); }
        return DriverManager.getConnection(ConnectionProperty.getProperty("db.url"),
                ConnectionProperty.getProperty("db.login"), ConnectionProperty.getProperty("db.password"));
    }
}
