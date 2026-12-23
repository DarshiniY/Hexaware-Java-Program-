-- TASK 4: INSERT, UPDATE, DELETE AND SELECT

USE bank_branch_accounts;


-- STEP 1: INSERT CUSTOMERS
INSERT INTO customers (customer_name, address) VALUES
('Arun', 'Chennai'),
('Bala', 'Coimbatore'),
('Charan', 'Madurai'),
('Divya', 'Salem'),
('Ezhil', 'Trichy'),
('Farah', 'Chennai'),
('Gokul', 'Erode'),
('Hari', 'Bangalore'),
('Isha', 'Hyderabad'),
('Jaya', 'Mumbai');


-- STEP 2: INSERT RELATIONSHIP MANAGERS
INSERT INTO relationship_managers (manager_name) VALUES
('Priya'),
('Kumar'),
('Ravi'),
('Meena'),
('Suresh');


-- STEP 3: INSERT BRANCHES
INSERT INTO branches (branch_name, branch_address, manager_id) VALUES
('Chennai Main', 'Anna Salai, Chennai', 1),
('Coimbatore Branch', 'Gandhipuram, Coimbatore', 2),
('Madurai Branch', 'KK Nagar, Madurai', 3),
('Salem Branch', 'Fairlands, Salem', 4),
('Trichy Branch', 'Thillai Nagar, Trichy', 5);


-- STEP 4: INSERT ACCOUNTS
INSERT INTO accounts
(account_number, account_type, balance, opened_date, customer_id, branch_id)
VALUES
('ACC1001', 'Savings', 25000.00, '2026-10-05', 1, 1),
('ACC1002', 'Current', 50000.00, '2026-10-15', 2, 2),
('ACC1003', 'Savings', 15000.00, '2026-11-01', 1, 1),
('ACC1004', 'Salary', 35000.00, '2026-11-10', 3, 3),
('ACC1005', 'Fixed Deposit', 100000.00, '2026-11-20', 4, 4),
('ACC1006', 'Savings', 45000.00, '2026-12-01', 5, 5),
('ACC1007', 'Current', 60000.00, '2026-12-05', 6, 1),
('ACC1008', 'Salary', 12000.00, '2026-12-10', 7, 2),
('ACC1009', 'Savings', 80000.00, '2026-08-15', 8, 3),
('ACC1010', 'Fixed Deposit', 75000.00, '2026-09-10', 9, 4);


-- STEP 5: DISPLAY ALL INSERTED RECORDS
SELECT * FROM customers;
SELECT * FROM relationship_managers;
SELECT * FROM branches;
SELECT * FROM accounts;


-- STEP 6: UPDATE ACCOUNT BALANCE
SELECT * FROM accounts
WHERE account_number = 'ACC1001';

UPDATE accounts
SET balance = 30000.00
WHERE account_number = 'ACC1001';

SELECT * FROM accounts
WHERE account_number = 'ACC1001';


-- STEP 7: DELETE AN ACCOUNT
SELECT * FROM accounts
WHERE account_number = 'ACC1010';

DELETE FROM accounts
WHERE account_number = 'ACC1010';

SELECT * FROM accounts
WHERE account_number = 'ACC1010';


-- STEP 8: AND OPERATOR
SELECT * FROM accounts
WHERE opened_date BETWEEN '2026-10-01' AND '2026-12-31'
AND balance > 20000;


-- STEP 9: OR OPERATOR
SELECT * FROM accounts
WHERE account_type = 'Savings'
OR account_type = 'Current';


-- STEP 10: IN OPERATOR
SELECT * FROM accounts
WHERE account_type IN ('Savings', 'Salary');


-- STEP 11: BETWEEN OPERATOR
SELECT * FROM accounts
WHERE balance BETWEEN 20000 AND 60000;


-- STEP 12: LIKE OPERATOR
SELECT * FROM accounts
WHERE account_number LIKE 'ACC10%';


-- STEP 13: COMBINED QUERY

SELECT
    account_number,
    account_type,
    balance,
    opened_date
FROM accounts
WHERE opened_date BETWEEN '2026-10-01' AND '2026-12-31'
AND balance > 20000
AND account_type IN ('Savings', 'Current', 'Salary', 'Fixed Deposit')
AND account_number LIKE 'ACC10%'
ORDER BY opened_date;
