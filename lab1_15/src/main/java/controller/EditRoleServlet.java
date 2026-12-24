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

// Адрес формы изменения должности.
@WebServlet("/editrole")
// GET открывает форму, POST сохраняет новое название.
public class EditRoleServlet extends HttpServlet {
    // При переходе по ссылке контейнер вызывает переопределённый doGet.
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Передаём найденную должность в roleEdit. При forward адрес в браузере сохраняется.
        try { request.setAttribute("roleEdit", new RoleDbDAO().findById(ControllerSupport.id(request))); request.getRequestDispatcher("/views/editrole.jsp").forward(request, response); }
        // Сохраняем причину ошибки базы или преобразования числа внутри ServletException.
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
    }
    // При отправке формы методом POST контейнер вызывает doPost.
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Задаём кодировку тела формы до первого чтения параметров.
        request.setCharacterEncoding("UTF-8");
        // Создаём Role с прежним кодом и новым названием без пробелов по краям.
        try { new RoleDbDAO().update(new Role(ControllerSupport.id(request), request.getParameter("namerole").trim())); }
        // Сохраняем причину ошибки базы или преобразования числа внутри ServletException.
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        // После перенаправления браузер получает свежий список должностей.
        response.sendRedirect(request.getContextPath() + "/role");
    }
}
