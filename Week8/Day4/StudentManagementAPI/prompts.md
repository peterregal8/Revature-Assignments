# Prompt Log

## Prompt 1 — Read the instructions

**Prompt:** Read `SPEC.md` and `AGENTS.md`. Summarize the required architecture and business rules in no more than 10 bullet points. Do not write code yet.

**Summary:** Identified the Java 17/Spring Boot three-layer architecture (`StudentController`, `StudentService`, `StudentRepository`), in-memory `ArrayList` storage, `Student` fields, REST endpoints, RULE-001–RULE-007, required HTTP statuses, and the integration-test requirements.

**Changes:** No code changes; this prompt requested only a requirements summary.

**Instruction files used:** `SPEC.md` supplied the model fields, endpoints, business rules, statuses, and test criteria. `AGENTS.md` supplied the required architecture, Java/Spring Boot version, constructor injection, in-memory storage, and simplicity constraints.

## Prompt 2 — Generate the application

**Prompt:** Implement the Student Management API strictly according to `SPEC.md` and `AGENTS.md`. Create only the required model, repository, service, and controller classes. Keep the code simple. Do not generate tests yet. Do not add unnecessary files or features.

**Changes:** Added the `Student` model, `StudentRepository`, `StudentService`, and `StudentController`. Implemented the specified endpoints, input validation, case-insensitive email uniqueness, generated IDs, and not-found responses. No tests or extra features were added in this step.

**Instruction files used:** `SPEC.md` defined the endpoint behavior, field constraints, business rules, and response statuses implemented. `AGENTS.md` directed the three-layer design, constructor injection, in-memory `ArrayList`, Java 17/Spring Boot, and beginner-friendly implementation; it also prohibited a database and unnecessary dependencies or patterns.

## Prompt 3 — Generate integration tests

**Prompt:** Generate integration tests for all rules in `SPEC.md`. Follow `AGENTS.md`. Derive expected values only from `SPEC.md`. Include rule IDs in test display names. Test both sides of limits and verify storage remains unchanged after every rejected request. Do not modify production code or weaken assertions. Run the tests and report failures.

**Changes:** Replaced the context-only test scaffold with seven JUnit 5/MockMvc integration tests covering RULE-001–RULE-007, including validation limits, missing IDs, duplicate emails, generated IDs, and storage-state checks after rejected requests. Production code was not modified. The initial test compilation exposed Spring Boot 4 package differences; imports were corrected, and the suite then passed.

**Instruction files used:** `SPEC.md` supplied the rule boundaries, expected HTTP outcomes, and requirements for covering each rule and preserving records on rejection. `AGENTS.md` required JUnit 5/MockMvc integration tests, rule IDs in display names, boundary and storage-state coverage, expected results derived from the specification, and no production changes during a test-only task.

**Test result:** 7 tests run; 7 passed, 0 failed, 0 errors, 0 skipped.