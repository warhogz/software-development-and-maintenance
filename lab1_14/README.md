# Лабораторная работа 1.14

Этап добавления записей о должностях и сотрудниках. Реализация POST-обработчиков находится в `lab1_15/src/main/java/controller`.

## Как проследить выполнение по коду

В [форме](../lab1_15/src/main/webapp/views/role.jsp) поле называется `namerole`. [RoleServlet](../lab1_15/src/main/java/controller/RoleServlet.java) читает его в `doPost` и вызывает `insert` в [RoleDbDAO](../lab1_15/src/main/java/dao/RoleDbDAO.java). После перенаправления обновление страницы повторяет GET списка без повторной вставки.
