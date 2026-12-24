-- Task 4 – Use INNER, LEFT and CROSS JOIN Appropriately
-- 1. INNER JOIN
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
    ON p.product_id = pr.product_id;
    
-- 2. LEFT JOIN
SELECT
    p.policy_id,
    p.policy_number,
    c.customer_name,
    cl.claim_id,
    cl.claim_amount,
    cl.claim_status
FROM policies p
INNER JOIN customers c
    ON p.customer_id = c.customer_id
LEFT JOIN claims cl
    ON p.policy_id = cl.policy_id
ORDER BY p.policy_id;

-- 3. CROSS JOIN
SELECT
    pr.product_name,
    a.agent_name,
    a.branch
FROM products pr
CROSS JOIN agents a
ORDER BY pr.product_name, a.agent_name;
