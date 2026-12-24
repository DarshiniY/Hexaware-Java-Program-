-- Task 2 – Use Date and String Functions
-- Query 1 – Customer Age Band and Masked Policy Number
SELECT
    c.customer_id,
    UPPER(c.customer_name) AS customer_name,

    TIMESTAMPDIFF(
        YEAR,
        c.date_of_birth,
        CURDATE()
    ) AS customer_age,

    CASE
        WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) < 25
            THEN 'Below 25'
        WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) BETWEEN 25 AND 35
            THEN '25-35'
        WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) BETWEEN 36 AND 50
            THEN '36-50'
        ELSE 'Above 50'
    END AS age_band,

    CONCAT(
        SUBSTRING(p.policy_number, 1, 5),
        '*****',
        SUBSTRING(p.policy_number, -4)
    ) AS masked_policy_number,

    p.expiry_date,

    DATEDIFF(
        p.expiry_date,
        CURDATE()
    ) AS days_to_expiry,

    DATE_ADD(
        p.expiry_date,
        INTERVAL 30 DAY
    ) AS renewal_grace_date,

    CONCAT(
        'Dear ',
        c.customer_name,
        ', your policy expires on ',
        DATE_FORMAT(p.expiry_date, '%d-%b-%Y')
    ) AS renewal_message

FROM customers c
INNER JOIN policies p
    ON c.customer_id = p.customer_id
ORDER BY c.customer_id, p.policy_id;
