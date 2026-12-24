// Пакет доступа к данным скрывает SQL от сервлетов.
package dao;

// Connection представляет соединение с базой.
import java.sql.Connection;
// DriverManager выбирает драйвер по JDBC-адресу.
import java.sql.DriverManager;
// SQLException сообщает о сбое JDBC.
import java.sql.SQLException;

// Оба DAO наследуют один способ подключения.
abstract class AbstractDbDAO {
    // Соединение закрывает вызывающий метод через try с ресурсами.
    protected Connection getConnection() throws SQLException {
        // Загружаем класс драйвера по имени из настроек.
        try { Class.forName(ConnectionProperty.getProperty("db.driver.class")); }
        // При отсутствии драйвера сохраняем причину в SQLException.
        catch (ClassNotFoundException e) { throw new SQLException("JDBC-драйвер не найден", e); }
        // URL определяет сервер, порт и базу.
        return DriverManager.getConnection(ConnectionProperty.getProperty("db.url"),
                // Логин и пароль берём из тех же настроек.
                ConnectionProperty.getProperty("db.login"), ConnectionProperty.getProperty("db.password"));
    }
}
