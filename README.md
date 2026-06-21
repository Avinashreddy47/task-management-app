# Task Management App - Full Stack (2025)

A modern full-stack task management application built with **Angular 17** frontend and **Spring Boot** backend with JWT authentication.

## Stack

- **Frontend**: Angular 17, TypeScript, RxJS, Angular Material, Reactive Forms
- **Backend**: Spring Boot, Spring Data JPA, JWT Authentication
- **Database**: PostgreSQL
- **DevOps**: Docker, Docker Compose, GitHub Actions CI/CD
- **API**: REST with OpenAPI/Swagger documentation

## Project Structure

```
task-management-app/
├── frontend/          # Angular 17 standalone components app
├── backend/           # Spring Boot REST API
├── docker-compose.yml # Local development stack
├── Dockerfile         # Backend container
└── .github/
    └── workflows/     # CI/CD pipelines
```

## Quick Start

### Prerequisites
- Node.js 20+ (for Angular)
- Java 17+ (for Spring Boot)
- Docker & Docker Compose
- PostgreSQL 15+ (or use Docker)

### Development Setup

1. **Clone and install**:
```bash
git clone <repo-url> task-management-app
cd task-management-app
```

2. **Start with Docker Compose**:
```bash
docker-compose up
```

This starts:
- PostgreSQL database
- Spring Boot backend (http://localhost:8080)
- Angular frontend (http://localhost:4200)

3. **Manual setup (without Docker)**:

**Backend**:
```bash
cd backend
./mvnw spring-boot:run
```

**Frontend**:
```bash
cd frontend
npm install
ng serve
```

## Features

- ✅ User authentication with JWT
- ✅ Create, read, update, delete tasks
- ✅ Task categories and filtering
- ✅ Responsive Angular Material UI
- ✅ Comprehensive REST API with Swagger docs
- ✅ Global exception handling
- ✅ Unit tests (JUnit, Jasmine/Karma)
- ✅ Docker containerization
- ✅ GitHub Actions CI/CD

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register user
- `POST /api/auth/login` - Login user

### Tasks
- `GET /api/tasks` - List all tasks
- `POST /api/tasks` - Create task
- `GET /api/tasks/{id}` - Get task
- `PUT /api/tasks/{id}` - Update task
- `DELETE /api/tasks/{id}` - Delete task

### Categories
- `GET /api/categories` - List categories
- `POST /api/categories` - Create category

## Swagger/OpenAPI

API documentation available at: `http://localhost:8080/swagger-ui.html`

## CI/CD

GitHub Actions runs on every push:
- Backend: Unit tests (JUnit)
- Frontend: Unit tests (Jasmine/Karma)
- Both: Build and lint checks

## License

MIT
