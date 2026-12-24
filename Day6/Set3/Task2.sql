-- Task 2
SELECT
    i.invoice_id,

    CONCAT(
        'INV-2026-',
        LPAD(i.invoice_id, 4, '0')
    ) AS formatted_invoice_number,

    s.subscriber_name,

    CONCAT(
        SUBSTRING(s.phone_number, 1, 3),
        'XXXX',
        SUBSTRING(s.phone_number, -3)
    ) AS masked_phone_number,

    DATE_FORMAT(i.invoice_date, '%d-%b-%Y')
        AS formatted_invoice_date,

    DATE_FORMAT(i.due_date, '%d-%b-%Y')
        AS formatted_due_date,

    DATEDIFF(i.due_date, CURDATE())
        AS days_until_due,

    CASE
        WHEN i.payment_status = 'Paid'
            THEN 'Paid'

        WHEN i.due_date < CURDATE()
            THEN CONCAT(
                'Overdue by ',
                ABS(DATEDIFF(CURDATE(), i.due_date)),
                ' days'
            )

        WHEN i.due_date = CURDATE()
            THEN 'Due Today'

        ELSE CONCAT(
            'Due in ',
            DATEDIFF(i.due_date, CURDATE()),
            ' days'
        )
    END AS due_date_status,

    i.payment_status

FROM invoices i
INNER JOIN subscribers s
    ON i.subscriber_id = s.subscriber_id

ORDER BY i.invoice_id;
