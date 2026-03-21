CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255),
    password VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS roles (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS user_role (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS note (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255),
    content TEXT,
    created_at TIMESTAMP,
    is_public BOOLEAN NOT NULL DEFAULT false,
    author_id BIGINT,
    FOREIGN KEY (author_id) REFERENCES users(id) ON DELETE CASCADE
    );

INSERT INTO roles (name) VALUES
                             ('ROLE_USER'),
                             ('ROLE_ADMIN');

INSERT INTO users(name, password) VALUES ('admin', '$2a$12$/Cubt3.LRX/wNn2X4XGF6OowUPvTH64zVNoyimVHU1jzx1jVYDKp2');

INSERT INTO user_role(user_id, role_id) VALUES (1, 2);