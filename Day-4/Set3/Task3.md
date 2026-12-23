# Task 3 – Stand-up Statements and Scrum Master Follow-up

## 1. Business Scenario

During the E-Learning Platform sprint, a developer is working on the course enrolment functionality.

However, the developer cannot continue because the required API contract has not been provided by the backend integration team.

The issue is reported during the daily stand-up.

## 2. Developer's Stand-up Statements

**Developer:**

**1. What did I complete yesterday?**
- Completed the frontend design for the course enrolment page.
- Created the initial API integration code.
- Tested the page using sample data.

**2. What will I work on today?**
- Integrate the course enrolment API.
- Handle successful and unsuccessful enrolment responses.
- Test the enrolment process.

**3. Are there any blockers?**
- I am blocked because the API contract for course enrolment has not been shared.
- I need the endpoint details, request format, response format and error codes to continue the integration.

## 3. Scrum Master's Follow-up Actions

The Scrum Master takes the following actions to help remove the impediment.

### Step 1 – Understand the Blocker

- Discuss the missing API contract with the developer.
- Identify exactly which API details are required.
- Understand how long the issue has been blocking development.

### Step 2 – Contact the Backend Team

- Contact the backend development team.
- Request the API contract and integration documentation.
- Clarify the expected endpoint, request parameters and response structure.

### Step 3 – Coordinate Between Teams

- Arrange a short discussion between frontend and backend developers.
- Ensure both teams agree on the API request and response format.
- Help resolve any communication gaps.

### Step 4 – Provide a Temporary Workaround

- Ask the frontend developer to use a mock API response for UI development and non-production testing.
- Continue working on validation and error-handling logic where possible.
- Replace the mock response with the actual API once it becomes available.

### Step 5 – Monitor the Resolution

- Follow up with the backend team.
- Track the issue in the impediment log.
- Check whether the developer can resume integration work.

## 4. Impediment Log

| Field | Details |
|---|---|
| Impediment ID | IMP-02 |
| Description | Course enrolment API contract is missing. |
| Impact | Frontend developer cannot complete API integration. |
| Owner | Scrum Master coordinates resolution; backend team provides the contract. |
| Priority | High |
| Escalation Path | Scrum Master → Backend Team Lead → Technical Lead |
| Expected Resolution | Within one working day (assumption). |
| Status | Open – Awaiting API contract |

## 5. Expected Outcome

- Backend team shares the API contract.
- Frontend and backend developers agree on the integration format.
- Developer resumes API integration.
- Course enrolment functionality can be tested.
- The impediment is closed after successful integration is verified.

## 6. Conclusion

The developer communicates the blocker clearly during the daily stand-up. The Scrum Master follows up with the backend team, coordinates communication and helps the developer continue other work using mock API responses where appropriate.

The Scrum Master does not solve the technical issue alone but helps the team remove the impediment so that sprint progress can continue.