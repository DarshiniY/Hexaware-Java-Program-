use retail_sales_db;

-- Query 1: Top 5 Products by Revenue
SELECT
    p.product_id,
    p.product_name,
    SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM products p
INNER JOIN order_items oi
    ON p.product_id = oi.product_id
GROUP BY
    p.product_id,
    p.product_name
ORDER BY total_revenue DESC
LIMIT 5;

-- Query 2: Month-wise Sales
SELECT
    DATE_FORMAT(o.order_date, '%Y-%m') AS sales_month,
    ROUND(
        SUM(oi.quantity * oi.unit_price), 2
    ) AS monthly_sales
FROM orders o
INNER JOIN order_items oi
    ON o.order_id = oi.order_id
GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')
ORDER BY sales_month;

-- Query 3: Customers with More Than Three Orders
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

-- Query 4: Average Basket Value per City
SELECT
    c.city,
    ROUND(AVG(order_totals.basket_value), 2)
        AS average_basket_value
FROM customers c
INNER JOIN orders o
    ON c.customer_id = o.customer_id
INNER JOIN (
    SELECT
        order_id,
        SUM(quantity * unit_price) AS basket_value
    FROM order_items
    GROUP BY order_id
) AS order_totals
    ON o.order_id = order_totals.order_id
GROUP BY c.city
ORDER BY average_basket_value DESC;

-- Query 5: Orders Without Payment
SELECT
    o.order_id,
    c.customer_name,
    o.order_date,
    o.order_status
FROM orders o
INNER JOIN customers c
    ON o.customer_id = c.customer_id
LEFT JOIN payments p
    ON o.order_id = p.order_id
WHERE p.payment_id IS NULL;

-- Query 6: Customers with No Orders
SELECT
    c.customer_id,
    c.customer_name,
    c.city,
    c.email
FROM customers c
LEFT JOIN orders o
    ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- Query 7: Product Category Revenue Share
SELECT
    c.category_name,
    ROUND(
        SUM(oi.quantity * oi.unit_price), 2
    ) AS category_revenue,

    ROUND(
        SUM(oi.quantity * oi.unit_price) * 100.0 /
        (
            SELECT SUM(quantity * unit_price)
            FROM order_items
        ),
        2
    ) AS revenue_percentage
FROM categories c
INNER JOIN products p
    ON c.category_id = p.category_id
INNER JOIN order_items oi
    ON p.product_id = oi.product_id
GROUP BY
    c.category_id,
    c.category_name
ORDER BY category_revenue DESC;

-- Query 8: Day with the Highest Sales
SELECT
    o.order_date,
    ROUND(
        SUM(oi.quantity * oi.unit_price), 2
    ) AS daily_sales
FROM orders o
INNER JOIN order_items oi
    ON o.order_id = oi.order_id
GROUP BY o.order_date
ORDER BY daily_sales DESC
LIMIT 1;

SELECT
    SUM(quantity * unit_price) AS total_revenue
FROM order_items;
