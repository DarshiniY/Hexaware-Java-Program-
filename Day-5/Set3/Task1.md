
# Task 1 - Hospital Patient Records

## 1. Normalisation to 3NF

### Original De-normalised Table

The hospital stores all visit details in one wide table containing:

- Patient
- Address
- Doctor
- Department
- Visit Date
- Diagnosis
- Prescription
- Bill Amount

### Problems in the De-normalised Table

- Patient details are repeated for every visit.
- Doctor and department information are duplicated.
- Updating patient addresses requires multiple changes.
- Deleting a visit may accidentally remove patient information.
- Repeated data causes storage wastage and inconsistency.

## 2. Functional Dependencies

1. patient_id -> patient_name, address
2. department_id -> department_name
3. doctor_id -> doctor_name, department_id
4. visit_id -> patient_id, doctor_id, visit_date, diagnosis, prescription
5. bill_id -> visit_id, bill_amount, bill_status

## 3. Normalisation

### 1NF (First Normal Form)
- Each column contains atomic values.
- No multiple values in a single cell.
- Each record has a unique identifier.

### 2NF (Second Normal Form)
- The table must satisfy 1NF.
- No partial dependency.
- Every non-key attribute depends on the complete primary key.

### 3NF (Third Normal Form)
- The table must satisfy 2NF.
- No transitive dependency.
- Patient, Doctor, Department, Visit and Billing details are stored in separate tables.

## 4. Final Normalised Tables

### Patients
- patient_id (Primary Key)
- patient_name
- address

### Departments
- department_id (Primary Key)
- department_name

### Doctors
- doctor_id (Primary Key)
- doctor_name
- department_id (Foreign Key)

### Visits
- visit_id (Primary Key)
- patient_id (Foreign Key)
- doctor_id (Foreign Key)
- visit_date
- diagnosis
- prescription

### Billing
- bill_id (Primary Key)
- visit_id (Foreign Key and UNIQUE)
- bill_amount
- bill_status

## 5. Candidate Keys

- Patients: patient_id
- Departments: department_id
- Doctors: doctor_id
- Visits: visit_id
- Billing: bill_id, visit_id

## 6. Decomposition Explanation

1. Patient details are separated into the Patients table to avoid repetition.
2. Department details are separated into the Departments table.
3. Doctor details are stored separately and linked to their department.
4. Each hospital visit is stored in the Visits table and linked to a patient and doctor.
5. Billing information is separated into the Billing table and linked to a visit.

## 7. Result

The hospital database is normalised to 3NF by separating patient, doctor, department, visit and billing information into five related tables. This reduces data duplication and avoids insertion, update and deletion anomalies.

The hospital database is normalised to 3NF by separating patient, doctor, department, visit and billing information into five related tables. This reduces data duplication and avoids insertion, update and deletion anomalies.
