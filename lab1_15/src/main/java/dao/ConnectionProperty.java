// Пакет доступа к данным скрывает SQL от сервлетов.
package dao;

// Ошибка ввода-вывода возможна при работе с потоком.
import java.io.IOException;
// Поток читает ресурс даже из упакованного приложения.
import java.io.InputStream;
// Properties хранит пары ключ и значение.
import java.util.Properties;

/** Загружает параметры JDBC-подключения из config/db.properties. */
// Класс централизует чтение параметров подключения.
public final class ConnectionProperty {
    // Общий объект настроек создаётся один раз на загрузчик класса.
    private static final Properties PROPERTIES = new Properties();
    // При инициализации класса выполняем блок один раз.
    static {
        // Ищем файл в classpath. Поток закроется автоматически.
        try (InputStream input = ConnectionProperty.class.getClassLoader().getResourceAsStream("config/db.properties")) {
            // Отсутствие ресурса выявляем до попытки чтения.
            if (input == null) throw new IllegalStateException("Не найден config/db.properties");
            // Загружаем пары параметров в память.
            PROPERTIES.load(input);
        // Ошибка чтения прерывает инициализацию класса.
        } catch (IOException e) { throw new ExceptionInInitializerError(e); }
    }
    // Закрытый конструктор оставляет только статический доступ.
    private ConnectionProperty() { }
    // Системное свойство JVM имеет приоритет, что позволяет подменить базу в тесте.
    public static String getProperty(String name) { return System.getProperty(name, PROPERTIES.getProperty(name)); }
}
