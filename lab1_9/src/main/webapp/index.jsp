<%-- pageEncoding задаёт кодировку JSP, contentType описывает ответ браузеру. --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Включаем стандартный режим HTML5. --%>
<!DOCTYPE html>
<%-- Указываем русский язык для программ чтения с экрана. --%>
<html lang="ru">
<%-- В head размещаем настройки документа. --%>
<head>
  <%-- Задаём кодировку для отображения кириллицы. --%>
  <meta charset="UTF-8">
  <%-- На телефоне подстраиваем ширину страницы под экран. --%>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <%-- Текст вкладки браузера. --%>
  <title>Учёт сотрудников</title>
  <%-- Подключаем сетку и стили Bootstrap. --%>
  <link rel="stylesheet" href="css/bootstrap.min.css">
  <%-- Загружаем свои стили последними для приоритета при равной специфичности. --%>
  <link rel="stylesheet" href="css/style.css">
</head>
<%-- Располагаем блоки вертикально на всю высоту окна. --%>
<body class="d-flex flex-column min-vh-100">
  <%-- Сервер выполняет header.jsp и вставляет результат в ответ. --%>
  <jsp:include page="/views/header.jsp" />
  <%-- Основной блок занимает свободное место между шапкой и подвалом. --%>
  <main class="container py-5 flex-grow-1">
    <%-- Центрируем вводный блок и добавляем отступ снизу. --%>
    <section class="text-center mb-4">
      <%-- Оформляем главный заголовок средствами Bootstrap. --%>
      <h1 class="display-6">Главное меню</h1>
      <%-- Выделяем подсказку размером шрифта и приглушённым цветом. --%>
      <p class="lead text-muted">Выберите раздел для работы с данными сотрудников.</p>
    </section>
    <%-- Центрируем колонки и задаём интервал между карточками. --%>
    <div class="row justify-content-center g-4">
      <%-- Начиная с md карточка занимает 5 из 12 колонок, ссылка ведёт на фрагмент страницы. --%>
      <div class="col-md-5"><a class="menu-card card h-100 text-decoration-none" href="#employees"><div class="card-body"><h2 class="h4">Сотрудники</h2><p class="mb-0">Просмотр и ведение списка сотрудников.</p></div></a></div>
      <%-- Вторая карточка меняет фрагмент URL на #departments. --%>
      <div class="col-md-5"><a class="menu-card card h-100 text-decoration-none" href="#departments"><div class="card-body"><h2 class="h4">Отделы</h2><p class="mb-0">Работа со структурой подразделений.</p></div></a></div>
    </div>
    <%-- Выделяем сообщение цветом и задаём роль для вспомогательных технологий. --%>
    <div class="alert alert-primary mt-5 text-center" role="alert">Интерфейс создан с применением Bootstrap и jQuery.</div>
  </main>
  <%-- Подключаем общий подвал при обработке запроса. --%>
  <jsp:include page="/views/footer.jsp" />
  <%-- Загружаем jQuery до первого вызова $. --%>
  <script src="js/jquery-3.6.4.js"></script>
  <%-- Подключаем сценарии Bootstrap вместе с Popper. --%>
  <script src="js/bootstrap.bundle.min.js"></script>
  <%-- После готовности DOM добавляем тень при входе мыши и снимаем при выходе. this указывает на текущую карточку. --%>
  <script>$(function () { $('.menu-card').on('mouseenter', function () { $(this).addClass('shadow'); }).on('mouseleave', function () { $(this).removeClass('shadow'); }); });</script>
</body>
</html>
