-- Сначала создаём справочник, на который будут ссылаться сотрудники.
CREATE TABLE IF NOT EXISTS roles (
    -- PostgreSQL генерирует числовой ключ, PRIMARY KEY гарантирует уникальность.
    id BIGSERIAL PRIMARY KEY,
    -- Название обязательно и не должно повторяться.
    rolename VARCHAR(60) NOT NULL UNIQUE
);

-- Создаём таблицу сотрудников после справочника.
CREATE TABLE IF NOT EXISTS persons (
    -- PostgreSQL генерирует числовой ключ, PRIMARY KEY гарантирует уникальность.
    id BIGSERIAL PRIMARY KEY,
    -- Внешний ключ требует существующую должность и запрещает удаление занятой.
    roleid BIGINT NOT NULL REFERENCES roles(id) ON DELETE RESTRICT,
    -- Имя обязательно, предел совпадает с maxlength формы.
    firstname VARCHAR(60) NOT NULL,
    -- Фамилия также обязательна.
    lastname VARCHAR(60) NOT NULL,
    -- Телефон необязателен и допускает знаки форматирования.
    phone VARCHAR(30),
    -- Почта может отсутствовать.
    email VARCHAR(120)
);

-- При повторном запуске пропускаем уже существующие названия.
INSERT INTO roles (rolename) VALUES ('Директор'), ('Разработчик'), ('Аналитик') ON CONFLICT (rolename) DO NOTHING;
