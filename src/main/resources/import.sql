-- Create the users table
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    age INTEGER
);


-- Insert sample users
INSERT INTO users (id, name, age) VALUES (1, 'John Doe', 30);
INSERT INTO users (id, name, age) VALUES (2, 'Jane Smith', 25);
INSERT INTO users (id, name, age) VALUES (3, 'Bob Johnson', 35);
INSERT INTO users (id, name, age) VALUES (4, 'Alice Williams', 28);
INSERT INTO users (id, name, age) VALUES (5, 'Charlie Brown', 40);