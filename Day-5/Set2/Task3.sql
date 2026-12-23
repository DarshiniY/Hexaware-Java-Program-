-- STEP 3: DELETE operation
DELETE FROM test_accounts
WHERE id = 2;

SELECT * FROM test_accounts;

-- Check AUTO_INCREMENT after DELETE
INSERT INTO test_accounts (customer_name, balance)
VALUES ('Divya', 35000.00);

SELECT * FROM test_accounts;


-- STEP 4: DELETE rollback demonstration
START TRANSACTION;

DELETE FROM test_accounts
WHERE id = 1;

SELECT * FROM test_accounts;

ROLLBACK;

SELECT * FROM test_accounts;


-- STEP 5: TRUNCATE operation
TRUNCATE TABLE test_accounts;

SELECT * FROM test_accounts;

-- Check AUTO_INCREMENT after TRUNCATE
INSERT INTO test_accounts (customer_name, balance)
VALUES ('Ezhil', 40000.00);

SELECT * FROM test_accounts;


-- STEP 6: DROP operation
DROP TABLE test_accounts;

-- Verify table is dropped
SHOW TABLES;
