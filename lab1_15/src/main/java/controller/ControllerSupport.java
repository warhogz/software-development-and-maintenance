package controller;

import dao.PersonDbDAO;
import dao.RoleDbDAO;
import domain.Person;
import domain.Role;
import exception.DAOException;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/** Общая подготовка данных для JSP-представлений. */
final class ControllerSupport {
    private ControllerSupport() { }
    static void loadRoles(HttpServletRequest request) throws DAOException { request.setAttribute("roles", new RoleDbDAO().findAll()); }
    static void loadPersons(HttpServletRequest request) throws DAOException {
        RoleDbDAO roleDao = new RoleDbDAO();
        List<Role> roles = roleDao.findAll();
        List<Person> persons = new PersonDbDAO().findAll();
        for (Person person : persons) person.setRole(roles.stream().filter(r -> r.getId().equals(person.getIdRole())).findFirst().orElse(null));
        request.setAttribute("roles", roles); request.setAttribute("persons", persons);
    }
    static Long id(HttpServletRequest request) { return Long.valueOf(request.getParameter("id")); }
}
