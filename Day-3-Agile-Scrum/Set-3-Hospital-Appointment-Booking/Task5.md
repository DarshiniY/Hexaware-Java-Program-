# Task 5 - Prioritisation and Estimation

## 1. Prioritisation of User Stories

The user stories are prioritised based on business value and estimated effort.

| Priority | Story ID | User Story | Business Value | Estimated Effort |
|---|---|---|---|---|
| 1 | US04 | Book an Appointment | High | 5 |
| 2 | US03 | View Available Appointment Slots | High | 3 |
| 3 | US01 | View Available Doctors | High | 3 |
| 4 | US05 | View Upcoming Appointments | High | 2 |
| 5 | US07 | Cancel an Appointment | High | 3 |
| 6 | US06 | Reschedule an Appointment | High | 5 |
| 7 | US11 | Receive Booking Confirmation Notification | High | 2 |
| 8 | US09 | Receive Appointment Reminder | High | 3 |
| 9 | US02 | Search Doctors by Speciality | Medium | 3 |
| 10 | US13 | View Doctor Schedule | High | 3 |
| 11 | US15 | Block Unavailable Time Slots | High | 3 |
| 12 | US14 | Set Available Time Slots | High | 5 |
| 13 | US08 | View Appointment Update Confirmation | Medium | 2 |
| 14 | US12 | Receive Appointment Change Notification | Medium | 3 |
| 15 | US10 | View Reminder Details | Medium | 2 |
| 16 | US16 | Update Doctor Schedule | Medium | 5 |

## 2. Business Value vs Effort

The stories are grouped based on their business value and estimated effort.

| Category | User Stories | Action |
|---|---|---|
| High Value, Low Effort | US05, US11 | Implement early |
| High Value, Medium Effort | US01, US03, US04, US06, US07, US09, US13, US14, US15 | Give high priority |
| Medium Value, Low Effort | US08, US10 | Plan after critical features |
| Medium Value, Medium Effort | US02, US12, US16 | Schedule based on team capacity |

## 3. Planning Poker Estimation

Planning Poker is a team-based estimation technique. Each team member selects a story-point value for a user story. The team discusses different estimates and agrees on a final estimate.

### Fibonacci Story Point Scale

| Story Points | Meaning |
|---|---|
| 1 | Very small effort |
| 2 | Small effort |
| 3 | Medium effort |
| 5 | Large effort |
| 8 | Very large effort |
| 13 | Extremely large effort |

### Planning Poker Round

For this exercise, three team members provide estimates for selected user stories.

| Story ID | Developer 1 | Developer 2 | Developer 3 | Final Estimate |
|---|---:|---:|---:|---:|
| US01 | 2 | 3 | 3 | 3 |
| US03 | 3 | 5 | 3 | 3 |
| US04 | 5 | 8 | 5 | 5 |
| US06 | 5 | 5 | 8 | 5 |
| US07 | 3 | 3 | 5 | 3 |
| US09 | 3 | 2 | 3 | 3 |

### Planning Poker Discussion

- For US01, the team agreed on 3 points because displaying doctors requires retrieving and showing doctor information.
- For US03, one developer estimated 5 points due to availability checking. After discussion, the team agreed on 3 points.
- For US04, the team agreed on 5 points because booking requires validating the selected slot and saving appointment details.
- For US06, the team agreed on 5 points because rescheduling requires checking availability and updating the existing appointment.
- For US07, the team agreed on 3 points because cancellation requires updating the appointment status.
- For US09, the team agreed on 3 points because reminder scheduling and notification delivery are required.

The final estimates are agreed upon after discussion.

## 4. Difference Between Story Points and Hours

| Story Points | Hours |
|---|---|
| Measure relative effort and complexity. | Measure actual time spent. |
| Consider complexity, effort and uncertainty. | Represent time taken to complete work. |
| Estimated by the development team. | Recorded based on actual working time. |
| Do not represent a fixed number of hours. | Usually measured in hours or minutes. |
| Used for sprint planning and forecasting. | Used for tracking time. |

### Example

If a user story is estimated as 5 story points, it does not mean that the story will take exactly 5 hours.

The team estimates story points based on complexity, effort and uncertainty.

## 5. Final Estimation Summary

- Total user stories: 16
- Estimation technique: Planning Poker
- Estimation scale: Fibonacci sequence
- Prioritisation method: Business Value vs Effort
- Final estimates are relative and do not represent working hours.