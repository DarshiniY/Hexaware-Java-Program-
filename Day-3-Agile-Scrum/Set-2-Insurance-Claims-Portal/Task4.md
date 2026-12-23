
# Task 4 - Acceptance Criteria

## US01 - Submit a Claim

### Scenario 1 - Successful Claim Submission

**Given** the customer is logged into the Insurance Claims Portal.

**When** the customer enters the required claim details and submits the form.

**Then** the system should register the claim successfully.

### Scenario 2 - Claim Submission with Missing Details

**Given** the customer is on the claim registration page.

**When** the customer submits the form without entering the required details.

**Then** the system should display a validation message asking the customer to complete the missing fields.

---

## US02 - Enter Claim Details

### Scenario 1 - Enter Valid Claim Details

**Given** the customer is on the claim registration form.

**When** the customer enters a valid policy number, incident date and incident description.

**Then** the system should accept the entered details.

### Scenario 2 - Enter Invalid Claim Details

**Given** the customer is on the claim registration form.

**When** the customer enters an invalid policy number or an invalid incident date.

**Then** the system should display an appropriate validation message.

---

## US03 - View Claim Registration Confirmation

### Scenario 1 - Successful Registration Confirmation

**Given** the customer has successfully submitted a claim.

**When** the system completes the claim registration.

**Then** the system should display a confirmation message with a unique claim reference number.

### Scenario 2 - Registration Failure

**Given** the customer has entered claim details.

**When** the system fails to register the claim.

**Then** the system should display an error message and allow the customer to try again.

---

## 4. Validation Rules

- Policy number must not be empty.
- Incident date must be a valid date.
- Incident date must not be in the future.
- Claim description must not be empty.
- Required fields must be completed before submission.
- A claim reference number should be generated only after successful registration.
