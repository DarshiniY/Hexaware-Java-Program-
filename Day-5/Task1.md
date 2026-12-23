# Task 1 – Normalisation to 3NF and ER Diagram

## 1. Normalisation to 3NF

The original spreadsheet contains product, supplier, category and warehouse information in a single table. This causes data duplication and anomalies.

To achieve 3NF, the original table is divided into four tables:

1. **Suppliers** (`supplier_id`, supplier_name, supplier_phone)
2. **Categories** (`category_id`, category_name)
3. **Warehouses** (`warehouse_id`, warehouse_name, city)
4. **Products** (`sku`, product_name, supplier_id, category_id, warehouse_id, quantity, reorder_level)

**Normalisation:**
- **1NF:** All columns contain atomic values, and SKU uniquely identifies each row.
- **2NF:** No partial dependency exists because SKU is a single-column primary key.
- **3NF:** Supplier, category and warehouse details are separated into independent tables to remove transitive dependencies and reduce duplication.

## 2. Anomalies in the Original Spreadsheet

| Anomaly | Explanation |
|---|---|
| Insert Anomaly | Cannot add a new supplier unless a product is also added. |
| Update Anomaly | Changing a supplier's phone number requires updating multiple rows. |
| Delete Anomaly | Deleting the only product of a supplier may also remove the supplier's information. |

## 3. ER Diagram

The database contains four tables: Suppliers, Categories, Warehouses and Products.

**Relationships:**
- One supplier can supply many products (1:N).
- One category can contain many products (1:N).
- One warehouse can store many products (1:N).

The Products table contains foreign keys referencing the other three tables.

