# Task 1 - Bank Branch Accounts

## 1. Normalisation to 3NF/BCNF

### Original De-normalised Table

The bank maintains the following details in a single table:

- Customer
- Address
- Account Number
- Account Type
- Branch
- Relationship Manager
- Balance

### Problems in the De-normalised Table

- Customer details are repeated for multiple accounts.
- Branch and manager details are duplicated.
- Updating customer details requires multiple changes.
- Deleting an account may accidentally remove customer information.

## 2. Functional Dependencies

1. customer_id -> customer_name, address
2. manager_id -> manager_name
3. branch_id -> branch_name, branch_address, manager_id
4. account_id -> account_number, account_type, balance, opened_date, customer_id, branch_id

## 3. Normalisation

### 1NF (First Normal Form)
- Each column contains atomic values.
- No multiple values in a single cell.
- Each record is uniquely identifiable.

### 2NF (Second Normal Form)
- The table must satisfy 1NF.
- No partial dependency.
- Every non-key attribute depends on the complete primary key.

### 3NF (Third Normal Form)
- The table must satisfy 2NF.
- No transitive dependency.
- Customer, branch and manager details are stored in separate tables.

### BCNF (Boyce-Codd Normal Form)
- Every determinant must be a candidate key.
- All functional dependencies are determined by candidate keys.

## 4. Final Normalised Tables

### Customers
- customer_id (Primary Key)
- customer_name
- address

### Relationship_Managers
- manager_id (Primary Key)
- manager_name

### Branches
- branch_id (Primary Key)
- branch_name
- branch_address
- manager_id (Foreign Key)

### Accounts
- account_id (Primary Key)
- account_number (Unique)
- account_type
- balance
- opened_date
- customer_id (Foreign Key)
- branch_id (Foreign Key)

## 5. Candidate Keys and Composite Keys

### Candidate Keys
- Customers: customer_id
- Relationship_Managers: manager_id
- Branches: branch_id
- Accounts: account_id, account_number

### Composite Key
- No composite primary key is required in the current design.
- For joint accounts, an account_customers table can be created with account_id and customer_id as a composite primary key.
