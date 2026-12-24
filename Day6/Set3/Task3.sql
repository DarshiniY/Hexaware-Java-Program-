-- Task 3
-- Step 1: Check the effect of NULL
SELECT
    s.subscriber_id,
    s.subscriber_name,
    COUNT(cr.call_id) AS usage_records,
    SUM(cr.data_used_mb) AS total_data_used_mb,
    AVG(cr.data_used_mb) AS average_data_used_mb
FROM subscribers s
LEFT JOIN call_records cr
    ON s.subscriber_id = cr.subscriber_id
GROUP BY
    s.subscriber_id,
    s.subscriber_name
ORDER BY s.subscriber_id;

-- Step 2: Fix NULL using IFNULL()
SELECT
    s.subscriber_id,
    s.subscriber_name,
    COUNT(cr.call_id) AS usage_records,
    IFNULL(SUM(cr.data_used_mb), 0) AS total_data_used_mb,
    IFNULL(AVG(cr.data_used_mb), 0) AS average_data_used_mb
FROM subscribers s
LEFT JOIN call_records cr
    ON s.subscriber_id = cr.subscriber_id
GROUP BY
    s.subscriber_id,
    s.subscriber_name
ORDER BY s.subscriber_id;

-- Step 3: Fix NULL using COALESCE()
SELECT
    s.subscriber_id,
    s.subscriber_name,
    COUNT(cr.call_id) AS usage_records,
    COALESCE(SUM(cr.data_used_mb), 0) AS total_data_used_mb,
    COALESCE(AVG(cr.data_used_mb), 0) AS average_data_used_mb
FROM subscribers s
LEFT JOIN call_records cr
    ON s.subscriber_id = cr.subscriber_id
GROUP BY
    s.subscriber_id,
    s.subscriber_name
ORDER BY s.subscriber_id;
