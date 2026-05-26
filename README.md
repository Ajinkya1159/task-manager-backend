# Task CRUD App

This is a beginner-friendly Spring Boot CRUD API with a structure that can grow toward production.

## Professional Package Structure

```text
com.ajinkya.taskcrud
├── controller   -> REST APIs, HTTP status codes, request mapping
├── service      -> service contracts used by controllers
├── service.impl -> business logic and transaction boundaries
├── repository   -> database access using Spring Data JPA
├── model        -> JPA entities and enums
├── dto
│   ├── request  -> incoming API payloads
│   └── response -> outgoing API payloads
├── mapper       -> converts model objects to response DTOs
└── exception    -> custom exceptions and global error handling
```

## What This Project Teaches

- Controller: receives HTTP requests.
- Service: holds business logic.
- Repository: talks to the database.
- Entity: represents a database table.
- DTO: controls the data entering and leaving the API.
- Exception handler: returns clean error responses.

## API Endpoints

| Method | URL | Purpose |
| --- | --- | --- |
| GET | `/api/tasks?page=0&size=10&sortBy=createdAt&direction=desc` | List tasks with pagination and sorting |
| GET | `/api/tasks/{id}` | Get one task |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Standard API Response

Successful responses use this wrapper:

```json
{
  "success": true,
  "message": "Tasks fetched successfully",
  "data": {},
  "timestamp": "2026-05-26T18:00:00Z"
}
```

Paginated list responses include:

```json
{
  "content": [],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 0,
  "totalPages": 0,
  "first": true,
  "last": true
}
```

## Example Requests

Create a task:

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d "{\"title\":\"Learn Spring Boot\",\"description\":\"Build a CRUD app\"}"
```

Update a task:

```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d "{\"title\":\"Learn Spring Boot\",\"description\":\"Understand CRUD layers\",\"status\":\"IN_PROGRESS\"}"
```

## Run

Create or confirm your local MySQL database credentials in `src/main/resources/application.yml`.

Default local setup used by this project:

```yaml
database: task_crud_db
username: root
password: root
```

Install Maven, then run:

```bash
mvn spring-boot:run
```

The app will start at:

```text
http://localhost:8080
```
