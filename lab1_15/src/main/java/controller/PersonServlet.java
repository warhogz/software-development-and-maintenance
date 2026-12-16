package controller;

import dao.PersonDbDAO;
import domain.Person;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Список сотрудников и создание новой записи. */
@WebServlet("/person")
public class PersonServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try { ControllerSupport.loadPersons(request); request.getRequestDispatcher("/views/person.jsp").forward(request, response); }
        catch (DAOException e) { throw new ServletException(e); }
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            Person p = new Person(request.getParameter("firstname"), request.getParameter("lastname"), request.getParameter("phone"), request.getParameter("email"), Long.valueOf(request.getParameter("roleid")));
            new PersonDbDAO().insert(p);
        } catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        response.sendRedirect(request.getContextPath() + "/person");
    }
}
