# Issue Tracker ORM

A Spring Boot REST API for managing software project issues (bugs), projects, and users using Spring Data JPA and PostgreSQL.

## Features

* Manage Bugs
* Manage Projects
* Manage Users
* JPA Entity Relationships

  * One Project → Many Bugs
  * One User → Many Assigned Bugs
* PostgreSQL Database Integration
* RESTful API Architecture

## Technologies Used

* Java 17
* Spring Boot 3
* Spring Data JPA
* PostgreSQL
* Maven
* Hibernate

## Project Structure

```text
src/main/java
│
├── controller
│   └── BugController
│
├── domain
│   ├── Bug
│   ├── Project
│   └── User
│
├── repository
│   ├── BugRepository
│   ├── ProjectRepository
│   └── UserRepository
│
├── service
│   └── BugService
│
└── IssueTrackerOrmApplication
```

## Database Configuration

Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/issuetrackerdb
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## Entity Relationships

### Bug

* Belongs to one Project
* Assigned to one User

### Project

* Contains multiple Bugs

### User

* Can be assigned multiple Bugs

## API Endpoints

### Get All Bugs

```http
GET /api/bugs
```

### Sample Response

```json
[
  {
    "id": 1,
    "title": "Login Error",
    "description": "Unable to login with valid credentials",
    "status": "OPEN"
  }
]
```

## Running the Project

### Clone Repository

```bash
git clone https://github.com/your-username/IssueTrackerORM.git
cd IssueTrackerORM
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

or

```bash
java -jar target/IssueTrackerORM-0.0.1-SNAPSHOT.jar
```

## Database Tables

Hibernate automatically creates:

```text
users
project
bug
```

The `bug` table contains:

```text
id
title
description
status
project_id
assigned_to
```

## Future Enhancements

* CRUD Operations for Bugs
* CRUD Operations for Projects
* CRUD Operations for Users
* DTO Layer
* Exception Handling
* Validation
* JWT Authentication & Authorization
* Swagger/OpenAPI Documentation

## Author

Nigesh

## License

This project is developed for learning Spring Boot, JPA, and PostgreSQL.
