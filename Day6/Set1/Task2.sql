-- Task 2: String, Date and Mathematical Functions
SELECT
    o.order_id,

    UPPER(c.customer_name) AS customer_name,

    CONCAT(
        'Customer: ',
        UPPER(c.customer_name)
    ) AS customer_display,

    CONCAT(
        'Order #',
        o.order_id
    ) AS order_reference,

    DATE_FORMAT(
        o.order_date,
        '%d-%b-%Y'
    ) AS formatted_order_date,

    DATEDIFF(
        CURDATE(),
        o.order_date
    ) AS days_since_order,

    CONCAT(
        'Rs. ',
        FORMAT(
            ROUND(
                SUM(oi.quantity * oi.unit_price),
                2
            ),
            2
        )
    ) AS formatted_order_amount

FROM orders o

INNER JOIN customers c
    ON o.customer_id = c.customer_id

INNER JOIN order_items oi
    ON o.order_id = oi.order_id

GROUP BY
    o.order_id,
    c.customer_name,
    o.order_date

ORDER BY o.order_id;
