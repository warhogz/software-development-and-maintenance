// Пакет доступа к данным скрывает SQL от сервлетов.
package dao;

// Person хранит данные одного сотрудника.
import domain.Person;
// Общий тип ошибок при работе с хранилищем.
import exception.DAOException;
// JDBC предоставляет соединение, параметризованный запрос и результат выборки.
import java.sql.*;
// ArrayList накапливает объекты в порядке чтения.
import java.util.ArrayList;
// List хранит упорядоченную последовательность объектов.
import java.util.List;

/** JDBC DAO для таблицы persons. */
// Наследуем подключение и реализуем общий набор операций для Person.
public class PersonDbDAO extends AbstractDbDAO implements RepositoryDAO<Person> {
    // Добавляем сотрудника и возвращаем его новый ключ.
    @Override public Long insert(Person person) throws DAOException {
        // Пять знаков вопроса соответствуют пяти полям. Код создаёт база.
        String sql = "INSERT INTO persons(roleid, firstname, lastname, phone, email) VALUES (?, ?, ?, ?, ?)";
        // Просим JDBC вернуть созданные ключи. Соединение и запрос закроются автоматически.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // Заполняем параметры, выполняем INSERT и читаем первый ключ, если драйвер его вернул.
            fill(ps, person); ps.executeUpdate(); try (ResultSet keys = ps.getGeneratedKeys()) { return keys.next() ? keys.getLong(1) : null; }
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Обновляем уже существующего сотрудника.
    @Override public void update(Person person) throws DAOException {
        // Первые пять параметров задают значения, шестой ограничивает UPDATE одной записью.
        String sql = "UPDATE persons SET roleid=?, firstname=?, lastname=?, phone=?, email=? WHERE id=?";
        // Подготавливаем запрос отдельно от значений и автоматически освобождаем ресурсы.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            // Повторно используем fill, затем привязываем id к шестому параметру и выполняем UPDATE.
            fill(ps, person); ps.setLong(6, person.getId()); ps.executeUpdate();
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Для удаления достаточно идентификатора.
    @Override public void delete(Long id) throws DAOException {
        // WHERE ограничивает удаление сотрудником с указанным ключом.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM persons WHERE id=?")) {
            // Параметры JDBC нумеруются с единицы. executeUpdate выполняет DELETE.
            ps.setLong(1, id); ps.executeUpdate();
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Ищем одного сотрудника для заполнения формы.
    @Override public Person findById(Long id) throws DAOException {
        // Выбираем поля только той записи, чей ключ совпадёт с параметром.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("SELECT id, roleid, firstname, lastname, phone, email FROM persons WHERE id=?")) {
            // executeQuery возвращает курсор перед первой строкой. Если next вернул false, записи нет.
            ps.setLong(1, id); try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Возвращаем список для таблицы сотрудников.
    @Override public List<Person> findAll() throws DAOException {
        // При пустой выборке список останется пустым.
        List<Person> persons = new ArrayList<>();
        // ORDER BY задаёт стабильный порядок по коду.
        String sql = "SELECT id, roleid, firstname, lastname, phone, email FROM persons ORDER BY id";
        // При выходе из try закрываются результат, запрос и соединение.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            // Каждый успешный next переводит курсор на строку, которую map превращает в Person.
            while (rs.next()) persons.add(map(rs)); return persons;
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Порядок общих полей одинаков для INSERT и UPDATE.
    private void fill(PreparedStatement ps, Person p) throws SQLException {
        // Сначала передаём числовой код должности, затем четыре строки в порядке SQL.
        ps.setLong(1, p.getIdRole()); ps.setString(2, p.getFirstName()); ps.setString(3, p.getLastName()); ps.setString(4, p.getPhone()); ps.setString(5, p.getEmail());
    }
    // Читаем поля по именам столбцов. Объект Role позже добавит контроллер.
    private Person map(ResultSet rs) throws SQLException { return new Person(rs.getLong("id"), rs.getString("firstname"), rs.getString("lastname"), rs.getString("phone"), rs.getString("email"), rs.getLong("roleid")); }
}
