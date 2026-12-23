# Task 2 – Scope Change Impact Analysis

## 1. Business Scenario

The E-Learning Platform team is on Day 6 of a 10-day sprint.

The Product Owner requests a new feature called **Certificate Download** because it is needed for an upcoming product launch.

The feature allows students to download certificates after successfully completing a course.

However, the team has already planned its sprint backlog with 30 Story Points.

## 2. New Requirement

**New User Story:**

As a student, I want to download my course completion certificate so that I can use it as proof of completing the course.

**Acceptance Criteria:**

- Students can download a certificate after completing a course.
- The certificate displays the student's name.
- The certificate displays the course name and completion date.
- Students cannot download certificates for incomplete courses.
- The certificate can be downloaded in PDF format.

## 3. Impact Analysis

The new request may affect the current sprint in the following ways:

| Area | Impact |
|---|---|
| Sprint Scope | Additional work is introduced during the sprint. |
| Development | Developers need time to implement certificate generation. |
| Testing | New test cases are required for certificate generation and download. |
| Sprint Goal | The basic learning experience must not be affected. |
| Team Capacity | The team has already committed to its planned sprint work. |
| Delivery | Existing stories may be delayed if additional work is added without adjustment. |

## 4. What Can Be Swapped Out?

The Scrum Team discusses the new request with the Product Owner.

The team identifies a lower-priority story that has not yet started.

**Example:**

| Story | Priority | Action |
|---|---|---|
| US01 – Student Registration and Login | High | Keep in sprint |
| US02 – Browse Available Courses | High | Keep in sprint |
| US03 – Enrol in a Course | High | Keep in sprint |
| US04 – Watch Course Videos | High | Keep in sprint |
| US05 – Track Course Progress | Medium | Discuss swapping if not started |
| US06 – View Enrolled Courses | Medium | Keep if already in progress |

If US05 has not started and the team confirms that its remaining effort can be exchanged for the certificate feature, the Product Owner and Developers can agree to swap it.

The replacement must be estimated and checked for readiness before the team accepts it.

*Note: This is an illustrative swap. The actual decision depends on remaining effort, dependencies and team capacity.*

## 5. What Must Wait?

The following situations require the certificate feature to wait until a future sprint:

- The team has no remaining capacity.
- The certificate feature is too large or unclear.
- Required certificate-generation APIs or designs are unavailable.
- Adding the feature would put the Sprint Goal at risk.
- No suitable lower-priority work can be exchanged.

If these conditions apply, the Product Owner can prioritise the certificate feature in the Product Backlog for the next sprint.

## 6. How the Sprint Goal Is Protected

The Scrum Team follows these steps:

1. The Product Owner explains the business importance of the certificate feature.
2. The Developers estimate the new work and discuss its impact.
3. The Scrum Team checks the remaining sprint capacity.
4. The Product Owner and Developers negotiate which scope, if any, can be exchanged.
5. The team avoids adding work that would put the Sprint Goal at risk.
6. The Scrum Master facilitates the discussion and helps resolve any impediments.

**Important:** The Sprint Goal remains stable during the sprint. Scope can be clarified and renegotiated with the Product Owner as more is learned.

## 7. Final Decision

**Decision:** Accept the certificate download feature only if the team can exchange it for suitable lower-priority work without endangering the Sprint Goal.

Otherwise, move it to the Product Backlog and consider it for the next sprint.

## 8. Conclusion

The Product Owner's new request is evaluated based on business value, remaining capacity and its impact on the Sprint Goal. The team does not blindly add new work during the sprint. Instead, the Product Owner and Developers negotiate the scope while protecting the original Sprint Goal.