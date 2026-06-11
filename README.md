# Day9 Lombok Bug Tracker API

## Overview
This project is a Spring Boot 3.5.14 application that demonstrates a simple bug-tracking / issue-management API using Spring Web, Spring Data JPA, PostgreSQL, Lombok, and Bean Validation.

The current implementation focuses on loading bug records from the database and exposing them through a REST endpoint.

## What this application does
- Exposes a REST API for bugs
- Uses JPA entities for Bug and Project
- Uses DTOs and a mapper for clean API responses
- Stores data in PostgreSQL
- Uses Lombok to reduce boilerplate code

## Main technologies
- Java 17
- Spring Boot 3.5.14
- Spring Web
- Spring Data JPA
- PostgreSQL
- Lombok
- Spring Validation
- Maven

## Project structure
- src/main/java/com/example/day9lombok
  - controller/BugController.java - REST controller for bug endpoints
  - domain/Bug.java - Bug entity
  - domain/Project.java - Project entity
  - dto/BugRequestDTO.java - input DTO for bug creation
  - dto/BugResponseDTO.java - output DTO for bug response
  - mapper/BugMapper.java - converts entities and DTOs
  - repository/BugRepository.java - JPA repository for bugs
  - repository/ProjectRepository.java - JPA repository for projects
  - service/BugService.java - bug service contract
  - service/BugServiceImpl.java - bug service implementation
- src/main/resources/application.properties - database and app configuration

## API endpoint
Currently, the application exposes the following endpoint:

GET /api/bugs

Example:
http://localhost:8080/api/bugs

This returns a JSON list of bug records.

## Database setup
The application is configured to use PostgreSQL.

1. Create a PostgreSQL database named: issuetrackerdb
2. Update the database credentials in src/main/resources/application.properties if needed:
   - spring.datasource.url
   - spring.datasource.username
   - spring.datasource.password

Default configuration:
- URL: jdbc:postgresql://localhost:5432/issuetrackerdb
- Username: postgres
- Password: root@123

## How to run
1. Make sure Java 17 is installed.
2. Make sure PostgreSQL is running.
3. Open the project folder and run:

   ./mvnw spring-boot:run

4. Open the application in your browser or API client:

   http://localhost:8080

## Notes
- The project uses Hibernate DDL auto-update, so tables will be created/updated automatically.
- The current controller exposes only the bug listing endpoint; the service layer also contains methods for filtering, creating, and updating bugs.
- This project is a learning/demo project that combines REST APIs, JPA, and Lombok.

## Suggested next improvements
- Add POST /api/bugs to create new bug records
- Add PUT /api/bugs/{id} to update bug details
- Add validation error handling for invalid input
- Add project management endpoints
- Add Swagger/OpenAPI documentation
