# Task 4 – Backlog Refinement, Story Splitting and Re-estimation

## 1. Objective of Backlog Refinement

Backlog refinement is a meeting where the Product Owner and Scrum Team review upcoming user stories.

The purpose is to:
- Understand the requirements.
- Clarify acceptance criteria.
- Identify dependencies.
- Split oversized user stories.
- Estimate story points.
- Check whether stories are ready for the next sprint.

## 2. Refinement Session Details

| Item | Details |
|---|---|
| Project | Airline Web Check-in Application |
| Meeting | Product Backlog Refinement |
| Participants | Product Owner, Scrum Master, Developers and Testers |
| Duration | 60 minutes |
| Sprint | Next Sprint Planning Preparation |
| Objective | Refine the top five backlog stories |

## 3. Top Five Backlog Stories

The Product Owner presents the following five high-priority stories for refinement.

| ID | User Story | Initial Estimate |
|---|---|---:|
| US06 | As a passenger, I want to upgrade my seat by making an online payment so that I can travel more comfortably. | 13 SP |
| US07 | As a passenger, I want to update my contact details so that the airline can reach me. | 5 SP |
| US08 | As a passenger, I want to cancel my check-in so that I can make changes to my travel plans. | 5 SP |
| US09 | As a passenger, I want to add extra baggage and pay for it so that I can carry additional luggage. | 8 SP |
| US10 | As a passenger, I want to select my meal preference so that my preferred meal is available during the flight. | 3 SP |

**Observation:**

US06 – Seat Upgrade with Payment is an oversized story estimated at 13 Story Points. It includes multiple activities such as displaying upgrade options, calculating prices, processing payments and confirming the upgrade.

The team decides to split it into smaller user stories.

## 4. Splitting the Oversized Story

### Original User Story – US06

As a passenger, I want to upgrade my seat by making an online payment so that I can travel more comfortably.

**Original Estimate: 13 Story Points**

### Split User Stories

| New ID | User Story | Estimate |
|---|---|---:|
| US06A | As a passenger, I want to view available seat-upgrade options so that I can choose an upgrade. | 3 SP |
| US06B | As a passenger, I want to view the upgrade price and applicable taxes so that I understand the total cost. | 3 SP |
| US06C | As a passenger, I want to complete payment for my selected upgrade so that the upgrade can be purchased. | 5 SP |
| US06D | As a passenger, I want to receive upgrade confirmation and an updated seat assignment so that I can verify my purchase. | 2 SP |
| | **Total** | **13 SP** |

**Re-estimation:**

3 + 3 + 5 + 2 = **13 Story Points**

The total estimate remains the same, but the work is now divided into smaller, independently understandable stories.

*Note: The payment-related stories still depend on the payment-gateway sandbox being available. Splitting the story does not remove that dependency.*

## 5. Refinement of the Other Stories

### US07 – Update Contact Details (5 SP)

**Acceptance Criteria:**
- Passenger can edit their contact number and email address.
- System validates the entered details.
- Updated details are saved successfully.
- A confirmation message is displayed.

**Refinement Outcome:** Requirements clarified and estimate retained at 5 SP.

### US08 – Cancel Check-in (5 SP)

**Acceptance Criteria:**
- Passenger can request check-in cancellation.
- System displays a confirmation message before cancellation.
- Check-in status is updated after successful cancellation.
- Passenger receives a cancellation confirmation.

**Refinement Outcome:** Cancellation rules and dependencies must be confirmed with the Product Owner.

### US09 – Add Extra Baggage (8 SP)

**Acceptance Criteria:**
- Passenger can view additional baggage options.
- System displays the applicable charges.
- Passenger can confirm the baggage selection.
- Payment is processed successfully.
- Updated baggage details are displayed.

**Refinement Outcome:** Payment integration dependency identified. Story remains dependent on payment-gateway availability.

### US10 – Select Meal Preference (3 SP)

**Acceptance Criteria:**
- Passenger can view available meal options.
- Passenger can select a preferred meal.
- System saves the selected preference.
- Updated preference is displayed in the booking.

**Refinement Outcome:** Requirements clarified and estimate retained at 3 SP.

## 6. Refinement Session Summary

| Activity | Outcome |
|---|---|
| Stories reviewed | 5 |
| Oversized story identified | US06 – Seat Upgrade |
| Original estimate | 13 SP |
| Number of smaller stories created | 4 |
| Revised estimates | 3 + 3 + 5 + 2 SP |
| Total estimate after splitting | 13 SP |
| Dependencies identified | Payment gateway for seat upgrade and extra baggage |
| Next action | Confirm dependencies and Definition of Ready before sprint planning |

## 7. Expected Outcome

- The team understands the top five backlog stories.
- The oversized seat-upgrade story is split into four smaller stories.
- Acceptance criteria are clarified.
- Story points are estimated.
- Payment-gateway dependencies are documented.
- The backlog is better prepared for the next sprint planning meeting.

**Conclusion:**

The refinement session helps the team prepare upcoming work before sprint planning. The oversized seat-upgrade story is divided into four smaller stories while retaining its total estimate of 13 Story Points. Payment-dependent stories will be considered for a sprint only after their dependencies are available and their Definition of Ready checks are satisfied.