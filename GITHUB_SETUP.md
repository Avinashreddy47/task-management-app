# GitHub Push Instructions

## To push this project to GitHub, follow these steps:

### 1. Create a new repository on GitHub
- Go to https://github.com/new
- Enter repository name: `task-management-app`
- Add description: "Full-stack task management application with Angular 17 + Spring Boot"
- Choose visibility (public or private)
- Click "Create repository"

### 2. Copy the repository URL
After creating the repository, GitHub will provide you with a URL like:
```
https://github.com/YOUR_USERNAME/task-management-app.git
```

### 3. Add remote and push
Run these commands in the project directory:

```bash
cd /Users/avinashreddysallagonda/Desktop/cloud/task-management-app

# Add the remote repository
git remote add origin https://github.com/YOUR_USERNAME/task-management-app.git

# Rename master branch to main (optional but recommended)
git branch -m master main

# Push to GitHub
git push -u origin main
```

### 4. Set up GitHub Actions
The `.github/workflows/ci-cd.yml` file is already configured to:
- Run backend tests with Maven/JUnit
- Run frontend tests with Jasmine/Karma
- Build Docker images
- Run security scans

CI/CD will automatically trigger on every push to `main` or `develop` branches.

## Development Workflow

### Using Docker Compose (Recommended)
```bash
docker-compose up
```
This starts:
- PostgreSQL database
- Spring Boot backend (http://localhost:8080)
- Angular frontend (http://localhost:4200)

### Manual Setup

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

## Project Features

✅ JWT Authentication  
✅ User Registration & Login  
✅ Task CRUD Operations  
✅ Categories Management  
✅ Task Filtering by Status & Priority  
✅ Material Design UI  
✅ RESTful API with OpenAPI/Swagger  
✅ PostgreSQL Database  
✅ Docker Containerization  
✅ GitHub Actions CI/CD  

## API Documentation

Swagger UI: http://localhost:8080/swagger-ui.html

## Frontend Components

- **Auth Component**: Login & Registration (Standalone, Reactive Forms)
- **Tasks Component**: Task management (Standalone, Material Design)
- **Core Services**: Auth, Task, Category services with RxJS
- **HTTP Interceptor**: Automatic JWT token injection
- **Auth Guard**: Route protection

## Backend Architecture

- **Controllers**: RESTful endpoints
- **Services**: Business logic
- **Repositories**: Data access (Spring Data JPA)
- **Entities**: JPA models
- **Security**: JWT + Spring Security
- **Exception Handling**: Global exception handler

## Next Steps

1. Push to GitHub
2. Set up any required secrets in GitHub Actions (if needed)
3. Monitor CI/CD pipeline on every commit
4. Deploy to cloud platform (AWS, Azure, Google Cloud, etc.)
