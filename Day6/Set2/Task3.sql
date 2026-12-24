-- Task 3 – Find Products Whose Claim Ratio Is Above 60%

SELECT
    pr.product_id,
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

GROUP BY
    pr.product_id,
    pr.product_name

HAVING
    SUM(COALESCE(cl.total_claims, 0)) /
    SUM(pm.total_premium) * 100 > 60

ORDER BY claim_ratio_percentage DESC;
