# Task 5 – SQL vs NoSQL Comparison

## 1. Comparison Table

| Feature | SQL | NoSQL |
|---|---|---|
| Structure | Stores data in tables with rows and columns. | Stores data as documents, key-value pairs, graphs or wide-column records. |
| Schema | Uses a predefined, structured schema. | Usually supports flexible or dynamic schemas. |
| Consistency | Supports strong consistency and ACID transactions. | Consistency depends on the database; many support configurable consistency. |
| Scalability | Commonly scales vertically, though horizontal scaling is also possible. | Commonly designed for horizontal scaling across multiple servers. |
| Relationships | Supports relationships using primary keys and foreign keys. | Often uses embedded documents or references to represent relationships. |
| Query Language | Uses SQL (Structured Query Language). | Uses database-specific query methods and APIs. |
| Typical Use | Banking, hospital management, payroll and inventory systems. | Social media, real-time applications, IoT and large-scale content platforms. |
| Examples | MySQL, PostgreSQL, Oracle, SQL Server. | MongoDB, Cassandra, Redis, Couchbase. |

## 2. SQL – Explanation

SQL databases store structured data in tables.

- They use predefined schemas.
- They support relationships through primary keys and foreign keys.
- They provide ACID transactions.
- They are suitable for applications that require reliable and consistent data.

**Example:** A hospital management system uses MySQL to store patients, doctors, visits and billing records.

## 3. NoSQL – Explanation

NoSQL databases store data in flexible formats such as documents and key-value pairs.

- They support flexible data structures.
- They are useful for handling large volumes of data.
- Many support horizontal scaling.
- They are suitable for applications with rapidly changing data requirements.

**Example:** A social media application can use MongoDB to store user profiles, posts and comments.

## 4. Conclusion

SQL is suitable for structured data and applications that require strong relationships and transactional consistency. NoSQL is useful for flexible data models and applications that need to scale across multiple servers. The choice depends on the application's requirements.
