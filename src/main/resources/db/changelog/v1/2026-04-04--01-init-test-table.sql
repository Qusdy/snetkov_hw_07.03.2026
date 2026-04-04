CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       role VARCHAR(20) DEFAULT 'USER',
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE plants (
                        id SERIAL PRIMARY KEY,
                        name VARCHAR(100) UNIQUE NOT NULL,
                        category VARCHAR(50) NOT NULL,
                        danger_level INTEGER CHECK (danger_level BETWEEN 1 AND 5),
                        description TEXT NOT NULL,
                        safety_info TEXT NOT NULL,
                        image_url VARCHAR(300),
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE comments (
                          id SERIAL PRIMARY KEY,
                          user_id INTEGER REFERENCES users(id),
                          plant_id INTEGER REFERENCES plants(id),
                          text VARCHAR(500),
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE tags (
                      id SERIAL PRIMARY KEY,
                      name VARCHAR(50) UNIQUE NOT NULL,
                      color VARCHAR(10)
);

CREATE TABLE plant_tags (
                            plant_id INTEGER NOT NULL REFERENCES plants(id),
                            tag_id INTEGER NOT NULL REFERENCES tags(id),
                            PRIMARY KEY (plant_id, tag_id)
);