-- Users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- Expenses table
CREATE TABLE expenses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(255),
    amount DECIMAL(10,2),
    category VARCHAR(50),
    expense_date DATE,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)
);
