# Task 3 - INVEST Review

## 1. INVEST Criteria

| Letter | Meaning | Explanation |
|---|---|---|
| I | Independent | The story should have minimum dependency on other stories. |
| N | Negotiable | The story should allow discussion between the team and Product Owner. |
| V | Valuable | The story should provide value to the user. |
| E | Estimable | The development team should be able to estimate the effort. |
| S | Small | The story should be small enough to complete within a sprint. |
| T | Testable | The story should have clear conditions to verify completion. |

## 2. INVEST Review

| Story ID | User Story | Review Result | Reason |
|---|---|---|---|
| US01 | View Available Doctors | Pass | The patient can view the available doctors. |
| US02 | Search Doctors by Speciality | Pass | The search can be tested using speciality names. |
| US03 | View Available Appointment Slots | Pass | Available slots can be displayed and verified. |
| US04 | Book an Appointment | Needs Improvement | The booking conditions should clearly mention that only available slots can be booked. |
| US05 | View Upcoming Appointments | Pass | The patient can view their upcoming appointments. |
| US06 | Reschedule an Appointment | Needs Improvement | The story should clearly mention selecting a new available slot. |
| US07 | Cancel an Appointment | Pass | Appointment cancellation can be verified through the booking status. |
| US08 | View Appointment Update Confirmation | Needs Improvement | The confirmation should clearly identify whether the appointment was rescheduled or cancelled. |
| US09 | Receive Appointment Reminder | Pass | Reminder delivery can be verified before the appointment. |
| US10 | View Reminder Details | Pass | The reminder should display doctor name, date and time. |
| US11 | Receive Booking Confirmation Notification | Pass | Notification delivery can be tested after booking. |
| US12 | Receive Appointment Change Notification | Needs Improvement | The notification should clearly identify the appointment update. |
| US13 | View Doctor Schedule | Pass | The doctor can view the daily appointment schedule. |
| US14 | Set Available Time Slots | Needs Improvement | The story should specify the date and time range being added. |
| US15 | Block Unavailable Time Slots | Pass | Blocked slots can be checked to ensure patients cannot book them. |
| US16 | Update Doctor Schedule | Needs Improvement | The story should specify which schedule details can be updated. |

## 3. Rewritten User Stories

### US04 - Book an Appointment
As a patient, I want to confirm a booking only for an available appointment slot so that I can avoid booking an already occupied slot.

### US06 - Reschedule an Appointment
As a patient, I want to select a new available date and time for my existing appointment so that I can change my consultation schedule.

### US08 - View Appointment Update Confirmation
As a patient, I want to receive a confirmation message that identifies whether my appointment was rescheduled or cancelled so that I know the result of my request.

### US12 - Receive Appointment Change Notification
As a patient, I want to receive a notification with the updated appointment details when my appointment changes so that I know the latest schedule.

### US14 - Set Available Time Slots
As a doctor, I want to add available consultation slots for a selected date and time range so that patients can book appointments during my working hours.

### US16 - Update Doctor Schedule
As a doctor, I want to update my consultation date, start time and end time so that patients can view my latest availability.

## 4. Final Review

- Total user stories reviewed: 16
- Stories that passed the review: 10
- Stories rewritten: 6
- All rewritten stories have clearer and more testable requirements.