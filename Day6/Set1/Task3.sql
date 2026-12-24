-- Task 3: Insert sample NULL values
INSERT INTO payments
(order_id, payment_date, amount, payment_method)
VALUES
(4, NULL, NULL, NULL),
(13, NULL, NULL, NULL);

SELECT
    payment_id,
    order_id,
    payment_date,
    amount,
    payment_method
FROM payments
ORDER BY payment_id;

-- Example 1: COUNT(*)
SELECT
    COUNT(*) AS total_rows
FROM payments;

-- Example 2: COUNT(amount)
SELECT
    COUNT(amount) AS non_null_amounts
FROM payments;

-- Example 3: SUM(amount)
SELECT
    SUM(amount) AS total_payment_amount
FROM payments;

-- Example 4: AVG(amount)
SELECT
    AVG(amount) AS average_payment_amount
FROM payments;

-- Task 3: Combined NULL Behaviour
SELECT
    COUNT(*) AS total_rows,
    COUNT(amount) AS non_null_amounts,
    SUM(amount) AS total_amount,
    ROUND(AVG(amount), 2) AS average_amount
FROM payments;

