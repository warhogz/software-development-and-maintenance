package dao;

import domain.Person;
import exception.DAOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** JDBC DAO для таблицы persons. */
public class PersonDbDAO extends AbstractDbDAO implements RepositoryDAO<Person> {
    @Override public Long insert(Person person) throws DAOException {
        String sql = "INSERT INTO persons(roleid, firstname, lastname, phone, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fill(ps, person); ps.executeUpdate(); try (ResultSet keys = ps.getGeneratedKeys()) { return keys.next() ? keys.getLong(1) : null; }
        } catch (SQLException e) { throw new DAOException(e); }
    }
    @Override public void update(Person person) throws DAOException {
        String sql = "UPDATE persons SET roleid=?, firstname=?, lastname=?, phone=?, email=? WHERE id=?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            fill(ps, person); ps.setLong(6, person.getId()); ps.executeUpdate();
        } catch (SQLException e) { throw new DAOException(e); }
    }
    @Override public void delete(Long id) throws DAOException {
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM persons WHERE id=?")) {
            ps.setLong(1, id); ps.executeUpdate();
        } catch (SQLException e) { throw new DAOException(e); }
    }
    @Override public Person findById(Long id) throws DAOException {
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("SELECT id, roleid, firstname, lastname, phone, email FROM persons WHERE id=?")) {
            ps.setLong(1, id); try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        } catch (SQLException e) { throw new DAOException(e); }
    }
    @Override public List<Person> findAll() throws DAOException {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT id, roleid, firstname, lastname, phone, email FROM persons ORDER BY id";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) persons.add(map(rs)); return persons;
        } catch (SQLException e) { throw new DAOException(e); }
    }
    private void fill(PreparedStatement ps, Person p) throws SQLException {
        ps.setLong(1, p.getIdRole()); ps.setString(2, p.getFirstName()); ps.setString(3, p.getLastName()); ps.setString(4, p.getPhone()); ps.setString(5, p.getEmail());
    }
    private Person map(ResultSet rs) throws SQLException { return new Person(rs.getLong("id"), rs.getString("firstname"), rs.getString("lastname"), rs.getString("phone"), rs.getString("email"), rs.getLong("roleid")); }
}
