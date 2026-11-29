# Software Testing Semester Project Starter

This repository contains the setup, templates, and initial Java structure for the semester Ticket Booking System project. Use the [Milestone 1 worksheet](docs/guides/MILESTONE_1_WORKSHEET.md) to develop the booking behaviors and record the test evidence.

## Quick start

### Requirements

- Java 17 or later
- Maven 3.9 or later
- Git

Check your installation:

```bash
java -version
mvn -version
git --version
```

Run all tests:

```bash
mvn clean test
```

Generate the optional JaCoCo report:

```bash
mvn clean test jacoco:report
```

The HTML report will be available at `target/site/jacoco/index.html`.



## Important

- Do not commit passwords, tokens, private data, or build output.
- All group members must make meaningful commits from their own accounts.
- AI-assisted work must be reviewed, verified, and disclosed as required by the specification.
- The submitted commit hash must match the assessed repository state.
