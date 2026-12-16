package dao;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Загружает параметры JDBC-подключения из config/db.properties. */
public final class ConnectionProperty {
    private static final Properties PROPERTIES = new Properties();
    static {
        try (InputStream input = ConnectionProperty.class.getClassLoader().getResourceAsStream("config/db.properties")) {
            if (input == null) throw new IllegalStateException("Не найден config/db.properties");
            PROPERTIES.load(input);
        } catch (IOException e) { throw new ExceptionInInitializerError(e); }
    }
    private ConnectionProperty() { }
    public static String getProperty(String name) { return System.getProperty(name, PROPERTIES.getProperty(name)); }
}
