# Task 6 – Sprint Retrospective and DevOps Pipeline Mapping

## 6.1 Sprint Retrospective

A Sprint Retrospective is conducted at the end of the sprint to review the team's performance, identify improvements and plan actions for the next sprint.

**Sprint Details:**

| Attribute | Details |
|---|---|
| Project | Digital Wallet Application |
| Sprint | Sprint 1 |
| Sprint Duration | 10 Days |
| Team Size | 5 Developers |
| Sprint Goal | Develop the core Digital Wallet functionalities |

### What Went Well?

1. The team completed the planned core wallet functionalities.
2. Developers collaborated effectively during frontend and backend integration.
3. Daily stand-up meetings helped identify blockers early.
4. The team successfully adapted to the new Refund-to-Wallet requirement.
5. The team maintained communication and completed testing activities.

### What Needs Improvement?

1. API integration between frontend and backend needs to be completed earlier.
2. Database configuration issues should be identified during the initial development stage.
3. Task estimation needs to consider unexpected changes.
4. Testing should be performed continuously instead of waiting until the end of development.
5. Better coordination is needed when handling mid-sprint requirement changes.

## 6.2 Retrospective Action Items

Based on the retrospective discussion, the team identified the following action items for the next sprint.

| Action ID | Improvement Action | Owner | Expected Result |
|---|---|---|---|
| AI01 | Conduct early API integration testing and share API documentation with the frontend team. | Developer 2 | Reduce integration delays. |
| AI02 | Perform continuous testing during development and resolve defects before code review. | Developer 4 | Improve code quality and reduce last-minute defects. |

## 6.3 Definition of Done (DoD)

Definition of Done is a set of quality standards that a user story must satisfy before it can be considered complete.

The team agrees on the following Definition of Done:

1. All required functionality is implemented according to the acceptance criteria.
2. Code follows the project's coding standards.
3. The application builds successfully without errors.
4. Unit tests and integration tests pass successfully.
5. No critical or high-severity defects remain open.
6. Code review is completed and approved.
7. Code is successfully merged into the main development branch.
8. Technical documentation is updated wherever required.

## 6.4 Definition of Done – Build Pipeline Mapping

The Definition of Done is integrated into the software build pipeline to ensure that every completed user story meets the required quality standards.

| Pipeline Stage | Activities | Definition of Done Criteria |
|---|---|---|
| Build | Compile the application and resolve build errors. | Application builds successfully without errors. |
| Test | Execute unit tests, integration tests and functional tests. | All required tests pass and critical defects are resolved. |
| Review | Review code quality, coding standards and security-related changes. | Code review is completed and approved. |
| Merge | Merge the approved code into the main development branch. | Code is successfully merged without conflicts and is ready for further integration. |

### Pipeline Flow

```mermaid
flowchart TD
    A[Developer Commits Code] --> B[Build]
    B --> C{Build Successful?}
    C -- No --> D[Fix Build Errors]
    D --> B
    C -- Yes --> E[Automated Testing]
    E --> F{Tests Passed?}
    F -- No --> G[Fix Defects]
    G --> B
    F -- Yes --> H[Code Review]
    H --> I{Review Approved?}
    I -- No --> J[Make Required Changes]
    J --> H
    I -- Yes --> K[Merge to Main Branch]
    K --> L[Definition of Done Satisfied]
```

## 6.5 Half-Page Pipeline Mapping Explanation

The Digital Wallet development team follows a build pipeline to ensure that every completed feature satisfies the Definition of Done.

**Build:** Whenever a developer commits code, the application is compiled and the build process checks for errors. The code must build successfully before moving to the next stage.

**Test:** Automated unit tests and integration tests are executed to verify the functionality. All required tests must pass, and critical defects must be resolved.

**Review:** The development team performs code reviews to verify coding standards, code quality and security-related changes. Approval is required before merging.

**Merge:** After successful testing and code review, the approved code is merged into the main development branch. Merge conflicts must be resolved, and the final build must remain successful.

By following these stages, the team ensures that the code is properly implemented, tested, reviewed and integrated before considering a user story complete.

## 6.6 Final Outcome

- The team reviewed its sprint performance.
- Strengths and improvement areas were identified.
- Two improvement actions were assigned to responsible team members.
- The Definition of Done was established.
- The DoD criteria were mapped to the Build, Test, Review and Merge stages.
- The build pipeline helps maintain software quality and supports continuous integration.