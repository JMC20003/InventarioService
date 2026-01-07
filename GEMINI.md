# Project Context: Inventario

## Overview
**Inventario** is a Java-based Spring Boot application designed for inventory management (implied by the name). It is built using Maven and targets Java 17.

## Tech Stack
- **Language:** Java 17
- **Framework:** Spring Boot 4.0.1
- **Build Tool:** Maven (Wrapper included: `mvnw`)
- **Database:** PostgreSQL (Driver included, configuration pending)
- **ORM:** Spring Data JPA
- **Web:** Spring MVC
- **Utilities:** Lombok

## Project Structure
- `src/main/java/com/bittecsoluciones/Inventario/InventarioApplication.java`: Main entry point of the application.
- `src/main/resources/application.properties`: Configuration file. Currently contains application name.
- `pom.xml`: Maven project object model, defining dependencies and build plugins.

## Building and Running

### Prerequisites
- Java 17 SDK installed.
- Maven (optional, can use `./mvnw`).
- PostgreSQL database (if running with active DB connection).

### Commands
Use the provided Maven Wrapper (`mvnw`) for consistent build environments.

**Build the project:**
```bash
./mvnw clean install
```

**Run the application:**
```bash
./mvnw spring-boot:run
```

**Run tests:**
```bash
./mvnw test
```

## Development Notes
- **Lombok:** The project uses Lombok to reduce boilerplate. Ensure your IDE has the Lombok plugin installed and annotation processing enabled.
- **Database Configuration:** The `application.properties` file is currently minimal. You will likely need to configure `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` to connect to a local PostgreSQL instance.
