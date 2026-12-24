-- Task 4 --
-- Example 1: Using WHERE
SELECT
    customer_id,
    order_id,
    order_date
FROM orders
WHERE customer_id = 1;

-- Example 2: Using HAVING
SELECT
    c.customer_id,
    c.customer_name,
    COUNT(o.order_id) AS total_orders
FROM customers c
INNER JOIN orders o
    ON c.customer_id = o.customer_id
GROUP BY
    c.customer_id,
    c.customer_name
HAVING COUNT(o.order_id) > 3;

-- Example 3: WHERE and HAVING Together
SELECT
    c.customer_id,
    c.customer_name,
    COUNT(o.order_id) AS total_orders
FROM customers c
INNER JOIN orders o
    ON c.customer_id = o.customer_id
WHERE
    o.order_date >= '2025-01-01'
    AND o.order_date < '2025-02-01'
GROUP BY
    c.customer_id,
    c.customer_name
HAVING COUNT(o.order_id) > 1;
