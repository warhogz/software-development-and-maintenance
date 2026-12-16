package controller;

import dao.PersonDbDAO;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deleteperson")
public class DeletePersonServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try { new PersonDbDAO().delete(ControllerSupport.id(request)); }
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        response.sendRedirect(request.getContextPath() + "/person");
    }
}
