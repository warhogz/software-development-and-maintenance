package dao;

import domain.Role;
import exception.DAOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** JDBC DAO для таблицы roles. */
public class RoleDbDAO extends AbstractDbDAO implements RepositoryDAO<Role> {
    @Override public Long insert(Role role) throws DAOException {
        String sql = "INSERT INTO roles(rolename) VALUES (?)";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, role.getNamerole()); ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) { return keys.next() ? keys.getLong(1) : null; }
        } catch (SQLException e) { throw new DAOException(e); }
    }
    @Override public void update(Role role) throws DAOException {
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE roles SET rolename=? WHERE id=?")) {
            ps.setString(1, role.getNamerole()); ps.setLong(2, role.getId()); ps.executeUpdate();
        } catch (SQLException e) { throw new DAOException(e); }
    }
    @Override public void delete(Long id) throws DAOException {
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM roles WHERE id=?")) {
            ps.setLong(1, id); ps.executeUpdate();
        } catch (SQLException e) { throw new DAOException(e); }
    }
    @Override public Role findById(Long id) throws DAOException {
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("SELECT id, rolename FROM roles WHERE id=?")) {
            ps.setLong(1, id); try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        } catch (SQLException e) { throw new DAOException(e); }
    }
    @Override public List<Role> findAll() throws DAOException {
        List<Role> roles = new ArrayList<>();
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement("SELECT id, rolename FROM roles ORDER BY id"); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) roles.add(map(rs)); return roles;
        } catch (SQLException e) { throw new DAOException(e); }
    }
    private Role map(ResultSet rs) throws SQLException { return new Role(rs.getLong("id"), rs.getString("rolename")); }
}
