# Agent instructions

## Project context

- This repository contains the Orbytek API, built with Java 25 and Spring Boot 4.2.
- The application is at the foundation stage. Do not assume business modules, API endpoints, or local service configuration exist unless they are present in the code.
- The intended architecture is a modular monolith using Spring Modulith. Preserve module boundaries as they are introduced.

## Working in this repository

- Follow the existing Java, Spring Boot, and Maven conventions.
- Keep changes focused and update or add tests for behavior changes.
- Use the Maven Wrapper to build and test. On Windows, run `.\mvnw.cmd test`; on macOS or Linux, run `./mvnw test`.
- Do not add credentials or machine-specific configuration to source control.
- For task-specific reusable workflows, follow the skill scaffold in `.github/skills/`.
