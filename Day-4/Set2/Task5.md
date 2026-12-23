# Task 5 – Sprint Review Agenda and Demonstration Script

## 1. Objective of Sprint Review

A Sprint Review is conducted at the end of the sprint to demonstrate the completed work to stakeholders and collect feedback.

For the Airline Web Check-in Application, the team demonstrates the basic passenger check-in journey.

**Sprint Goal:**

Enable passengers to retrieve their booking, view flight details, select a standard seat, complete check-in and download their boarding pass.

## 2. Sprint Review Meeting Details

| Item | Details |
|---|---|
| Project | Airline Web Check-in Application |
| Meeting | Sprint Review |
| Participants | Product Owner, Scrum Master, Developers, Testers and Airline Stakeholders |
| Duration | 60 minutes |
| Sprint | Current Sprint |
| Objective | Demonstrate completed check-in functionality and collect feedback |

## 3. Sprint Review Agenda

| No. | Agenda Item | Duration |
|---|---|---:|
| 1 | Welcome and meeting objective | 5 minutes |
| 2 | Review Sprint Goal | 5 minutes |
| 3 | Demonstrate completed user stories | 25 minutes |
| 4 | Review acceptance criteria and testing results | 10 minutes |
| 5 | Collect stakeholder feedback | 10 minutes |
| 6 | Discuss backlog updates and next steps | 5 minutes |
| | **Total** | **60 minutes** |

## 4. Demonstration Script

The team demonstrates the five selected user stories from the sprint.

### US01 – Retrieve Booking (3 SP)

**Acceptance Criteria:**
- Passenger can enter a valid PNR and surname.
- System displays the matching booking.
- An error message appears for invalid booking details.

**Demonstration Steps:**
1. Open the airline web check-in page.
2. Enter a valid PNR and surname.
3. Click the Retrieve Booking button.
4. Show the passenger's booking details.
5. Enter invalid details and demonstrate the error message.

**Expected Result:** Valid booking details are displayed, and invalid details are handled with an appropriate error message.

### US02 – View Booking Details (3 SP)

**Acceptance Criteria:**
- Passenger can view flight number and travel date.
- Departure and arrival details are displayed.
- Passenger details are displayed correctly.

**Demonstration Steps:**
1. Open a retrieved booking.
2. Display the flight number and travel date.
3. Show departure and arrival information.
4. Verify passenger details.

**Expected Result:** All relevant booking and flight information is displayed correctly.

### US03 – Select Passengers for Check-in (5 SP)

**Acceptance Criteria:**
- Passenger can view travellers included in the booking.
- Passenger can select eligible travellers.
- Ineligible travellers cannot be selected.

**Demonstration Steps:**
1. Open the passenger selection page.
2. Display all travellers in the booking.
3. Select an eligible passenger.
4. Attempt to select an ineligible passenger.
5. Show the system's validation message.

**Expected Result:** Eligible passengers can be selected, and ineligible passengers are prevented from proceeding.

### US04 – Select Standard Seat (5 SP)

**Acceptance Criteria:**
- Available standard seats are displayed.
- Passenger can select an available seat.
- Occupied seats cannot be selected.
- Selected seat is saved against the booking.

**Demonstration Steps:**
1. Open the seat selection page.
2. Display the seat map.
3. Select an available standard seat.
4. Attempt to select an occupied seat.
5. Confirm the selection and display the saved seat.

**Expected Result:** An available standard seat is successfully assigned to the passenger.

### US05 – Complete Check-in and Download Boarding Pass (4 SP)

**Acceptance Criteria:**
- Passenger can complete check-in after meeting the required conditions.
- System displays successful check-in confirmation.
- Passenger can download the boarding pass.
- Boarding pass contains correct passenger and flight details.

**Demonstration Steps:**
1. Open the check-in confirmation page.
2. Complete check-in for the selected passenger.
3. Display the success message.
4. Click Download Boarding Pass.
5. Open the downloaded boarding pass and verify its details.

**Expected Result:** Check-in is completed successfully, and the passenger can download the correct boarding pass.

## 5. Blocked Story Discussion

**Story:** Seat Upgrade with Payment

- The payment-gateway sandbox was unavailable during the sprint.
- The team could not complete the payment integration and validation.
- The story was excluded from the sprint commitment.
- The Scrum Master has escalated the issue to the relevant teams and payment provider.
- The story will be reconsidered after the sandbox is restored and the story meets the Definition of Ready.

The team will not demonstrate a successful real payment flow unless the integration has actually been completed and tested.

## 6. Stakeholder Feedback

The Product Owner and stakeholders provide feedback on the demonstrated functionality.

Example feedback questions:

1. Is the booking retrieval process simple for passengers?
2. Are the flight details displayed clearly?
3. Is the seat selection process easy to understand?
4. Does the boarding pass contain all required information?
5. Are any additional features required?

**Sample feedback for planning purposes:**

- Add a clear message when check-in is successful.
- Improve the visibility of available and occupied seats.
- Consider adding a mobile-friendly boarding pass.

These are illustrative feedback items, not actual stakeholder responses.

## 7. Sprint Review Outcome

| Item | Outcome |
|---|---|
| Sprint Goal | Basic web check-in journey |
| Stories selected | 5 |
| Planned Story Points | 20 |
| Demonstration | Booking retrieval, flight details, passenger selection, standard seat selection and boarding pass |
| Blocked functionality | Paid seat upgrade |
| Feedback | UI improvements and future enhancements to be considered |
| Next Step | Update and reprioritise Product Backlog |

**Conclusion:**

The Sprint Review allows stakeholders to inspect the completed web check-in functionality and provide feedback. The team demonstrates each completed story against its acceptance criteria, discusses the blocked payment-dependent story and uses stakeholder feedback to improve the Product Backlog for the next sprint.