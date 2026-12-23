-- TASK 2: HOSPITAL PATIENT RECORDS
CREATE DATABASE IF NOT EXISTS hospital_patient_records;
USE hospital_patient_records;

-- STEP 1: Create Patients table
CREATE TABLE patients (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_name VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL
) ENGINE = InnoDB;

-- STEP 2: Create Departments table
CREATE TABLE departments (
    department_id INT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL UNIQUE
) ENGINE = InnoDB;

-- STEP 3: Create Doctors table
CREATE TABLE doctors (
    doctor_id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_name VARCHAR(100) NOT NULL,
    department_id INT NOT NULL,

    CONSTRAINT fk_doctor_department
    FOREIGN KEY (department_id)
    REFERENCES departments(department_id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
) ENGINE = InnoDB;

-- STEP 4: Create Visits table
CREATE TABLE visits (
    visit_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    visit_date DATE NOT NULL,
    diagnosis VARCHAR(200) NOT NULL,
    prescription VARCHAR(200),

    CONSTRAINT fk_visit_patient
    FOREIGN KEY (patient_id)
    REFERENCES patients(patient_id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,

    CONSTRAINT fk_visit_doctor
    FOREIGN KEY (doctor_id)
    REFERENCES doctors(doctor_id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
) ENGINE = InnoDB;

DELIMITER //

CREATE TRIGGER check_visit_date
BEFORE INSERT ON visits
FOR EACH ROW
BEGIN
    IF NEW.visit_date > CURRENT_DATE() THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Visit date cannot be in the future';
    END IF;
END //

DELIMITER ;


-- STEP 5: Create Billing table
CREATE TABLE billing (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    visit_id INT NOT NULL UNIQUE,
    bill_amount DECIMAL(12,2) NOT NULL,
    bill_status VARCHAR(20) NOT NULL DEFAULT 'OPEN',

    CONSTRAINT chk_bill_amount
    CHECK (bill_amount >= 0),

    CONSTRAINT chk_bill_status
    CHECK (bill_status IN ('OPEN', 'PAID', 'PENDING')),

    CONSTRAINT fk_billing_visit
    FOREIGN KEY (visit_id)
    REFERENCES visits(visit_id)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
) ENGINE = InnoDB;

-- STEP 6: Verify table creation
SHOW TABLES;

-- STEP 7: Verify table structures
DESC patients;
DESC departments;
DESC doctors;
DESC visits;
DESC billing;

-- STEP 8: Verify storage engine
SELECT
    TABLE_NAME,
    ENGINE
FROM information_schema.TABLES
WHERE TABLE_SCHEMA = 'hospital_patient_records'
AND TABLE_TYPE = 'BASE TABLE';
CREATE TABLE visits (     visit_id INT AUTO_INCREMENT PRIMARY KEY,     patient_id INT NOT NULL,     doctor_id INT NOT NULL,     visit_date DATE NOT NULL,     diagnosis VARCHAR(200) NOT NULL,     prescription VARCHAR(200),      CONSTRAINT chk_visit_date     CHECK (visit_date <= CURRENT_DATE),      CONSTRAINT fk_visit_patient     FOREIGN KEY (patient_id)     REFERENCES patients(patient_id)     ON DELETE RESTRICT     ON UPDATE CASCADE,      CONSTRAINT fk_visit_doctor     FOREIGN KEY (doctor_id)     REFERENCES doctors(doctor_id)     ON DELETE RESTRICT     ON UPDATE CASCADE ) ENGINE = InnoDB
