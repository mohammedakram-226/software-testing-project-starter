# Ticket Booking System: Software Testing Semester Project

Course: Software Testing (2010031410)

A small event-ticket booking service used to practise unit testing, TDD, mocking (Mockito), model-driven test design, input space partitioning (ISP), pair-wise testing and JUnit 5 parameterized tests. There is no GUI, database, REST API or real external integration; external services are represented by interfaces and mocked in tests.

## Team

| Student | Name |
|---|---|
| Student 1 | Mohammad Akram Mashaqbeh |
| Student 2 | Anas Odeh Bani Ahmad |
| Student 3 | Hasan Mohammad Abdelaziz |

## What is implemented

### Milestone 1: booking workflow and unit testing

`BookingManager` validates a `BookingRequest`, checks whether the event is sold out, attempts payment, and only after a successful payment saves the booking and sends a confirmation. Possible results: `SUCCESS`, `INVALID_REQUEST`, `SOLD_OUT`, `PAYMENT_FAILED`.

`BookingManager` receives its collaborators (`IPaymentGateway`, `INotificationService`, `IEventRepository`) through its constructor, so tests can replace them with Mockito mocks.

### Milestone 2: discounts, model-driven test design and parameterized testing

- `CustomerType` (`NEW`, `REGULAR`, `PREMIUM`).
- `DiscountCalculator` returns a discount percentage from 0 to 15:
  every valid customer gets 5%; newsletter subscribers get +2%; customer-type bonus NEW 0%, REGULAR 3%, PREMIUM 5%; 10 or more orders in the last year gives +5%; the total is capped at 15%.
  It throws `IllegalArgumentException` for a null customer type, a negative order count, and for a NEW customer with 10 or more orders (infeasible combination).
- `BookingRequest` now also carries `customerType`, `totalOrdersInLastYear` and `subscribedToNewsletter`.
- `BookingManager` calculates

  ```
  subtotalInCents      = ticketQuantity * pricePerTicketInCents
  discountInCents      = subtotalInCents * discountPercentage / 100   (integer division)
  finalAmountInCents   = subtotalInCents - discountInCents
  ```

  and passes `finalAmountInCents` to `IPaymentGateway.processPayment(...)`. If the customer information is invalid, `BookingManager` returns `INVALID_REQUEST` without contacting any collaborator. The saved `Booking` stores the discounted amount.

## Project structure

- Production code: `src/main/java/edu/course/booking/`
- Test code: `src/test/java/edu/course/booking/`
- Report and submission templates: `docs/templates/`
- Student guides: `docs/guides/`
- Milestone 1 report source: `docs/milestone1_report_updated.docx`

## Tests

| Test class | Content |
|---|---|
| `BookingManagerTest` | Milestone 1 workflow tests (Mockito) updated for discounted amounts, invalid customer information, and one focused test that the discounted final amount is passed to the payment gateway (505 cents at 7% gives 470 cents). |
| `DiscountCalculatorTest` | Pair-wise parameterized test (6 rows from the ISP model), focused tests (base discount, bonuses, 15% cap, invalid inputs, infeasible NEW with 10 orders) and a 9-versus-10 orders boundary parameterized test. |

The pair-wise model uses three characteristics: customer type (NEW, REGULAR, PREMIUM), order count (less than 0, 0 to 9, 10 or more) and newsletter subscription (true, false). The full model, constraints and coverage argument are in the final report.

## Build and run

Requirements: Java 17 or later, Maven 3.9 or later, Git.

```bash
mvn clean test
```

Optional JaCoCo coverage report:

```bash
mvn clean test jacoco:report
```

The HTML report is written to `target/site/jacoco/index.html`.

## Notes

- Build output (`target/`), credentials and tokens are not committed.
- Generative AI use is declared in the AI Use Log appendix of the final report.
- The submitted commit hash is recorded in `submission-manifest.txt` and in the report.
## Team Contributions – Milestone 2

The Milestone 2 work was completed collaboratively by all three team members.

### Student 1 – Mohammad Akram Mashaqbeh
- Led the Input Space Partitioning (ISP) analysis.
- Identified input characteristics, equivalence classes, and constraints.
- Contributed to implementation and testing.

### Student 2 – Anas Odeh Bani Ahmad
- Led the Pairwise Testing analysis.
- Identified feasible combinations, coverage, and infeasible constraints.
- Contributed to implementation and testing.

### Student 3 – Hasan Mohammad Abdelaziz
- Led the integration of the Milestone 2 implementation.
- Worked on CustomerType, DiscountCalculator, BookingRequest, and BookingManager.
- Contributed to automated tests and README documentation.

### Collaboration Note
The team collaborated using Hassan's laptop. Git commit authorship identifies the account used to create each commit and does not necessarily represent every team member who contributed.
