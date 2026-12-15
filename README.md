# GitHub Triage Sandbox

This synthetic integration and evaluation sandbox contains small Java services
for testing GitHub code search, issue-to-code relevance, and future triage
agent evaluations. It uses Java 21 with no external dependencies.

- Login checks input and delegates credential matching to a test function.
- Registration normalizes email addresses and detects duplicates in memory.
- Payments validate USD amounts and return simulated receipts.

The services share input checks and report invalid data with
`ValidationException`. Use only synthetic test inputs. No service contacts
an external system, stores passwords, or transfers money.
