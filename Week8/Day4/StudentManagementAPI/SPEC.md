
# Student Management API Specification

## 1. Objective

Develop a simple Spring Boot REST API to manage students.

## 2. Student Fields

| Field | Data Type | Description |
|---|---|---|
| `id` | `Long` | Automatically generated unique identifier |
| `name` | `String` | Student's name |
| `age` | `Integer` | Student's age |
| `email` | `String` | Student's email address |

## 3. API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| `POST` | `/students` | Add a student |
| `GET` | `/students` | Get all students |
| `GET` | `/students/{id}` | Get a student by ID |
| `DELETE` | `/students/{id}` | Delete a student |

## 4. Business Rules

- **RULE-001:** Student name is mandatory and must contain 3–30 characters.
- **RULE-002:** Student age must be between 18 and 60, inclusive.
- **RULE-003:** Student email is mandatory and must contain a valid email address.
- **RULE-004:** Duplicate email addresses are not allowed. Email comparison is case-insensitive.
- **RULE-005:** Student ID must be automatically generated and unique.
- **RULE-006:** If a student ID does not exist, GET and DELETE must return HTTP 404.
- **RULE-007:** An invalid or rejected request must not change existing student records.

## 5. Expected HTTP Status Codes

| HTTP Status Code | Description |
|---|---|
| `201 Created` | Successful student creation |
| `200 OK` | Successful student retrieval |
| `204 No Content` | Successful student deletion |
| `400 Bad Request` | Invalid input |
| `404 Not Found` | Student not found |
| `409 Conflict` | Duplicate email address |

## 6. Testing Requirements

- Write integration tests using **JUnit 5** and **MockMvc**.
- Cover every business rule (RULE-001 through RULE-007).
- Include the corresponding rule ID in each test display name.
- Test minimum and maximum age boundaries.
- Test values immediately outside the allowed age boundaries.
- Verify that rejected requests do not change existing student records.
- Derive all expected results from this specification.
