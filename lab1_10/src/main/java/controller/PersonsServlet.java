// В пакете controller собраны обработчики запросов браузера.
package controller;

// Ошибка ввода-вывода возможна при записи ответа клиенту.
import java.io.IOException;
// PrintWriter позволяет записывать HTML как обычный текст.
import java.io.PrintWriter;
// ServletException сообщает контейнеру об ошибке обработки запроса.
import jakarta.servlet.ServletException;
// Аннотация связывает адрес с классом без отдельной записи в web.xml.
import jakarta.servlet.annotation.WebServlet;
// Базовый класс выбирает обработчик по HTTP-методу запроса.
import jakarta.servlet.http.HttpServlet;
// Из request можно получить параметры и заголовки запроса.
import jakarta.servlet.http.HttpServletRequest;
// Через response задаём заголовки и отправляем содержимое страницы.
import jakarta.servlet.http.HttpServletResponse;

/** Сервлет - шаблон для работы со списком сотрудников. */
// Контейнер добавляет этот путь к адресу приложения, регистр букв важен.
@WebServlet("/PersonsServlet")
// Наследование от HttpServlet даёт готовый механизм обработки HTTP.
public class PersonsServlet extends HttpServlet {
    // Номер версии класса при сериализации унаследованного Serializable.
    private static final long serialVersionUID = 1L;

    // Компилятор проверяет совпадение сигнатуры с методом родительского класса.
    @Override
    // При открытии ссылки браузер отправляет GET, контейнер вызывает doGet.
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            // Ошибки сервлета и записи ответа передаём вызывающему коду.
            throws ServletException, IOException {
        // Указываем формат HTML и кодировку кириллицы до получения writer.
        response.setContentType("text/html; charset=UTF-8");
        // try с ресурсами автоматически закроет поток вывода при выходе из блока.
        try (PrintWriter writer = response.getWriter()) {
            // println отправляет одну строку HTML, собранную из нескольких частей.
            writer.println("<!DOCTYPE html><html lang='ru'><head><meta charset='UTF-8'>"
                    // Название вкладки находится в head, видимый текст начинается в body.
                    + "<title>PersonsServlet</title></head><body>"
                    // Заголовок помогает увидеть, какой сервлет ответил.
                    + "<h2>Привет, PersonsServlet!</h2>"
                    // Абзац описывает назначение шаблона, данные сотрудников пока не загружаются.
                    + "<p>Шаблон сервлета для обработки данных сотрудников создан.</p>"
                    // Завершаем разметку и вызов println.
                    + "</body></html>");
        }
    }

    // Компилятор проверяет совпадение сигнатуры с методом родительского класса.
    @Override
    // Контейнер вызывает этот метод для POST, например при отправке формы.
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            // Ошибки сервлета и записи ответа передаём вызывающему коду.
            throws ServletException, IOException {
        // Передаём те же объекты напрямую в doGet, второго HTTP-запроса нет.
        doGet(request, response);
    }
}
