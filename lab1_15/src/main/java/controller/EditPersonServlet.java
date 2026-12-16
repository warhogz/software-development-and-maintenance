package controller;

import dao.PersonDbDAO;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/editperson")
public class EditPersonServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try { ControllerSupport.loadPersons(request); request.setAttribute("personEdit", new PersonDbDAO().findById(ControllerSupport.id(request))); request.getRequestDispatcher("/views/editperson.jsp").forward(request, response); }
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try { new PersonDbDAO().update(new domain.Person(ControllerSupport.id(request), request.getParameter("firstname"), request.getParameter("lastname"), request.getParameter("phone"), request.getParameter("email"), Long.valueOf(request.getParameter("roleid")))); }
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        response.sendRedirect(request.getContextPath() + "/person");
    }
}
