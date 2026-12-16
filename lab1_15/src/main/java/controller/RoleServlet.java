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

/** Список должностей и создание новой должности. */
@WebServlet("/role")
public class RoleServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try { ControllerSupport.loadRoles(request); request.getRequestDispatcher("/views/role.jsp").forward(request, response); }
        catch (DAOException e) { throw new ServletException(e); }
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); String name = request.getParameter("namerole");
        if (name != null && !name.isBlank()) try { new RoleDbDAO().insert(new Role(name.trim())); } catch (DAOException e) { throw new ServletException(e); }
        response.sendRedirect(request.getContextPath() + "/role");
    }
}
