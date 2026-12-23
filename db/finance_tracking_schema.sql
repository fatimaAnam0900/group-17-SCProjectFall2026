-- =====================================================================
-- Finance Tracking System (Group 17) - MySQL database script
-- Tables follow the Week 8 classes: User, Category, Transaction, SavingsGoal
-- Run this whole file once in MySQL Workbench (or the mysql command line).
-- =====================================================================

DROP DATABASE IF EXISTS finance_tracking;
CREATE DATABASE finance_tracking;
USE finance_tracking;

-- ---------------------------------------------------------------------
-- users  (class User: id, username, email, password)
-- ---------------------------------------------------------------------
CREATE TABLE users (
    user_id   INT AUTO_INCREMENT PRIMARY KEY,
    username  VARCHAR(50)  NOT NULL UNIQUE,
    email     VARCHAR(100) NOT NULL UNIQUE,
    password  VARCHAR(100) NOT NULL
);

-- ---------------------------------------------------------------------
-- categories  (class Category: categoryId, userId, name, type)
-- UC-4 Add Category writes here.
-- Each user has their own categories; a user cannot have two categories
-- with the same name and type (this is the duplicate check for UC-4).
-- ---------------------------------------------------------------------
CREATE TABLE categories (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id     INT          NOT NULL,
    name        VARCHAR(50)  NOT NULL,
    type        VARCHAR(10)  NOT NULL,
    CONSTRAINT fk_category_user
        FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE,
    CONSTRAINT chk_category_type
        CHECK (type IN ('Income', 'Expense')),
    CONSTRAINT uq_category_per_user
        UNIQUE (user_id, name, type)
);

-- ---------------------------------------------------------------------
-- transactions  (class Transaction: transactionId, userId, categoryId,
--                transactionType, amount, date, description)
-- UC-2 Add Transaction writes here.
-- ---------------------------------------------------------------------
CREATE TABLE transactions (
    transaction_id   INT AUTO_INCREMENT PRIMARY KEY,
    user_id          INT           NOT NULL,
    category_id      INT           NOT NULL,
    transaction_type VARCHAR(10)   NOT NULL,
    amount           DECIMAL(12,2) NOT NULL,
    transaction_date DATE          NOT NULL,
    description      VARCHAR(255),
    CONSTRAINT fk_transaction_user
        FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_transaction_category
        FOREIGN KEY (category_id) REFERENCES categories(category_id),
    CONSTRAINT chk_transaction_type
        CHECK (transaction_type IN ('Income', 'Expense')),
    CONSTRAINT chk_transaction_amount
        CHECK (amount > 0)
);

-- ---------------------------------------------------------------------
-- savings_goals  (class SavingsGoal: goalId, userId, goalName,
--                 targetAmount, targetDate, savedAmount, progress)
-- UC-5 Add Savings Goal writes here.
-- progress is NOT stored: it is calculated (saved / target * 100),
-- so it can never go out of date.
-- ---------------------------------------------------------------------
CREATE TABLE savings_goals (
    goal_id       INT AUTO_INCREMENT PRIMARY KEY,
    user_id       INT           NOT NULL,
    goal_name     VARCHAR(50)   NOT NULL,
    target_amount DECIMAL(12,2) NOT NULL,
    target_date   DATE          NOT NULL,
    saved_amount  DECIMAL(12,2) NOT NULL DEFAULT 0,
    CONSTRAINT fk_goal_user
        FOREIGN KEY (user_id) REFERENCES users(user_id)
        ON DELETE CASCADE,
    CONSTRAINT chk_goal_target
        CHECK (target_amount > 0),
    CONSTRAINT chk_goal_saved
        CHECK (saved_amount >= 0 AND saved_amount <= target_amount)
);

-- =====================================================================
-- Sample data for testing
-- =====================================================================
INSERT INTO users (username, email, password)
VALUES ('fatima', 'fatima@example.com', 'test123');

INSERT INTO categories (user_id, name, type) VALUES
    (1, 'Food',      'Expense'),
    (1, 'Bills',     'Expense'),
    (1, 'Rent',      'Expense'),
    (1, 'Transport', 'Expense'),
    (1, 'Salary',    'Income'),
    (1, 'Other',     'Expense');

INSERT INTO transactions
    (user_id, category_id, transaction_type, amount, transaction_date, description)
VALUES
    (1, 5, 'Income',  50000.00, '2026-11-01', 'November salary'),
    (1, 1, 'Expense',  1500.00, '2026-11-10', 'Groceries');

INSERT INTO savings_goals
    (user_id, goal_name, target_amount, target_date, saved_amount)
VALUES
    (1, 'Laptop', 50000.00, '2027-06-30', 10000.00);

-- =====================================================================
-- Test queries (run these to check the tables work)
-- =====================================================================

-- 1) Transactions with their category name (join)
SELECT t.transaction_id, t.transaction_type, t.amount,
       c.name AS category, t.transaction_date
FROM transactions t
JOIN categories c ON t.category_id = c.category_id
WHERE t.user_id = 1;

-- 2) Savings goals with calculated progress
SELECT goal_name, target_amount, saved_amount,
       ROUND(saved_amount / target_amount * 100, 2) AS progress_percent
FROM savings_goals
WHERE user_id = 1;

-- 3) Categories to fill the drop-down in the Add Transaction screen
SELECT category_id, name FROM categories WHERE user_id = 1 ORDER BY name;
