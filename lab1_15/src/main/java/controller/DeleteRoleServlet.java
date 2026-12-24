// Контроллеры связывают HTTP-запросы с моделью и JSP.
package controller;

// Через этот DAO читаем или меняем должности.
import dao.RoleDbDAO;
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

// Маршрут удаления должности получает id из ссылки.
@WebServlet("/deleterole")
// Здесь удаление выполняется по GET. Для рабочего сайта нужен POST с защитой от CSRF.
public class DeleteRoleServlet extends HttpServlet {
    // При переходе по ссылке контейнер вызывает переопределённый doGet.
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Удаляем по ключу. Внешний ключ запрещает удалять занятую должность.
        try { new RoleDbDAO().delete(ControllerSupport.id(request)); }
        // Сохраняем причину ошибки базы или преобразования числа внутри ServletException.
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        // После перенаправления браузер получает свежий список должностей.
        response.sendRedirect(request.getContextPath() + "/role");
    }
}
