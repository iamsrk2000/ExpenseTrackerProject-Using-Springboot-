-- Sample users
INSERT INTO users (username, password) VALUES ('john', 'password123');
INSERT INTO users (username, password) VALUES ('alice', 'alicepass');

-- Sample expenses
INSERT INTO expenses (user_id, title, amount, category, expense_date) 
VALUES (1, 'Groceries', 1200.50, 'Food', '2025-08-01');

INSERT INTO expenses (user_id, title, amount, category, expense_date) 
VALUES (1, 'Transport', 500.00, 'Travel', '2025-08-05');

INSERT INTO expenses (user_id, title, amount, category, expense_date) 
VALUES (2, 'Electronics', 2500.00, 'Gadgets', '2025-08-10');
