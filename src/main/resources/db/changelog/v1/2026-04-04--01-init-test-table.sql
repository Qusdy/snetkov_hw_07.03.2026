CREATE TABLE IF NOT EXISTS users (
                                     id SERIAL PRIMARY KEY,
                                     name VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN DEFAULT FALSE,
    verification_code VARCHAR(255)
    );

CREATE TABLE IF NOT EXISTS roles (
                                     id SERIAL PRIMARY KEY,
                                     name VARCHAR(255) NOT NULL UNIQUE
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

-- Вставка ролей
INSERT INTO roles (name) VALUES
                             ('ROLE_USER'),
                             ('ROLE_ADMIN')
    ON CONFLICT (name) DO NOTHING;

INSERT INTO users(name, password, email, enabled) VALUES ('admin', '$2a$12$/Cubt3.LRX/wNn2X4XGF6OowUPvTH64zVNoyimVHU1jzx1jVYDKp2', '*@gmail.com', true); -- admin admin

INSERT INTO user_role(user_id, role_id) VALUES (1, 2);