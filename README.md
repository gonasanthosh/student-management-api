# Student Management API

A containerized RESTful backend application for managing student records, built using Java 21, Spring Boot, Spring Data JPA, PostgreSQL and Docker.

The project demonstrates layered backend architecture, REST API development, database persistence, automated testing, containerization and application health monitoring.

## Features

- CRUD operations for student records
- RESTful API design
- Layered Controller-Service-Repository architecture
- DTO-based request and response handling
- Input validation and centralized exception handling
- PostgreSQL database integration using Spring Data JPA and Hibernate
- Externalized application configuration
- Multi-stage Docker builds
- Docker Compose-based application orchestration
- Persistent database storage using Docker volumes
- Application and database health checks
- Unit testing using JUnit and Mockito
- PostgreSQL integration testing using Testcontainers
- Container resource limits and log rotation

## Technology Stack

| Category | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot |
| Build Tool | Maven |
| Database | PostgreSQL 18 |
| ORM | Spring Data JPA, Hibernate |
| Containerization | Docker |
| Orchestration | Docker Compose |
| Testing | JUnit 5, Mockito, Testcontainers |
| Monitoring | Spring Boot Actuator |
| Version Control | Git, GitHub |

## Architecture

The application follows a layered architecture:

HTTP Client → Spring Boot Controller → Service → Repository → Hibernate/JDBC → PostgreSQL

The Spring Boot application and PostgreSQL database run in separate containers connected through a Docker bridge network. PostgreSQL data is stored in a persistent named volume.

## Prerequisites

To run the containerized application:

- Docker
- Docker Compose

To run automated tests locally:

- Java 21
- Docker
- Maven or the included Maven Wrapper

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/gonasanthosh/student-management-api.git
cd student-management-api
```

### 2. Configure environment variables

Create a `.env` file using `.env.example` as a reference.

For Windows PowerShell:

```powershell
Copy-Item .env.example .env
```

For Linux or macOS:

```bash
cp .env.example .env
```

Configure the database credentials in `.env`.

```dotenv
DB_USER=student_user
DB_PASSWORD=your_password_here
DB_NAME=student_db
DB_HOST_PORT=5435
APP_PORT=8080
```

Replace the example password before starting the application. Do not commit the `.env` file.

### 3. Build and start the application

```bash
docker compose up -d --build
```

### 4. Verify container status

```bash
docker compose ps
```

### 5. Verify application health

```text
http://localhost:8080/actuator/health
```

Expected response:

```json
{
  "status": "UP"
}
```

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| GET | /students | Retrieve all students |
| GET | /students/{id} | Retrieve a student by ID |
| POST | /students | Create a student |
| PUT | /students/{id} | Update a student |
| DELETE | /students/{id} | Delete a student |
| GET | /actuator/health | Application health status |

### Example Request

POST `/students`

```json
{
  "name": "Rahul",
  "email": "rahul@example.com"
}
```

### Example Response

```json
{
  "id": 1,
  "name": "Rahul",
  "email": "rahul@example.com"
}
```

## Testing

The project includes unit tests for service-layer business logic and integration tests against a temporary PostgreSQL container.

Run all tests on Windows:

```powershell
.\mvnw.cmd clean verify
```

Run all tests on Linux or macOS:

```bash
./mvnw clean verify
```

Docker must be running for Testcontainers integration tests.

## Docker Commands

| Command | Description |
|---|---|
| `docker compose up -d --build` | Build and start services |
| `docker compose ps` | Check container status |
| `docker compose logs -f api` | Follow application logs |
| `docker compose logs postgres` | View database logs |
| `docker compose restart api` | Restart the API |
| `docker stats` | Monitor container resource usage |
| `docker compose stop` | Stop services |
| `docker compose down` | Remove containers and network |

## Database Persistence

PostgreSQL data is stored in a Docker named volume.

Running `docker compose down` removes the containers and project network without deleting the database volume.

Warning: `docker compose down -v` also removes the project's named volume and deletes the stored database data.

## Design Decisions

- Multi-stage builds separate compilation from runtime execution.
- Environment variables separate deployment configuration from application code.
- A non-root runtime user reduces unnecessary application privileges.
- Docker service discovery enables communication between the API and database.
- Health checks improve startup coordination and operational visibility.
- Testcontainers provides isolated database infrastructure for automated tests.

## Future Improvements

- Database migrations using Flyway
- Authentication and authorization
- API documentation using OpenAPI
- Automated CI/CD pipelines
- Prometheus and Grafana monitoring
- Database backup and recovery automation

## Author

Gona Santhosh Kumar

Software Engineer | Backend & Distributed Systems

GitHub: https://github.com/gonasanthosh