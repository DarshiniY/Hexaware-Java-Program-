-- TASK 4: INSERT, UPDATE, DELETE AND RETRIEVE DATA
USE hospital_patient_records;

-- 1. INSERT SAMPLE DEPARTMENTS
INSERT INTO departments (department_name)
VALUES
('Cardiology'),
('Neurology'),
('Orthopedics');

-- 2. INSERT SAMPLE DOCTORS
INSERT INTO doctors (doctor_name, department_id)
VALUES
('Dr. Arun', 1),
('Dr. Priya', 2),
('Dr. Kumar', 3),
('Dr. Meena', 1);

-- 3. INSERT SAMPLE PATIENTS
INSERT INTO patients (patient_name, address)
VALUES
('Rahul', 'Coimbatore'),
('Anitha', 'Chennai'),
('Karthik', 'Madurai'),
('Divya', 'Salem'),
('Vijay', 'Erode');

-- 4. INSERT SAMPLE VISITS
INSERT INTO visits
(patient_id, doctor_id, visit_date, diagnosis, prescription)
VALUES
(1, 1, '2026-12-01', 'Chest Pain', 'ECG and Medication'),
(2, 2, '2026-12-05', 'Migraine', 'Pain Relief Tablets'),
(3, 3, '2026-11-15', 'Leg Fracture', 'Rest and Calcium'),
(4, 1, '2026-12-10', 'Heart Checkup', 'Regular Exercise'),
(5, 4, '2026-11-20', 'Blood Pressure', 'BP Medication');

-- 5. INSERT BILLING DETAILS
-- Bill status defaults to OPEN when not specified.
INSERT INTO billing (visit_id, bill_amount)
VALUES
(1, 2500.00),
(2, 1500.00),
(3, 5000.00),
(4, 1800.00),
(5, 1200.00);

-- 6. UPDATE PATIENT ADDRESS
UPDATE patients
SET address = 'Tiruppur'
WHERE patient_id = 1;

-- 7. UPDATE BILL STATUS
UPDATE billing
SET bill_status = 'PAID'
WHERE bill_id = 1;

-- 8. DELETE A BILLING RECORD
DELETE FROM billing
WHERE bill_id = 5;

-- 9. RETRIEVE PATIENTS WHO VISITED IN DECEMBER 2026
SELECT
    p.patient_id,
    p.patient_name,
    v.visit_date,
    v.diagnosis
FROM patients p
JOIN visits v
    ON p.patient_id = v.patient_id
WHERE v.visit_date >= '2026-12-01'
  AND v.visit_date < '2027-01-01';

-- 10. RETRIEVE DOCTORS BY DEPARTMENT
SELECT
    d.doctor_id,
    d.doctor_name,
    dept.department_name
FROM doctors d
JOIN departments dept
    ON d.department_id = dept.department_id
ORDER BY dept.department_name;

-- 11. DISPLAY ALL PATIENT VISIT AND BILLING DETAILS
SELECT
    p.patient_name,
    d.doctor_name,
    dept.department_name,
    v.visit_date,
    v.diagnosis,
    b.bill_amount,
    b.bill_status
FROM visits v
JOIN patients p
    ON v.patient_id = p.patient_id
JOIN doctors d
    ON v.doctor_id = d.doctor_id
JOIN departments dept
    ON d.department_id = dept.department_id
LEFT JOIN billing b
    ON v.visit_id = b.visit_id;
