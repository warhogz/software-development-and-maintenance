# Лабораторная работа 1.12

Этап создания JSP-представлений для сотрудников и должностей. Итоговая реализация представлений находится в модуле `lab1_15/src/main/webapp/views` и содержит страницы `role.jsp` и `person.jsp`.

## Как проследить выполнение по коду

[PersonServlet](../lab1_15/src/main/java/controller/PersonServlet.java) вызывает `forward`, поэтому [person.jsp](../lab1_15/src/main/webapp/views/person.jsp) получает список в том же запросе. `c:forEach` выводит строку для каждого сотрудника. Аналогичный цикл есть в [role.jsp](../lab1_15/src/main/webapp/views/role.jsp).
