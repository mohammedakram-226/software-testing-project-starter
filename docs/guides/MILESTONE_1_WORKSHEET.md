# Milestone 1 Worksheet — Completion Notes

## Repository and scope

The team repository contains the booking implementation, unit tests, starter examples, report source, and submission guides. The original worksheet and development history are retained in Git at revision `357211f`.

## Booking contracts

- `BookingRequest` holds the submitted fields. `BookingManager` validates requests before invoking collaborators.
- `BookingResult` represents the four outcomes: SUCCESS, INVALID_REQUEST, SOLD_OUT and PAYMENT_FAILED.
- `IPaymentGateway` uses `Optional.empty()` for a failed payment and specifies a nonblank transaction ID on success.
- Booking and payment amounts use `long` to avoid overflow when multiplying ticket quantity by price.

## Behavior and test evidence

| Behavior | Test scope |
| --- | --- |
| M1-US1 successful booking | Correct payment amount, saved booking and confirmation. |
| M1-US2 invalid request | Parameterized invalid inputs and absence of collaborator interactions. |
| M1-US3 sold-out event | Availability check; no payment, save or confirmation. |
| M1-US4 failed payment | Availability and payment checks; no save or confirmation. |

The report identifies the later TDD replay for M1-US1 and M1-US2, including the Red, Green and Refactor commits. The replay is not the original development sequence.

## Submission records

The submission includes the report PDF, repository bundle, manifest and separate AI Use Log PDF. General course instructions and templates remain in the repository.

## Material AI assistance

23 Nov 2026 | ChatGPT Codex | Suggested Java booking contracts, constructor injection and the Mockito fixture | `src/main/java/edu/course/booking/` and `BookingManagerTest.java`.

The supporting report-source appendix and submitted AI Use Log record the retained assistance and verification details.
