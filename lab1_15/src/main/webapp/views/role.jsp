<%-- UTF-8 сохраняет кириллицу, префикс c подключает основные теги JSTL. --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Подключаем общий стиль по пути приложения. --%>
<!DOCTYPE html><html lang="ru"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Должности</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<%-- Список roles поступает из loadRoles через атрибут запроса. --%>
<%--
    Вставляем общий заголовок.
--%><jsp:include page="header.jsp"/><main class="layout"><section class="panel wide"><h1>Список должностей</h1><table><thead><tr><th>Код</th><th>Должность</th><th></th><th></th></tr></thead><tbody><%--
    На каждом шаге var обозначает текущий объект из items.
--%><c:forEach var="role" items="${roles}"><tr><td>${role.id}</td><td>${role.namerole}</td><%--
    Передаём ключ текущей строки в форму изменения.
--%><td><a class="action" href="${pageContext.request.contextPath}/editrole?id=${role.id}">Изменить</a></td><%--
    Если confirm вернёт false, браузер отменит переход по ссылке.
--%><td><a class="action danger" onclick="return confirm('Удалить должность ${role.namerole}?')" href="${pageContext.request.contextPath}/deleterole?id=${role.id}">Удалить</a></td></tr></c:forEach></tbody></table></section>
<%-- Поле namerole читает RoleServlet в doPost. --%>
<section class="panel form"><h2>Новая должность</h2><form method="post" action="${pageContext.request.contextPath}/role"><label>Наименование<input name="namerole" required maxlength="60"></label><%--
    Кнопка отправляет форму методом POST.
--%><button type="submit">Добавить</button></form></section></main><%--
    Добавляем общий подвал.
--%><jsp:include page="footer.jsp"/></body></html>
