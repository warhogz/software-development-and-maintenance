<%-- pageEncoding задаёт кодировку JSP, contentType описывает ответ браузеру. --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Синяя панель Bootstrap со светлым текстом и тенью. --%>
<header class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm">
  <%-- Выравниваем содержимое по ширине основного блока. --%>
  <div class="container">
    <%-- Значок и название образуют ссылку на корень приложения /persons/. --%>
    <a class="navbar-brand d-flex align-items-center gap-2" href="/persons/">
      <%-- Задаём размеры и текст на случай недоступности значка. --%>
      <img src="images/persons.svg" alt="Люди" width="42" height="42">
      <%-- Название тоже входит в ссылку. --%>
      <span>Учёт сотрудников</span>
    </a>
    <%-- Номер работы расположен вне ссылки. --%>
    <span class="navbar-text text-white">Лабораторная работа 1.9</span>
  </div>
</header>
