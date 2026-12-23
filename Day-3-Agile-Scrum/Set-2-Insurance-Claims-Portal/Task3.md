
# Task 3 - INVEST Review

## 1. INVEST Principles

| Principle | Meaning |
|---|---|
| Independent | A story should be developed independently. |
| Negotiable | Details can be discussed and changed. |
| Valuable | A story should provide value to the customer. |
| Estimable | The team should be able to estimate the effort. |
| Small | A story should be small enough to complete in a sprint. |
| Testable | A story should have clear conditions for testing. |

## 2. INVEST Review of User Stories

| Story ID | Independent | Negotiable | Valuable | Estimable | Small | Testable |
|---|---|---|---|---|---|---|
| US01 | Yes | Yes | Yes | Yes | Yes | Yes |
| US02 | Yes | Yes | Yes | Yes | Yes | Yes |
| US03 | Yes | Yes | Yes | Yes | Yes | Yes |
| US04 | Yes | Yes | Yes | Yes | No | Yes |
| US05 | Yes | Yes | Yes | Yes | Yes | Yes |
| US06 | Yes | Yes | Yes | Yes | Yes | Yes |
| US07 | Yes | Yes | Yes | Yes | Yes | Yes |
| US08 | Yes | Yes | Yes | Yes | Yes | Yes |
| US09 | Yes | Yes | Yes | Yes | Yes | Yes |
| US10 | Yes | Yes | Yes | Yes | No | Yes |
| US11 | Yes | Yes | Yes | Yes | Yes | Yes |
| US12 | Yes | Yes | Yes | Yes | Yes | Yes |

## 3. Stories That Are Too Large

### US04 - Upload Supporting Documents

The story may involve different document types, file formats and size restrictions. Therefore, it needs to be divided into smaller stories.

### US10 - Receive Claim Status Notifications

The story covers multiple claim status updates and notifications. Therefore, it needs to be divided into smaller stories.

## 4. Splitting Large Stories Vertically

### Original US04 - Upload Supporting Documents

As a customer, I want to upload supporting documents so that the insurance company can verify my claim.

**Split stories:**

**US13 - Upload Identity Proof**

As a customer, I want to upload my identity proof so that the insurance company can verify my identity.

**US14 - Upload Incident Proof**

As a customer, I want to upload incident-related proof so that the insurance company can verify the incident.

### Original US10 - Receive Claim Status Notifications

As a customer, I want to receive notifications when my claim status changes so that I stay informed about its progress.

**Split stories:**

**US15 - Receive Claim Review Notification**

As a customer, I want to receive a notification when my claim moves to review so that I know it is being processed.

**US16 - Receive Claim Rejection Notification**

As a customer, I want to receive a notification when my claim is rejected so that I understand the decision.

## 5. Final Result

- Original user stories: 12
- Stories split: 2
- Additional stories: 4
- Final user stories: 16

The stories are now divided into smaller customer-focused functionalities, making them easier to estimate, develop and test.
