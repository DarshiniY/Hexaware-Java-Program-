USE retail_inventory;

INSERT INTO suppliers
(supplier_id, supplier_name, supplier_phone)
VALUES
(1, 'ABC Suppliers', '9876543210'),
(2, 'XYZ Traders', '9876543211'),
(3, 'Global Tech', '9876543212'),
(4, 'Smart Distributors', '9876543213'),
(5, 'Prime Suppliers', '9876543214'),
(6, 'Tech World', '9876543215'),
(7, 'Universal Traders', '9876543216'),
(8, 'Digital Hub', '9876543217'),
(9, 'Metro Suppliers', '9876543218'),
(10, 'Elite Products', '9876543219');

SELECT * FROM suppliers;

INSERT INTO categories
(category_id, category_name)
VALUES
(1, 'Electronics'),
(2, 'Accessories'),
(3, 'Furniture'),
(4, 'Stationery'),
(5, 'Networking'),
(6, 'Storage'),
(7, 'Printers'),
(8, 'Mobile Devices'),
(9, 'Computer Parts'),
(10, 'Software');

SELECT * FROM categories;

INSERT INTO warehouses
(warehouse_id, warehouse_name, city)
VALUES
(1, 'Main Warehouse', 'Chennai'),
(2, 'North Warehouse', 'Coimbatore'),
(3, 'South Warehouse', 'Madurai'),
(4, 'East Warehouse', 'Salem'),
(5, 'West Warehouse', 'Erode'),
(6, 'Central Warehouse', 'Trichy'),
(7, 'City Warehouse', 'Bangalore'),
(8, 'Industrial Warehouse', 'Hyderabad'),
(9, 'Storage Hub', 'Mumbai'),
(10, 'Distribution Centre', 'Pune');

SELECT * FROM warehouses;

INSERT INTO products
(sku, product_name, supplier_id, category_id,
 warehouse_id, quantity, reorder_level)
VALUES
('P101', 'Laptop', 1, 1, 1, 20, 5),
('P102', 'Wireless Mouse', 2, 2, 2, 50, 10),
('P103', 'Keyboard', 1, 2, 1, 30, 8),
('P104', 'Office Chair', 3, 3, 3, 15, 5),
('P105', 'Notebook', 4, 4, 4, 100, 20),
('P106', 'Router', 5, 5, 5, 25, 5),
('P107', 'External SSD', 6, 6, 6, 40, 10),
('P108', 'Laser Printer', 7, 7, 7, 12, 3),
('P109', 'Smartphone', 8, 8, 8, 35, 10),
('P110', 'RAM 16GB', 9, 9, 9, 45, 10);

SELECT * FROM products;

SELECT 'Suppliers' AS table_name, COUNT(*) AS total FROM suppliers
UNION ALL
SELECT 'Categories', COUNT(*) FROM categories
UNION ALL
SELECT 'Warehouses', COUNT(*) FROM warehouses
UNION ALL
SELECT 'Products', COUNT(*) FROM products;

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
