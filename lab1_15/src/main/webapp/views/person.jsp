<%-- UTF-8 сохраняет кириллицу, префикс c подключает основные теги JSTL. --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Путь к CSS строим от корня приложения. --%>
<!DOCTYPE html><html lang="ru"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Сотрудники</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<%-- Список persons приходит из ControllerSupport, свойство roleName вызывает getRoleName(). --%>
<%--
    Вставляем общий заголовок.
--%><jsp:include page="header.jsp"/><main class="layout"><section class="panel wide"><h1>Список сотрудников</h1><table><thead><tr><th>Код</th><th>Фамилия</th><th>Имя</th><th>Должность</th><th>Телефон</th><th>Почта</th><th></th><th></th></tr></thead><tbody><%--
    На каждом шаге var обозначает текущий объект из items.
--%><c:forEach var="person" items="${persons}"><tr><td>${person.id}</td><td>${person.lastName}</td><td>${person.firstName}</td><td>${person.roleName}</td><td>${person.phone}</td><td>${person.email}</td><%--
    Передаём ключ текущей строки в форму изменения.
--%><td><a class="action" href="${pageContext.request.contextPath}/editperson?id=${person.id}">Изменить</a></td><%--
    Если confirm вернёт false, браузер отменит переход по ссылке.
--%><td><a class="action danger" onclick="return confirm('Удалить сотрудника ${person.lastName} ${person.firstName}?')" href="${pageContext.request.contextPath}/deleteperson?id=${person.id}">Удалить</a></td></tr></c:forEach></tbody></table></section>
<%-- POST отправляет поля в PersonServlet, имена полей совпадают с параметрами запроса. --%>
<section class="panel form"><h2>Новый сотрудник</h2><form method="post" action="${pageContext.request.contextPath}/person"><%--
    required включает проверку заполнения в браузере.
--%><label>Фамилия<input name="lastname" required maxlength="60"></label><label>Имя<input name="firstname" required maxlength="60"></label><%--
    Выбранное значение поступит в параметр roleid.
--%><label>Должность<select name="roleid" required><%--
    На каждом шаге var обозначает текущий объект из items.
--%><c:forEach var="role" items="${roles}"><%--
    Показываем название, отправляем числовой код.
--%><option value="${role.id}">${role.namerole}</option></c:forEach></select></label><label>Телефон<input name="phone" maxlength="30"></label><%--
    Браузер проверяет формат введённого адреса.
--%><label>Почта<input type="email" name="email" maxlength="120"></label><%--
    Кнопка отправляет форму методом POST.
--%><button type="submit">Добавить</button></form></section></main><%--
    Добавляем общий подвал.
--%><jsp:include page="footer.jsp"/></body></html>
