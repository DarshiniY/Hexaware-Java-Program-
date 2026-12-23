# Task 5 – Sprint Burndown Chart

## 5.1 Introduction

A Sprint Burndown Chart is used to track the remaining work during a sprint. It helps the Scrum team understand whether the sprint work is progressing as planned.

**Sprint Details:**

| Attribute | Details |
|---|---|
| Project | Digital Wallet Application |
| Sprint Duration | 10 Days |
| Original Sprint Backlog | 24 Story Points |
| Day 4 Scope Change | +2 Story Points |
| Revised Sprint Backlog | 26 Story Points |

## 5.2 Daily Completed Story Points

The following table shows the sample daily completed story points during the 10-day sprint.

| Sprint Day | Completed Story Points | Remaining Story Points |
|---|---:|---:|
| Day 1 | 0 | 24 |
| Day 2 | 0 | 24 |
| Day 3 | 3 | 21 |
| Day 4 | 0 | 23 |
| Day 5 | 5 | 18 |
| Day 6 | 5 | 13 |
| Day 7 | 0 | 13 |
| Day 8 | 8 | 5 |
| Day 9 | 0 | 5 |
| Day 10 | 5 | 0 |

**Note:** On Day 4, the team deferred US05 (3 points) and added US09 (5 points). Therefore, the remaining scope increased by 2 points, from 21 to 23.

## 5.3 Burndown Chart

The following chart represents the remaining story points throughout the sprint.

```mermaid
xychart-beta
    title "Digital Wallet - Sprint Burndown Chart"
    x-axis ["D1", "D2", "D3", "D4", "D5", "D6", "D7", "D8", "D9", "D10"]
    y-axis "Remaining Story Points" 0 --> 26
    line [24, 24, 21, 23, 18, 13, 13, 5, 5, 0]
```

## 5.4 Burndown Trend Interpretation

1. **Day 1–Day 2:** No story points were completed because the team was setting up the development environment and starting the implementation.

2. **Day 3:** The team completed 3 story points, reducing the remaining work from 24 to 21 points.

3. **Day 4:** A new Refund-to-Wallet requirement was introduced. The team deferred the transaction history story and added the refund feature. This increased the remaining workload to 23 points.

4. **Day 5–Day 6:** The team completed 10 story points through development and testing activities.

5. **Day 7:** No additional story points were completed because the team was working on integration and resolving technical issues.

6. **Day 8:** The team completed the 8-point transfer functionality, reducing the remaining work to 5 points.

7. **Day 9:** The team focused on final integration and testing, so no additional stories were marked complete.

8. **Day 10:** The remaining 5 story points were completed, and the sprint backlog reached zero remaining points.

## 5.5 Sprint Burndown Analysis

| Metric | Result |
|---|---|
| Original Planned Work | 24 Story Points |
| Revised Sprint Scope | 26 Story Points |
| Total Completed Work | 26 Story Points |
| Remaining Work | 0 Story Points |
| Sprint Duration | 10 Days |
| Sprint Completion | 100% of Revised Scope |

## 5.6 Conclusion

The burndown chart shows that the team successfully completed all 26 story points within the 10-day sprint, including the newly introduced Refund-to-Wallet feature.

The chart also highlights how the Day 4 scope change temporarily increased the remaining workload. Despite this change, the team completed the revised sprint backlog by the end of the sprint.

This demonstrates the importance of continuous progress tracking, team coordination and effective backlog management in Scrum.