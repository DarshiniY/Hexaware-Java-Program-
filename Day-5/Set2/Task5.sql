-- TASK 5: ALTER TABLE OPERATIONS

USE bank_branch_accounts;


-- STEP 1: ADD KYC_STATUS COLUMN

ALTER TABLE accounts
ADD COLUMN kyc_status VARCHAR(20) NOT NULL DEFAULT 'Pending';

-- Verify the new column
DESC accounts;

SELECT * FROM accounts;


-- STEP 2: UPDATE KYC STATUS

UPDATE accounts
SET kyc_status = 'Verified'
WHERE account_number IN ('ACC1001', 'ACC1002', 'ACC1003');

-- Verify updated KYC status
SELECT account_number, kyc_status
FROM accounts;


-- STEP 3: RENAME A TABLE

RENAME TABLE relationship_managers TO bank_managers;

-- Verify renamed table
SHOW TABLES;

SELECT * FROM bank_managers;


-- STEP 4: DROP A CONSTRAINT

ALTER TABLE accounts
DROP CHECK chk_account_type;

SHOW CREATE TABLE accounts;


-- STEP 5: VERIFY ALL CHANGES
DESC accounts;

-- Check KYC status
SELECT account_number, kyc_status
FROM accounts;

-- Check renamed table
SHOW TABLES;

-- Check accounts table definition
SHOW CREATE TABLE accounts;
