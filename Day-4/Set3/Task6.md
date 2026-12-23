# Task 6 – How Automation Supports the Definition of Done

## 1. Introduction

Automation helps the development team maintain software quality and ensure that completed user stories meet the Definition of Done (DoD).

In the E-Learning Platform project, automation is used to test code, identify errors and verify that the application can be built successfully.

## 2. Types of Automation

### A. Unit Testing

- Unit tests automatically check individual functions and methods.
- They help developers identify bugs early.
- They verify that the application logic works as expected.

**Example:**

In the E-Learning Platform, unit tests can verify:
- Student registration validation.
- Course enrolment calculations.
- Course progress updates.

**Benefit:** Ensures individual components work correctly before integration.

### B. Code Linting

- Linting automatically checks source code for coding errors and style issues.
- It helps maintain consistent coding standards.
- It identifies potential problems before code is merged.

**Example:**

Tools such as ESLint can check JavaScript and React code for:
- Syntax-related issues.
- Unused variables.
- Coding style violations.
- Potential programming mistakes.

**Benefit:** Improves code quality and consistency.

### C. CI/CD Pipeline

CI/CD stands for Continuous Integration and Continuous Delivery or Deployment.

A CI/CD pipeline automatically performs tasks whenever developers push code changes.

Typical pipeline steps:

1. Developer pushes code to GitHub.
2. Pipeline starts automatically.
3. Application dependencies are installed.
4. Code is compiled or built.
5. Unit tests are executed.
6. Linting and quality checks are performed.
7. Build results are reported.
8. Code is prepared for deployment after all required checks pass.

**Benefit:** Detects integration problems early and reduces manual errors.

## 3. How Automation Supports Definition of Done

| DoD Requirement | Automation Support |
|---|---|
| Code is implemented | Build pipeline checks compilation and build success. |
| Unit tests are passed | Automated unit tests verify application logic. |
| Code quality is maintained | Linting checks coding standards. |
| Integration is successful | Pipeline can execute integration tests. |
| Build is successful | CI/CD pipeline verifies that the application builds correctly. |
| Defects are addressed | Automated tests help identify regressions. |

## 4. Example in the E-Learning Platform

Consider the user story:

**As a student, I want to enrol in a course so that I can start learning.**

The Definition of Done may require:

- Course enrolment functionality is implemented.
- Required unit tests pass.
- API integration tests pass.
- Code linting checks pass.
- Application build succeeds.
- Acceptance criteria are verified.
- Code review is completed.

Automation helps verify the technical requirements consistently.

However, stakeholder acceptance and manual usability checks may still be necessary.

## 5. Conclusion

Automation supports the Definition of Done by making testing, code quality checks and build verification faster and more reliable. Unit testing checks application logic, linting maintains coding standards, and CI/CD pipelines automatically validate code changes. These practices help the team deliver reliable and high-quality software at the end of every sprint.