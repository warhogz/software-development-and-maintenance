<%-- UTF-8 сохраняет кириллицу, префикс c подключает основные теги JSTL. --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Данные personEdit пришли из doGet, при сохранении id остаётся в URL. --%>
<!DOCTYPE html><html lang="ru"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Изменение сотрудника</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body><%--
    Вставляем общий заголовок.
--%><jsp:include page="header.jsp"/><main class="single"><section class="panel form"><h1>Редактирование сотрудника</h1><form method="post" action="${pageContext.request.contextPath}/editperson?id=${personEdit.id}"><%--
    readonly показывает код без возможности правки в поле.
--%><label>Код<input value="${personEdit.id}" readonly></label><%--
    required включает проверку заполнения в браузере.
--%><label>Фамилия<input name="lastname" value="${personEdit.lastName}" required maxlength="60"></label><label>Имя<input name="firstname" value="${personEdit.firstName}" required maxlength="60"></label><%--
    Выбранное значение поступит в параметр roleid.
--%><label>Должность<select name="roleid" required><%--
    На каждом шаге var обозначает текущий объект из items.
--%><c:forEach var="role" items="${roles}"><%--
    selected отмечает текущую должность при совпадении кодов.
--%><option value="${role.id}" ${role.id == personEdit.idRole ? 'selected' : ''}>${role.namerole}</option></c:forEach></select></label><label>Телефон<input name="phone" value="${personEdit.phone}" maxlength="30"></label><%--
    Браузер проверяет формат введённого адреса.
--%><label>Почта<input type="email" name="email" value="${personEdit.email}" maxlength="120"></label><%--
    Кнопка отправляет форму методом POST.
--%><button type="submit">Сохранить</button><%--
    Возвращаемся к списку без отправки полей.
--%><a class="cancel" href="${pageContext.request.contextPath}/person">Отмена</a></form></section></main><%--
    Добавляем общий подвал.
--%><jsp:include page="footer.jsp"/></body></html>
