CREATE TABLE IF NOT EXISTS roles (
    id BIGSERIAL PRIMARY KEY,
    rolename VARCHAR(60) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS persons (
    id BIGSERIAL PRIMARY KEY,
    roleid BIGINT NOT NULL REFERENCES roles(id) ON DELETE RESTRICT,
    firstname VARCHAR(60) NOT NULL,
    lastname VARCHAR(60) NOT NULL,
    phone VARCHAR(30),
    email VARCHAR(120)
);

INSERT INTO roles (rolename) VALUES ('Директор'), ('Разработчик'), ('Аналитик') ON CONFLICT (rolename) DO NOTHING;
