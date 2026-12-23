# Task 4 - Acceptance Criteria

## 1. US04 - Book an Appointment

**User Story:**

As a patient, I want to confirm a booking only for an available appointment slot so that I can avoid booking an already occupied slot.

### Acceptance Criteria 1 - Successful Appointment Booking

- **Given:** The patient is logged in and has selected an available doctor and appointment slot.
- **When:** The patient confirms the appointment.
- **Then:** The system should save the appointment and display a booking confirmation with the appointment details.

### Acceptance Criteria 2 - Slot Already Taken

- **Given:** The patient has selected an appointment slot that was available earlier but has already been booked by another patient.
- **When:** The patient tries to confirm the appointment.
- **Then:** The system should prevent the booking and display a message that the selected slot is no longer available.

### Acceptance Criteria 3 - Patient Not Logged In

- **Given:** The patient has selected an available appointment slot but is not logged in.
- **When:** The patient tries to confirm the appointment.
- **Then:** The system should ask the patient to log in before completing the booking.

## 2. US07 - Cancel an Appointment

**User Story:**

As a patient, I want to cancel my upcoming appointment so that the slot can become available for other patients.

### Acceptance Criteria 1 - Successful Cancellation

- **Given:** The patient has an upcoming confirmed appointment.
- **When:** The patient selects the cancel option and confirms the cancellation.
- **Then:** The system should update the appointment status to cancelled and make the slot available for booking, if the slot is still within the hospital's cancellation policy.

### Acceptance Criteria 2 - Cancellation Confirmation

- **Given:** The patient has successfully cancelled an appointment.
- **When:** The cancellation is completed.
- **Then:** The system should display a cancellation confirmation with the appointment details.

### Acceptance Criteria 3 - Already Cancelled Appointment

- **Given:** The appointment has already been cancelled.
- **When:** The patient tries to cancel the same appointment again.
- **Then:** The system should display a message that the appointment is already cancelled.

### Acceptance Criteria 4 - Invalid Appointment

- **Given:** The patient does not have a valid appointment.
- **When:** The patient tries to cancel that appointment.
- **Then:** The system should display an error message and should not change any appointment records.

## 3. Summary

- User stories covered: US04 and US07
- Total acceptance criteria: 7
- Format used: Given / When / Then
- Special case included: Appointment slot already taken