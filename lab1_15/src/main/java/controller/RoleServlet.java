// Контроллеры связывают HTTP-запросы с моделью и JSP.
package controller;

// Через этот DAO читаем или меняем должности.
import dao.RoleDbDAO;
// Role описывает одну должность.
import domain.Role;
// Общий тип ошибок при работе с хранилищем.
import exception.DAOException;
// ServletException передаёт ошибку контейнеру.
import jakarta.servlet.ServletException;
// Аннотация регистрирует маршрут без отдельной записи в web.xml.
import jakarta.servlet.annotation.WebServlet;
// Базовый класс выбирает обработчик по HTTP-методу.
import jakarta.servlet.http.HttpServlet;
// Из запроса читаем параметры, в его атрибутах передаём данные JSP.
import jakarta.servlet.http.HttpServletRequest;
// Через ответ можно отправить браузеру адрес перехода.
import jakarta.servlet.http.HttpServletResponse;
// Ошибка ввода-вывода возможна при работе с потоком.
import java.io.IOException;

/** Список должностей и создание новой должности. */
// Сюда ведут ссылка списка и форма новой должности.
@WebServlet("/role")
// GET показывает должности, POST добавляет запись.
public class RoleServlet extends HttpServlet {
    // При переходе по ссылке контейнер вызывает переопределённый doGet.
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // После загрузки roles сервер выполняет role.jsp в рамках текущего запроса.
        try { ControllerSupport.loadRoles(request); request.getRequestDispatcher("/views/role.jsp").forward(request, response); }
        // Оборачиваем ошибку DAO с сохранением причины.
        catch (DAOException e) { throw new ServletException(e); }
    }
    // При отправке формы методом POST контейнер вызывает doPost.
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Сначала задаём UTF-8, затем читаем поле namerole.
        request.setCharacterEncoding("UTF-8"); String name = request.getParameter("namerole");
        // Проверяем отсутствие и пустоту строки, убираем крайние пробелы и сохраняем должность.
        if (name != null && !name.isBlank()) try { new RoleDbDAO().insert(new Role(name.trim())); } catch (DAOException e) { throw new ServletException(e); }
        // После перенаправления браузер получает свежий список должностей.
        response.sendRedirect(request.getContextPath() + "/role");
    }
}
