INSERT INTO suppliers
VALUES (1, 'New Supplier', '9123456780');

INSERT INTO products
VALUES ('P111', 'Gaming Monitor', 999, 1, 1, 10, 2);

INSERT INTO products
VALUES ('P112', 'Gaming Mouse', 1, 2, 1, -10, 5);

INSERT INTO products
(sku, product_name, supplier_id, category_id,
 warehouse_id, quantity, reorder_level)
VALUES
('P113', NULL, 1, 1, 1, 10, 5);
