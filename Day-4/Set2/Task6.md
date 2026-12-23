# Task 6 – Asynchronous Stand-up for a Distributed Team

## 1. Objective

The Airline Web Check-in team has members working in two different time zones.

Because everyone may not be available at the same time, the team conducts an asynchronous stand-up through a shared communication platform such as Microsoft Teams or Slack.

The purpose is to share daily progress, communicate plans and identify blockers without requiring everyone to attend a live meeting.

## 2. Team Time Zones

For this simulation, the team members are located in:

- India – Indian Standard Time (IST, UTC +5:30)
- Coordinated Universal Time (UTC)

**Daily update window:**

Team members post their updates by 10:00 AM IST (04:30 AM UTC).

The Scrum Master reviews the updates and contacts members if any blocker needs immediate discussion.

## 3. Asynchronous Stand-up Format

Each team member answers three questions:

1. What did I complete yesterday?
2. What will I work on today?
3. Do I have any blockers?

## 4. Sample Asynchronous Stand-up

**Date:** Sprint Day 4

**Platform:** Microsoft Teams – Airline Check-in Project Channel

### Team Member 1 – Backend Developer (IST)

**Yesterday:**
- Completed the booking retrieval API.
- Tested the API using Postman.

**Today:**
- Work on displaying booking details.
- Fix the API validation issues.

**Blockers:**
- No blockers.

### Team Member 2 – Frontend Developer (UTC)

**Yesterday:**
- Completed the booking retrieval page UI.
- Connected the booking page with the backend API.

**Today:**
- Work on the passenger selection screen.
- Improve the error messages.

**Blockers:**
- Waiting for the latest passenger eligibility API response format.

### Team Member 3 – Integration Developer (IST)

**Yesterday:**
- Investigated the payment-gateway sandbox issue.
- Coordinated with the internal integration team.

**Today:**
- Follow up with the payment provider.
- Continue development using a mock payment service where appropriate.

**Blockers:**
- Payment-gateway sandbox is still unavailable.

### Team Member 4 – Tester (UTC)

**Yesterday:**
- Tested booking retrieval with valid and invalid PNR details.
- Reported two validation defects.

**Today:**
- Retest the booking retrieval fixes.
- Prepare test cases for passenger selection.

**Blockers:**
- Waiting for the latest build containing the fixes.

### Team Member 5 – Frontend Developer (IST)

**Yesterday:**
- Completed the initial standard seat map UI.
- Added seat availability indicators.

**Today:**
- Connect the seat map with the seat availability API.
- Test seat selection.

**Blockers:**
- No blockers.

### Team Member 6 – Scrum Master (IST)

**Yesterday:**
- Recorded the payment-gateway sandbox issue.
- Escalated the issue to the internal integration team.

**Today:**
- Follow up with the payment provider.
- Review the team's daily updates.
- Help resolve any new impediments.

**Blockers:**
- Waiting for confirmation about sandbox restoration.

## 5. Scrum Master's Follow-up Actions

After reviewing the updates, the Scrum Master takes the following actions:

1. Contacts the backend developer to clarify the passenger eligibility API response format.
2. Coordinates with the team to provide the latest build to the tester.
3. Follows up with the payment provider regarding sandbox restoration.
4. Updates the impediment log.
5. Arranges a short discussion with the relevant members if a blocker cannot be resolved through messages.

The Scrum Master ensures that blockers are addressed without making the asynchronous stand-up unnecessarily lengthy.

## 6. Asynchronous Stand-up vs Live Stand-up

| Comparison | Asynchronous Stand-up | Live Stand-up |
|---|---|---|
| Communication | Written updates | Real-time discussion |
| Timing | Members post within an agreed window | Everyone joins at a fixed time |
| Time zones | Suitable for distributed teams | Difficult when time zones differ |
| Flexibility | Members can update when available | Members must attend at the scheduled time |
| Interaction | Replies and follow-up messages | Immediate discussion |
| Blocker resolution | May require additional discussion | Can be discussed immediately |
| Documentation | Updates are recorded in the channel | Notes may need to be recorded separately |
| Meeting duration | No common meeting required | Usually around 15 minutes |

## 7. Advantages and Disadvantages

### Asynchronous Stand-up

**Advantages:**
- Supports team members working in different time zones.
- Reduces scheduling conflicts.
- Provides written progress updates.
- Allows members to respond at convenient times.

**Disadvantages:**
- Blockers may take longer to resolve.
- Misunderstandings may occur through written messages.
- Team interaction may be reduced.

### Live Stand-up

**Advantages:**
- Immediate communication.
- Quick clarification of problems.
- Better real-time collaboration.
- Helps the team stay connected.

**Disadvantages:**
- Requires everyone to be available at the same time.
- Time-zone differences create scheduling difficulties.
- Discussions can become longer than necessary.

## 8. Recommended Approach

For the distributed Airline Web Check-in team, an asynchronous stand-up is suitable because members work in IST and UTC.

The team can share daily updates through Microsoft Teams or Slack.

If a critical blocker is reported, the Scrum Master can arrange a short focused meeting with the relevant members instead of waiting for the next stand-up.

**Conclusion:**

The asynchronous stand-up helps distributed team members communicate their progress, plans and blockers without attending a common meeting. It provides flexibility and written records, while live discussions can be arranged when immediate problem-solving is required.