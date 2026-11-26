package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** Сервлет - шаблон для работы со списком сотрудников. */
@WebServlet("/PersonsServlet")
public class PersonsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        try (PrintWriter writer = response.getWriter()) {
            writer.println("<!DOCTYPE html><html lang='ru'><head><meta charset='UTF-8'>"
                    + "<title>PersonsServlet</title></head><body>"
                    + "<h2>Привет, PersonsServlet!</h2>"
                    + "<p>Шаблон сервлета для обработки данных сотрудников создан.</p>"
                    + "</body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
