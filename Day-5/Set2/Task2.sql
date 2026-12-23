
-- Task 1-- 
CREATE DATABASE bank_branch_accounts;
USE bank_branch_accounts;

-- 1. Create Customers table
CREATE TABLE customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL
) ENGINE = InnoDB;

-- 2. Create Relationship Managers table
CREATE TABLE relationship_managers (
    manager_id INT AUTO_INCREMENT PRIMARY KEY,
    manager_name VARCHAR(100) NOT NULL
) ENGINE = InnoDB;

-- 3. Create Branches table
CREATE TABLE branches (
    branch_id INT AUTO_INCREMENT PRIMARY KEY,
    branch_name VARCHAR(100) NOT NULL,
    branch_address VARCHAR(200) NOT NULL,
    manager_id INT NOT NULL,

    CONSTRAINT fk_branch_manager
    FOREIGN KEY (manager_id)
    REFERENCES relationship_managers(manager_id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
) ENGINE = InnoDB;

-- 4. Create Accounts table
CREATE TABLE accounts (
    account_id INT AUTO_INCREMENT PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL UNIQUE,
    account_type VARCHAR(20) NOT NULL,
    balance DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    opened_date DATE NOT NULL,
    customer_id INT NOT NULL,
    branch_id INT NOT NULL,

    CONSTRAINT chk_account_type
    CHECK (account_type IN ('Savings', 'Current', 'Salary', 'Fixed Deposit')),

    CONSTRAINT chk_balance
    CHECK (balance >= 0),

    CONSTRAINT fk_account_customer
    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,

    CONSTRAINT fk_account_branch
    FOREIGN KEY (branch_id)
    REFERENCES branches(branch_id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
) ENGINE = InnoDB;

USE bank_branch_accounts;

SHOW TABLES;

DESC customers;
DESC relationship_managers;
DESC branches;
DESC accounts;


