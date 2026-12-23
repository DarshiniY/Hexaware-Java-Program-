# Task 2 – Sprint Goal, Story Selection and Definition of Ready

## 1. Sprint Goal

**Sprint Goal:**

Enable passengers to complete the basic web check-in process by retrieving their booking, viewing flight details, selecting a standard seat, completing check-in, and downloading their boarding pass.

The team will focus on delivering the basic check-in journey without depending on the unavailable payment-gateway sandbox.

## 2. Selected User Stories

Based on the estimated team commitment of **20 Story Points** from Task 1, the following stories are selected for this sprint.

| ID | User Story | Story Points |
|---|---|---:|
| US01 | As a passenger, I want to retrieve my booking using my PNR and surname so that I can access my flight details. | 3 |
| US02 | As a passenger, I want to view my booking and flight details so that I can verify my journey information. | 3 |
| US03 | As a passenger, I want to select passengers for check-in so that I can check in the required travellers. | 5 |
| US04 | As a passenger, I want to select an available standard seat so that I can choose where I sit. | 5 |
| US05 | As a passenger, I want to complete check-in and download my boarding pass so that I can use it for boarding. | 4 |
| | **Total** | **20** |

**Blocked story – Not selected:**

- **Seat Upgrade with Payment:** Passengers should be able to upgrade their seats by making a payment.
- This story is excluded from the current sprint because the payment-gateway sandbox is unavailable.
- It can be reconsidered in the next sprint after the dependency is resolved.

## 3. Definition of Ready (DoR) Checklist

Definition of Ready is a checklist agreed by the team to confirm that a user story has enough information to start development.

The team uses the following checks:

- [ ] User story is clearly written.
- [ ] Acceptance criteria are defined.
- [ ] Product Owner has prioritised the story.
- [ ] Dependencies are identified and available.
- [ ] Required UI designs and API details are available.
- [ ] Test data and development environment are available.
- [ ] Story is estimated by the team.
- [ ] Story is small enough to complete within the sprint.

## 4. DoR Check for Each Selected Story

### US01 – Retrieve Booking (3 Story Points)

**Acceptance Criteria:**
- Passenger can enter a valid PNR and surname.
- System displays the matching booking.
- An error message appears for invalid booking details.

**DoR Check:**

- [x] User story is clear.
- [x] Acceptance criteria are defined.
- [x] Product Owner has prioritised the story.
- [x] Booking retrieval API dependency is identified and available.
- [x] Required UI design is available.
- [x] Test booking details are available.
- [x] Story is estimated.
- [x] Story is small enough for the sprint.

**Status: Ready**

### US02 – View Booking Details (3 Story Points)

**Acceptance Criteria:**
- Passenger can view flight number and travel date.
- Passenger can view departure and arrival details.
- Passenger details are displayed correctly.

**DoR Check:**

- [x] User story is clear.
- [x] Acceptance criteria are defined.
- [x] Product Owner has prioritised the story.
- [x] Booking data dependency is identified.
- [x] Required UI design is available.
- [x] Test data is available.
- [x] Story is estimated.
- [x] Story is small enough for the sprint.

**Status: Ready**

### US03 – Select Passengers for Check-in (5 Story Points)

**Acceptance Criteria:**
- Passenger can view travellers included in the booking.
- Passenger can select eligible travellers for check-in.
- System prevents selection of ineligible travellers.

**DoR Check:**

- [x] User story is clear.
- [x] Acceptance criteria are defined.
- [x] Product Owner has prioritised the story.
- [x] Passenger eligibility rules are clarified.
- [x] Required UI design and API details are available.
- [x] Test passenger data is available.
- [x] Story is estimated.
- [x] Story is small enough for the sprint.

**Status: Ready**

### US04 – Select Standard Seat (5 Story Points)

**Acceptance Criteria:**
- Passenger can view the available standard seats.
- Passenger can select an available seat.
- System prevents selection of an already occupied seat.
- Selected seat is saved against the passenger's booking.

**DoR Check:**

- [x] User story is clear.
- [x] Acceptance criteria are defined.
- [x] Product Owner has prioritised the story.
- [x] Seat availability dependency is identified and available.
- [x] Seat map design and API details are available.
- [x] Test seat data is available.
- [x] Story is estimated.
- [x] Story is small enough for the sprint.

**Status: Ready**

*Note: This story covers standard seat selection only. Paid seat upgrades are excluded because they require the unavailable payment sandbox.*

### US05 – Complete Check-in and Download Boarding Pass (4 Story Points)

**Acceptance Criteria:**
- Passenger can complete check-in after meeting the required conditions.
- System displays a successful check-in confirmation.
- Passenger can download the boarding pass.
- Boarding pass contains correct passenger and flight details.

**DoR Check:**

- [x] User story is clear.
- [x] Acceptance criteria are defined.
- [x] Product Owner has prioritised the story.
- [x] Check-in service dependency is identified and available.
- [x] Boarding pass format is agreed.
- [x] Test booking data is available.
- [x] Story is estimated.
- [x] Story is small enough for the sprint.

**Status: Ready**

## 5. Sprint Planning Outcome

| Item | Outcome |
|---|---|
| Team capacity | 268.8 productive hours |
| Planned commitment | 20 Story Points (provisional estimate) |
| Selected stories | 5 |
| Stories meeting DoR | 5 |
| Blocked story | Seat Upgrade with Payment |
| Sprint focus | Basic passenger web check-in |

**Conclusion:**

The team selected five user stories worth 20 Story Points for the sprint. All selected stories meet the team's Definition of Ready checklist. The payment-dependent seat-upgrade story is excluded until the payment-gateway sandbox becomes available.

The 20-point commitment is an illustrative planning assumption and should be checked against the team's historical velocity before final commitment.