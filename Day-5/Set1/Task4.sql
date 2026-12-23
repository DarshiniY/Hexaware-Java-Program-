-- Task 4 – Modify and Delete Records-- 

-- Correct a supplier phone number using UPDATE
-- A. Display the original record--
  
SELECT *
FROM suppliers
WHERE supplier_id = 1;

-- B. Update the phone number-- 

UPDATE suppliers
SET supplier_phone = '9123456780'
WHERE supplier_id = 1;

-- C. Display the updated record--

SELECT *
FROM suppliers
WHERE supplier_id = 1; 

-- Remove a discontinued product using DELETE

-- A. Display the product before deletion
SELECT *
FROM products
WHERE sku = 'P110';

-- B. Delete the discontinued product

DELETE FROM products
WHERE sku = 'P110';

-- C. Display the product after deletion

SELECT *
FROM products
WHERE sku = 'P110';
