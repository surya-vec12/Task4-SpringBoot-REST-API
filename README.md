# Task 4 – Spring Boot REST API with JPA/Hibernate and MySQL

## Setup
1. Install JDK 17, Maven and MySQL 8.
2. Create database: `CREATE DATABASE employee_db;` (or keep `createDatabaseIfNotExist=true`).
3. Edit `src/main/resources/application.properties`; set your MySQL password.
4. Start MySQL.
5. Run: `mvn spring-boot:run`.

## Postman endpoints
Base URL: `http://localhost:8080/api/employees`
- POST `/` JSON: `{"name":"Surya","email":"surya@example.com","salary":25000}`
- GET `/`
- GET `/{id}`
- PUT `/{id}` with updated JSON
- DELETE `/{id}`

## Architecture
Controller receives HTTP requests; Service contains business logic; Repository extends JpaRepository; Entity maps to the MySQL table. Hibernate creates/updates the table using JPA mapping. For production, replace `ddl-auto=update` with managed database migrations.
