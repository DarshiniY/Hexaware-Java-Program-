# Task 4 – Mid-Sprint Change and Backlog Reprioritisation

## 4.1 Business Scenario

On Day 4 of the 10-day sprint, the business requests a new feature called **Refund-to-Wallet**.

This feature allows users to receive refunded money directly into their digital wallet when a payment or transaction is cancelled or refunded.

Since the team is already working on the planned sprint backlog, the new requirement must be evaluated and prioritised without overloading the team.

## 4.2 New User Story

**Story ID: US09 – Refund-to-Wallet**

**User Story:**

As a user, I want refunded money to be credited directly to my digital wallet so that I can use the refunded amount for future transactions.

**Acceptance Criteria:**

1. Users should receive refunds directly into their wallet.
2. The refunded amount should be added to the available wallet balance.
3. A refund transaction record should be created.
4. Users should be able to view refund details in their transaction history.
5. Duplicate refunds should be prevented.
6. The refund process should handle failed transactions properly.

**Story Point Estimate: 5**

**Priority: High**

## 4.3 Backlog Reprioritisation

The Product Owner reviews the new requirement and discusses its impact with the Developers.

Since the refund feature has high business priority, the team agrees to include it in the current sprint by deferring the lower-priority transaction history feature.

| Story ID | User Story | Previous Priority | Updated Priority | Decision |
|---|---|---|---|---|
| US01 | User Registration and Login | High | High | Retained |
| US02 | View Wallet Balance | High | High | Retained |
| US03 | Add Money to Wallet | High | High | Retained |
| US04 | Transfer Money | High | High | Retained |
| US05 | View Transaction History | Medium | Medium | Deferred |
| US09 | Refund-to-Wallet | New | High | Added |

## 4.4 Added and Removed Stories

| Category | Story ID | Description |
|---|---|---|
| Added | US09 | Refund-to-Wallet feature |
| Removed from current sprint | US05 | View Transaction History |

**Reason for Change:**

The refund-to-wallet feature is considered more important for business operations and customer satisfaction. Therefore, the team decides to defer the transaction history feature to a future sprint.

## 4.5 Revised Sprint Backlog

| Story ID | User Story | Story Points |
|---|---|---:|
| US01 | User Registration and Login | 5 |
| US02 | View Wallet Balance | 3 |
| US03 | Add Money to Wallet | 5 |
| US04 | Transfer Money | 8 |
| US09 | Refund-to-Wallet | 5 |
| | **Total** | **26** |

**Original Sprint Backlog:** 24 Story Points

**Revised Sprint Backlog:** 26 Story Points

The revised workload is 26 story points. The Product Owner and Developers must review the impact on the Sprint Goal and remaining capacity before accepting the change. The team must not assume that the additional work can automatically be completed within the sprint.

## 4.6 Who Makes the Decision?

| Scrum Role | Responsibility |
|---|---|
| Product Owner | Prioritises the Product Backlog and communicates the business value of the new requirement. |
| Scrum Master | Facilitates discussion and helps the team manage the change without disrupting Scrum practices. |
| Developers | Estimate the new work and decide how to adjust the Sprint Backlog while maintaining quality. |
| Stakeholders | Explain business needs and provide feedback on the new feature. |

**Decision:**

The Product Owner is responsible for Product Backlog ordering. However, the Product Owner cannot unilaterally force additional work into the Sprint. The Product Owner and Developers negotiate the scope, and the Developers adapt the Sprint Backlog.

## 4.7 Outcome

- A new Refund-to-Wallet user story (US09) was added.
- The lower-priority transaction history story (US05) was deferred.
- The sprint backlog was revised based on business priority.
- The Product Owner and Developers discussed the impact of the change.
- The Scrum Master facilitated the discussion.
- The team reviewed the revised scope against the Sprint Goal and remaining capacity.