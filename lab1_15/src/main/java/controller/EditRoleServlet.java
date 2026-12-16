package controller;

import dao.RoleDbDAO;
import domain.Role;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/editrole")
public class EditRoleServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try { request.setAttribute("roleEdit", new RoleDbDAO().findById(ControllerSupport.id(request))); request.getRequestDispatcher("/views/editrole.jsp").forward(request, response); }
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try { new RoleDbDAO().update(new Role(ControllerSupport.id(request), request.getParameter("namerole").trim())); }
        catch (DAOException | NumberFormatException e) { throw new ServletException(e); }
        response.sendRedirect(request.getContextPath() + "/role");
    }
}
