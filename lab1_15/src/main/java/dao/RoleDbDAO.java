// Пакет доступа к данным скрывает SQL от сервлетов.
package dao;

// Role описывает одну должность.
import domain.Role;
// Общий тип ошибок при работе с хранилищем.
import exception.DAOException;
// JDBC предоставляет соединение, параметризованный запрос и результат выборки.
import java.sql.*;
// ArrayList накапливает объекты в порядке чтения.
import java.util.ArrayList;
// List хранит упорядоченную последовательность объектов.
import java.util.List;

/** JDBC DAO для таблицы roles. */
// Подставляем Role вместо T и наследуем способ подключения.
public class RoleDbDAO extends AbstractDbDAO implements RepositoryDAO<Role> {
    // Создаём должность с автоматически присвоенным кодом.
    @Override public Long insert(Role role) throws DAOException {
        // Название передаётся параметром отдельно от текста SQL.
        String sql = "INSERT INTO roles(rolename) VALUES (?)";
        // Просим JDBC вернуть созданные ключи. Соединение и запрос закроются автоматически.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // Связываем первый параметр с названием и выполняем вставку.
            ps.setString(1, role.getNamerole()); ps.executeUpdate();
            // Переходим к первой строке ключей и читаем первый столбец, иначе возвращаем null.
            try (ResultSet keys = ps.getGeneratedKeys()) { return keys.next() ? keys.getLong(1) : null; }
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Изменяем название без смены кода.
    @Override public void update(Role role) throws DAOException {
        // Первый параметр задаёт новое название, второй выбирает запись.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE roles SET rolename=? WHERE id=?")) {
            // Типы параметров соответствуют текстовому названию и числовому ключу.
            ps.setString(1, role.getNamerole()); ps.setLong(2, role.getId()); ps.executeUpdate();
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Для удаления достаточно идентификатора.
    @Override public void delete(Long id) throws DAOException {
        // Если на должность ссылаются сотрудники, база отклонит DELETE.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM roles WHERE id=?")) {
            // Параметры JDBC нумеруются с единицы. executeUpdate выполняет DELETE.
            ps.setLong(1, id); ps.executeUpdate();
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Ищем должность для формы редактирования.
    @Override public Role findById(Long id) throws DAOException {
        // Первичный ключ гарантирует не более одной строки.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("SELECT id, rolename FROM roles WHERE id=?")) {
            // executeQuery возвращает курсор перед первой строкой. Если next вернул false, записи нет.
            ps.setLong(1, id); try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Получаем должности для таблицы и списка выбора.
    @Override public List<Role> findAll() throws DAOException {
        // Начинаем с пустого списка должностей.
        List<Role> roles = new ArrayList<>();
        // Сортируем по коду и открываем результат SELECT.
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("SELECT id, rolename FROM roles ORDER BY id"); ResultSet rs = ps.executeQuery()) {
            // Преобразуем каждую строку в Role и возвращаем собранный список.
            while (rs.next()) roles.add(map(rs)); return roles;
        // Передаём исходную ошибку SQL через исключение уровня DAO.
        } catch (SQLException e) { throw new DAOException(e); }
    }
    // Столбец rolename переходит в поле namerole через конструктор.
    private Role map(ResultSet rs) throws SQLException { return new Role(rs.getLong("id"), rs.getString("rolename")); }
}
