// Контроллеры связывают HTTP-запросы с моделью и JSP.
package controller;

// DAO выполняет SQL для сотрудников.
import dao.PersonDbDAO;
// Person хранит данные одного сотрудника.
import domain.Person;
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

/** Список сотрудников и создание новой записи. */
// Маршрут списка сотрудников и формы добавления.
@WebServlet("/person")
// Один сервлет разделяет чтение и создание по методу HTTP.
public class PersonServlet extends HttpServlet {
    // При переходе по ссылке контейнер вызывает переопределённый doGet.
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Заполняем атрибуты и передаём тот же запрос в person.jsp, поэтому списки доступны странице.
        try { ControllerSupport.loadPersons(request); request.getRequestDispatcher("/views/person.jsp").forward(request, response); }
        // Оборачиваем ошибку DAO с сохранением причины.
        catch (DAOException e) { throw new ServletException(e); }
    }
    // При отправке формы методом POST контейнер вызывает doPost.
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Задаём кодировку тела формы до первого чтения параметров.
        request.setCharacterEncoding("UTF-8");
        // В этом блоке возможны ошибки преобразования и записи.
        try {
            // Имена параметров совпадают с name в JSP. Код выбранной должности переводим в Long.
            Person p = new Person(request.getParameter("firstname"), request.getParameter("lastname"), request.getParameter("phone"), request.getParameter("email"), Long.valueOf(request.getParameter("roleid")));
            // DAO выполняет INSERT, сгенерированный ключ здесь не нужен.
            new PersonDbDAO().insert(p);
        // Передаём контейнеру ошибку SQL или неверного числового параметра.
        } catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        // Браузер заново запрашивает список сотрудников с учётом пути приложения.
        response.sendRedirect(request.getContextPath() + "/person");
    }
}
