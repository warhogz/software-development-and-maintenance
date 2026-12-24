// Контроллеры связывают HTTP-запросы с моделью и JSP.
package controller;

// DAO выполняет SQL для сотрудников.
import dao.PersonDbDAO;
// Через этот DAO читаем или меняем должности.
import dao.RoleDbDAO;
// Person хранит данные одного сотрудника.
import domain.Person;
// Role описывает одну должность.
import domain.Role;
// Общий тип ошибок при работе с хранилищем.
import exception.DAOException;
// Из запроса читаем параметры, в его атрибутах передаём данные JSP.
import jakarta.servlet.http.HttpServletRequest;
// List хранит упорядоченную последовательность объектов.
import java.util.List;

/** Общая подготовка данных для JSP-представлений. */
// Общие операции сервлетов вынесены в один класс внутри пакета.
final class ControllerSupport {
    // Все методы статические, создавать экземпляр не требуется.
    private ControllerSupport() { }
    // Результат SELECT сохраняем под именем roles для цикла JSTL.
    static void loadRoles(HttpServletRequest request) throws DAOException { request.setAttribute("roles", new RoleDbDAO().findAll()); }
    // Готовим одновременно данные таблицы и варианты для выпадающего списка.
    static void loadPersons(HttpServletRequest request) throws DAOException {
        // Создаём объект доступа к таблице roles.
        RoleDbDAO roleDao = new RoleDbDAO();
        // Один раз читаем все должности перед обходом сотрудников.
        List<Role> roles = roleDao.findAll();
        // Второй запрос возвращает сотрудников с числовым кодом должности.
        List<Person> persons = new PersonDbDAO().findAll();
        // Для каждого сотрудника ищем совпадение по значению Long через equals. Если совпадения нет, передаём null.
        for (Person person : persons) person.setRole(roles.stream().filter(r -> r.getId().equals(person.getIdRole())).findFirst().orElse(null));
        // Оба списка доступны JSP до конца текущего запроса.
        request.setAttribute("roles", roles); request.setAttribute("persons", persons);
    }
    // Параметр id приходит строкой. При отсутствии или неверном формате valueOf выбросит NumberFormatException.
    static Long id(HttpServletRequest request) { return Long.valueOf(request.getParameter("id")); }
}
