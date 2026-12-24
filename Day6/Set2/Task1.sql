USE insurance_reporting_db;
-- Task 1 -- 
-- Query 1 – Policies Expiring in the Next 30 Days
SELECT
    p.policy_id,
    p.policy_number,
    c.customer_name,
    pr.product_name,
    p.expiry_date,
    DATEDIFF(p.expiry_date, CURDATE()) AS days_to_expiry
FROM policies p
INNER JOIN customers c
    ON p.customer_id = c.customer_id
INNER JOIN products pr
    ON p.product_id = pr.product_id
WHERE p.policy_status = 'Active'
  AND p.expiry_date BETWEEN CURDATE()
      AND DATE_ADD(CURDATE(), INTERVAL 30 DAY)
ORDER BY p.expiry_date;

-- Query 2 – Premium per Product
SELECT
    pr.product_name,
    SUM(pm.premium_amount) AS total_premium,
    COUNT(pm.premium_id) AS total_payments
FROM products pr
INNER JOIN policies p
    ON pr.product_id = p.product_id
INNER JOIN premiums pm
    ON p.policy_id = pm.policy_id
WHERE pm.payment_status = 'Paid'
GROUP BY pr.product_id, pr.product_name
ORDER BY total_premium DESC;

-- Query 3 – Customers with More Than One Active Policy
SELECT
    c.customer_id,
    c.customer_name,
    COUNT(p.policy_id) AS active_policy_count
FROM customers c
INNER JOIN policies p
    ON c.customer_id = p.customer_id
WHERE p.policy_status = 'Active'
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(p.policy_id) > 1
ORDER BY active_policy_count DESC;

-- Query 4 – Claim Ratio per Product
SELECT
    pr.product_name,
    SUM(pm.total_premium) AS total_premium,
    SUM(cl.total_claims) AS total_claims,
    ROUND(
        SUM(cl.total_claims) /
        SUM(pm.total_premium) * 100,
        2
    ) AS claim_ratio_percentage
FROM products pr
INNER JOIN policies p
    ON pr.product_id = p.product_id
INNER JOIN (
    SELECT
        policy_id,
        SUM(premium_amount) AS total_premium
    FROM premiums
    WHERE payment_status = 'Paid'
    GROUP BY policy_id
) pm
    ON p.policy_id = pm.policy_id
LEFT JOIN (
    SELECT
        policy_id,
        SUM(claim_amount) AS total_claims
    FROM claims
    GROUP BY policy_id
) cl
    ON p.policy_id = cl.policy_id
GROUP BY pr.product_id, pr.product_name
ORDER BY claim_ratio_percentage DESC;

-- Query 5 – Policies Without Claims
SELECT
    p.policy_id,
    p.policy_number,
    c.customer_name,
    pr.product_name,
    p.policy_status
FROM policies p
INNER JOIN customers c
    ON p.customer_id = c.customer_id
INNER JOIN products pr
    ON p.product_id = pr.product_id
LEFT JOIN claims cl
    ON p.policy_id = cl.policy_id
WHERE cl.claim_id IS NULL
ORDER BY p.policy_id;

-- Query 6 – Average Premium by Age Band
SELECT
    CASE
        WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) < 25
            THEN 'Below 25'
        WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) BETWEEN 25 AND 35
            THEN '25-35'
        WHEN TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) BETWEEN 36 AND 50
            THEN '36-50'
        ELSE 'Above 50'
    END AS age_band,
    ROUND(AVG(pm.premium_amount), 2) AS average_premium,
    COUNT(pm.premium_id) AS total_policies
FROM customers c
INNER JOIN policies p
    ON c.customer_id = p.customer_id
INNER JOIN premiums pm
    ON p.policy_id = pm.policy_id
WHERE pm.payment_status = 'Paid'
GROUP BY age_band
ORDER BY
    MIN(TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()));
    
-- Query 7 – Monthly New Policies
SELECT
    DATE_FORMAT(start_date, '%Y-%m') AS policy_month,
    COUNT(policy_id) AS new_policies
FROM policies
GROUP BY DATE_FORMAT(start_date, '%Y-%m')
ORDER BY policy_month;

-- Query 8 – Top 5 Agents by Premium
SELECT
    a.agent_id,
    a.agent_name,
    a.branch,
    SUM(pm.premium_amount) AS total_premium,
    COUNT(DISTINCT p.policy_id) AS total_policies
FROM agents a
INNER JOIN policies p
    ON a.agent_id = p.agent_id
INNER JOIN premiums pm
    ON p.policy_id = pm.policy_id
WHERE pm.payment_status = 'Paid'
GROUP BY a.agent_id, a.agent_name, a.branch
ORDER BY total_premium DESC
LIMIT 5;
