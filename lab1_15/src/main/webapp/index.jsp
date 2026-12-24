<%-- Указываем кодировку файла и HTML-ответа. --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Настраиваем мобильную ширину и подключаем стили. --%>
<!DOCTYPE html><html lang="ru"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Управление персоналом</title><link rel="stylesheet" href="css/style.css"></head>
<%-- Главное меню открывает списки через маршруты сервлетов. --%>
<body><jsp:include page="/views/header.jsp"/><main class="home"><h1>Управление персоналом</h1><p>JavaEE-приложение для работы с PostgreSQL.</p><div class="cards"><a href="${pageContext.request.contextPath}/person">Сотрудники</a><a href="${pageContext.request.contextPath}/role">Должности</a></div></main><jsp:include page="/views/footer.jsp"/></body></html>
