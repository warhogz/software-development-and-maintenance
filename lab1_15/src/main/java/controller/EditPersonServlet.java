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

// Один адрес обслуживает открытие и сохранение формы сотрудника.
@WebServlet("/editperson")
// Контроллер редактирует существующую запись.
public class EditPersonServlet extends HttpServlet {
    // При переходе по ссылке контейнер вызывает переопределённый doGet.
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Готовим список должностей, находим сотрудника по id и передаём personEdit в JSP через forward.
        try { ControllerSupport.loadPersons(request); request.setAttribute("personEdit", new PersonDbDAO().findById(ControllerSupport.id(request))); request.getRequestDispatcher("/views/editperson.jsp").forward(request, response); }
        // Сохраняем причину ошибки базы или преобразования числа внутри ServletException.
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
    }
    // При отправке формы методом POST контейнер вызывает doPost.
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Задаём кодировку тела формы до первого чтения параметров.
        request.setCharacterEncoding("UTF-8");
        // Берём id из адреса, поля из формы и передаём заполненный Person в UPDATE.
        try { new PersonDbDAO().update(new domain.Person(ControllerSupport.id(request), request.getParameter("firstname"), request.getParameter("lastname"), request.getParameter("phone"), request.getParameter("email"), Long.valueOf(request.getParameter("roleid")))); }
        // Сохраняем причину ошибки базы или преобразования числа внутри ServletException.
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        // Браузер заново запрашивает список сотрудников с учётом пути приложения.
        response.sendRedirect(request.getContextPath() + "/person");
    }
}
