# Лабораторная работа 1.13

Этап подключения JavaEE-приложения к PostgreSQL. Реализация `ConnectionProperty`, JDBC DAO и SQL-скрипт находятся в модуле `lab1_15`.

## Как проследить выполнение по коду

[ConnectionProperty](../lab1_15/src/main/java/dao/ConnectionProperty.java) читает настройки. [AbstractDbDAO](../lab1_15/src/main/java/dao/AbstractDbDAO.java) открывает соединение. В [PersonDbDAO](../lab1_15/src/main/java/dao/PersonDbDAO.java) метод `findAll` читает строки, а `map` превращает каждую в объект. Связь таблиц задана в [схеме SQL](../lab1_15/src/main/resources/sql/schema-postgresql.sql).
