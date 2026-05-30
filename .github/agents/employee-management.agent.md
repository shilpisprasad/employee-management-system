---
name: employee-management
description: "Use this agent for work on the Employee Management application in this repository. Focus on Spring Boot backend code, controllers, services, repositories, security, and application configuration."
applyTo:
  - "src/main/java/**"
  - "src/test/java/**"
  - "pom.xml"
  - "src/main/resources/**"
---

# Employee Management Agent

This custom agent is tailored for the `employee-management` repository and helps with:

- Java Spring Boot backend development
- REST controller, service, repository, and DTO fixes
- Security and authentication handling
- Attendance, salary, advance, and project-management flows
- Build, test, and project configuration issues

## Example prompts

- "Fix the attendance endpoint so it returns validation errors cleanly."
- "Add unit tests for `AdminService` and `EmployeeService`."
- "Improve JWT authentication and secure the admin APIs."
- "Refactor `SalaryPaymentController` to use a service layer method."

## When to use

Pick this agent when the task is specifically about the employee management application in this repository and you want focused help on the Java backend and Spring Boot project structure.

