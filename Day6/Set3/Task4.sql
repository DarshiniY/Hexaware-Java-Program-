-- Task 4 – Revenue per Plan and Circle
SELECT
    pl.plan_name,
    s.circle,
    SUM(i.invoice_amount) AS total_revenue,
    COUNT(DISTINCT s.subscriber_id) AS total_subscribers
FROM subscribers s
INNER JOIN subscriptions sub
    ON s.subscriber_id = sub.subscriber_id
INNER JOIN plans pl
    ON sub.plan_id = pl.plan_id
INNER JOIN invoices i
    ON s.subscriber_id = i.subscriber_id
GROUP BY
    pl.plan_id,
    pl.plan_name,
    s.circle
ORDER BY
    pl.plan_name,
    s.circle;
