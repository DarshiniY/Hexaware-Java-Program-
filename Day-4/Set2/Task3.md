# Task 3 – Impediment Log and Scrum Master Actions

## 1. Impediment Description

During the sprint, the airline web check-in team discovers that the payment-gateway sandbox is unavailable.

The sandbox is required to develop and test the seat-upgrade payment functionality. Because of this issue, the team cannot complete the payment integration or verify the payment flow.

This is an **impediment** because it prevents the team from progressing with the seat-upgrade story.

## 2. Impediment Log

| Field | Details |
|---|---|
| Impediment ID | IMP-01 |
| Description | Payment-gateway sandbox is unavailable. |
| Date Reported | Sprint Day 1 |
| Impact | Blocks development and testing of the seat-upgrade payment story. It may delay the delivery of the feature. |
| Owner | Scrum Master coordinates resolution; payment-gateway provider owns restoration of the sandbox. |
| Priority | High |
| Escalation Path | Scrum Master → Internal Integration/DevOps Team → Payment Gateway Provider Support → Provider Account Manager |
| Expected Resolution | Within 1–2 working days (assumption; subject to provider confirmation). |
| Status | Open – Awaiting sandbox restoration |

## 3. Impact on the Sprint

The unavailable sandbox affects the following activities:

1. Developers cannot complete payment-gateway integration testing.
2. Testers cannot verify successful and failed payment scenarios.
3. The seat-upgrade story cannot meet its acceptance criteria.
4. The sprint delivery may be affected if the dependency is not resolved.

**Impact on Sprint Goal:**

The basic web check-in Sprint Goal can still be achieved because the team has excluded the payment-dependent seat-upgrade story from its 20-point sprint commitment.

## 4. Scrum Master's Actions to Remove the Impediment

The Scrum Master takes the following actions:

### Step 1 – Identify and Record

- Discuss the issue with the development team.
- Understand how the unavailable sandbox affects the seat-upgrade story.
- Record the issue in the impediment log.

### Step 2 – Contact the Internal Team

- Contact the integration or DevOps team.
- Check whether the issue is caused by internal configuration or the external provider.
- Request an estimated restoration time.

### Step 3 – Escalate to the Provider

- Raise a support request with the payment-gateway provider.
- Share the error details and relevant logs.
- Request a priority resolution because the issue affects sprint work.

### Step 4 – Provide a Temporary Workaround

- Ask developers to use a mock payment service or stub for development and non-production testing, if appropriate.
- Continue testing the remaining check-in functionality.
- Do not treat mock payment results as proof that real payment integration works.

### Step 5 – Coordinate with the Product Owner

- Explain the impact of the dependency.
- Keep the seat-upgrade story out of the current sprint commitment.
- Discuss moving it to a future sprint after the sandbox is restored and the story is Ready.

### Step 6 – Monitor and Close

- Follow up with the provider regularly.
- Update the impediment log when new information is received.
- Verify sandbox availability with the development and testing teams.
- Close the impediment only after the team confirms that the dependency is working.

## 5. Communication Plan

| Stakeholder | Communication |
|---|---|
| Development Team | Explain the blocker and discuss alternative work. |
| Scrum Master | Coordinate actions and track progress. |
| Product Owner | Explain the impact and agree on backlog changes. |
| DevOps/Integration Team | Investigate internal configuration and connectivity. |
| Payment Gateway Provider | Restore sandbox access and provide an update. |

## 6. Expected Outcome

- Payment-gateway sandbox becomes available.
- Developers can continue the seat-upgrade integration.
- Testers can verify payment success and failure scenarios.
- The seat-upgrade story can be refined and considered for a future sprint.
- The team continues working on the basic web check-in Sprint Goal without waiting for the external dependency.

**Conclusion:**

The Scrum Master helps the team by identifying, tracking, and escalating the impediment. The Scrum Master coordinates with internal teams and the external provider, while the Product Owner manages backlog priorities. The team continues with other sprint stories so that the overall Sprint Goal is not unnecessarily affected.