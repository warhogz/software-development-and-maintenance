// Контроллеры связывают HTTP-запросы с моделью и JSP.
package controller;

// DAO выполняет SQL для сотрудников.
import dao.PersonDbDAO;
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

// По этому адресу ведёт ссылка удаления сотрудника.
@WebServlet("/deleteperson")
// В учебном примере удаление запускается через GET. Для рабочего сайта нужен POST с защитой от CSRF.
public class DeletePersonServlet extends HttpServlet {
    // При переходе по ссылке контейнер вызывает переопределённый doGet.
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Извлекаем id из URL и удаляем выбранного сотрудника через DAO.
        try { new PersonDbDAO().delete(ControllerSupport.id(request)); }
        // Сохраняем причину ошибки базы или преобразования числа внутри ServletException.
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        // Браузер заново запрашивает список сотрудников с учётом пути приложения.
        response.sendRedirect(request.getContextPath() + "/person");
    }
}
