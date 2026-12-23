-- TASK 3: DATABASE OPERATIONS
-- 1. Create a user-defined database
CREATE DATABASE IF NOT EXISTS hospital_patient_records;

USE hospital_patient_records;

-- 2. Check the existing tables
SHOW TABLES;

-- 3. Rename the patients table
RENAME TABLE patients TO hospital_patients;

-- Verify the renamed table
SHOW TABLES;

-- 4. Rename it back to its original name
RENAME TABLE hospital_patients TO patients;

-- 5. Drop the database.
DROP DATABASE hospital_patient_records;

-- 6. Recreate the database
CREATE DATABASE hospital_patient_records;

-- Select the recreated database
USE hospital_patient_records;

-- Verify the database
SHOW DATABASES;

-- Verify that the recreated database is empty
SHOW TABLES;
