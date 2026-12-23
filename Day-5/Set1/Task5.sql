-- Task 5
-- 1. Verify all four tables 

SELECT
    TABLE_NAME,
    ENGINE
FROM information_schema.TABLES
WHERE TABLE_SCHEMA = 'retail_inventory'
  AND TABLE_TYPE = 'BASE TABLE';
  
-- 2: Verify records

SELECT 'Suppliers' AS table_name, COUNT(*) AS total_records
FROM suppliers
UNION ALL
SELECT 'Categories', COUNT(*) FROM categories
UNION ALL
SELECT 'Warehouses', COUNT(*) FROM warehouses
UNION ALL
SELECT 'Products', COUNT(*) FROM products;

-- 3: Verify foreign keys

SELECT
    TABLE_NAME,
    CONSTRAINT_NAME,
    REFERENCED_TABLE_NAME
FROM information_schema.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'retail_inventory'
  AND REFERENCED_TABLE_NAME IS NOT NULL;
  
-- 4: Verify constraints

SHOW CREATE TABLE products;
