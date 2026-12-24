<%-- Указываем кодировку файла и HTML-ответа. --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Выводим найденную должность из roleEdit, её ключ передаём в URL. --%>
<!DOCTYPE html><html lang="ru"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Изменение должности</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body><%--
    Вставляем общий заголовок.
--%><jsp:include page="header.jsp"/><main class="single"><section class="panel form"><h1>Редактирование должности</h1><form method="post" action="${pageContext.request.contextPath}/editrole?id=${roleEdit.id}"><%--
    readonly показывает код без возможности правки в поле.
--%><label>Код<input value="${roleEdit.id}" readonly></label><label>Наименование<input name="namerole" value="${roleEdit.namerole}" required maxlength="60"></label><%--
    Кнопка отправляет форму методом POST.
--%><button type="submit">Сохранить</button><%--
    Возвращаемся к списку без отправки полей.
--%><a class="cancel" href="${pageContext.request.contextPath}/role">Отмена</a></form></section></main><%--
    Добавляем общий подвал.
--%><jsp:include page="footer.jsp"/></body></html>
