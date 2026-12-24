
-- Task 1
USE telecom_billing_db;

-- Query 1 – Total Call Minutes per Plan
SELECT
    pl.plan_id,
    pl.plan_name,
    SUM(cr.call_minutes) AS total_call_minutes,
    COUNT(DISTINCT s.subscriber_id) AS total_subscribers
FROM plans pl
INNER JOIN subscriptions sub
    ON pl.plan_id = sub.plan_id
INNER JOIN subscribers s
    ON sub.subscriber_id = s.subscriber_id
INNER JOIN call_records cr
    ON s.subscriber_id = cr.subscriber_id
WHERE sub.subscription_status = 'Active'
GROUP BY pl.plan_id, pl.plan_name
ORDER BY total_call_minutes DESC;

-- Query 2 – Subscribers Exceeding Their Data Limit
SELECT
    s.subscriber_id,
    s.subscriber_name,
    s.phone_number,
    pl.plan_name,
    pl.data_limit_mb,
    SUM(cr.data_used_mb) AS total_data_used_mb,
    ROUND(
        SUM(cr.data_used_mb) - pl.data_limit_mb,
        2
    ) AS excess_data_mb
FROM subscribers s
INNER JOIN subscriptions sub
    ON s.subscriber_id = sub.subscriber_id
INNER JOIN plans pl
    ON sub.plan_id = pl.plan_id
INNER JOIN call_records cr
    ON s.subscriber_id = cr.subscriber_id
WHERE sub.subscription_status = 'Active'
GROUP BY
    s.subscriber_id,
    s.subscriber_name,
    s.phone_number,
    pl.plan_name,
    pl.data_limit_mb
HAVING SUM(cr.data_used_mb) > pl.data_limit_mb
ORDER BY excess_data_mb DESC;

-- Query 3 – Month-wise Revenue
SELECT
    DATE_FORMAT(invoice_date, '%Y-%m') AS invoice_month,
    SUM(invoice_amount) AS total_revenue,
    COUNT(invoice_id) AS total_invoices
FROM invoices
GROUP BY DATE_FORMAT(invoice_date, '%Y-%m')
ORDER BY invoice_month;

-- Query 4 – Invoices Overdue by More Than 15 Days
SELECT
    i.invoice_id,
    s.subscriber_name,
    i.invoice_date,
    i.due_date,
    i.invoice_amount,
    DATEDIFF(CURDATE(), i.due_date) AS overdue_days,
    i.payment_status
FROM invoices i
INNER JOIN subscribers s
    ON i.subscriber_id = s.subscriber_id
WHERE i.payment_status = 'Pending'
  AND DATEDIFF(CURDATE(), i.due_date) > 15
ORDER BY overdue_days DESC;

-- Query 5 – Subscribers with No Usage
SELECT
    s.subscriber_id,
    s.subscriber_name,
    s.phone_number,
    s.circle
FROM subscribers s
LEFT JOIN call_records cr
    ON s.subscriber_id = cr.subscriber_id
WHERE cr.call_id IS NULL
ORDER BY s.subscriber_id;

-- Query 6 – ARPU by Circle
SELECT
    s.circle,
    SUM(i.invoice_amount) AS total_revenue,
    COUNT(DISTINCT s.subscriber_id) AS total_subscribers,
    ROUND(
        SUM(i.invoice_amount) /
        COUNT(DISTINCT s.subscriber_id),
        2
    ) AS arpu
FROM subscribers s
INNER JOIN invoices i
    ON s.subscriber_id = i.subscriber_id
GROUP BY s.circle
ORDER BY arpu DESC;

-- Query 7 – Plan Popularity
SELECT
    pl.plan_id,
    pl.plan_name,
    COUNT(DISTINCT sub.subscriber_id) AS total_subscribers
FROM plans pl
LEFT JOIN subscriptions sub
    ON pl.plan_id = sub.plan_id
    AND sub.subscription_status = 'Active'
GROUP BY pl.plan_id, pl.plan_name
ORDER BY total_subscribers DESC;

-- Query 8 – Top 10 Data Consumers
SELECT
    s.subscriber_id,
    s.subscriber_name,
    s.phone_number,
    s.circle,
    COALESCE(
        SUM(cr.data_used_mb),
        0
    ) AS total_data_used_mb
FROM subscribers s
LEFT JOIN call_records cr
    ON s.subscriber_id = cr.subscriber_id
GROUP BY
    s.subscriber_id,
    s.subscriber_name,
    s.phone_number,
    s.circle
ORDER BY total_data_used_mb DESC
LIMIT 10;
