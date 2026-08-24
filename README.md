Employee Management System

A secure RESTful Employee Management System built using Java, Spring Boot, Spring Data JPA, MySQL, JWT Authentication, Docker, and Swagger/OpenAPI.

The application provides role-based access control for Admin, Manager, and Employee users and follows a layered architecture for maintainability and scalability.

🚀 Live Demo

Backend API: Add your Render URL here

Swagger API Documentation: Add your "/swagger-ui/index.html" URL here

🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security
- JWT Authentication
- MySQL
- Maven
- Docker
- Swagger / OpenAPI
- Git & GitHub
- Aiven — Cloud MySQL Database
- Render — Backend Deployment

✨ Features

- User authentication using JWT
- Role-based authorization
- Admin, Manager, and Employee roles
- Employee management
- Department management
- Secure REST APIs
- Input validation
- Global exception handling
- DTO-based API design
- JPA/Hibernate database integration
- Swagger API documentation
- Dockerized application
- Cloud deployment
- MySQL cloud database integration

🏗️ Project Architecture

The project follows a layered architecture:

Controller
    ↓
Service
    ↓
Repository
    ↓
Database

Main Layers

Controller

- Handles HTTP requests and responses
- Defines REST endpoints

Service

- Contains business logic
- Processes application operations

Repository

- Handles database operations using Spring Data JPA

Entity

- Represents database tables

DTO

- Controls the data exposed through APIs

Security

- Handles JWT authentication and authorization

Exception Handling

- Provides centralized error handling using "@ControllerAdvice"

🔐 Authentication & Authorization

The application uses JWT-based authentication.

Users authenticate through the login API and receive a JWT token.

The token is then included in requests to protected endpoints:

Authorization: Bearer <JWT_TOKEN>

Access to APIs is controlled according to the user's role.

Roles

Role| Access
ADMIN| Full system access
MANAGER| Management-level operations
EMPLOYEE| Employee-level operations

📚 API Documentation

Swagger/OpenAPI is integrated into the application to provide interactive API documentation.

After starting the application, Swagger UI is available at:

/swagger-ui/index.html

Swagger can be used to:

- View available endpoints
- Test REST APIs
- Authenticate using JWT
- Send requests and inspect responses

🗄️ Database

The application uses MySQL with Spring Data JPA and Hibernate.

The production database is hosted using Aiven.

Database configuration is provided through environment variables rather than storing credentials directly in the source code.

🐳 Docker

The application is containerized using Docker.

The Docker image uses a multi-stage build:

Maven Build
     ↓
Spring Boot JAR
     ↓
Java 21 Runtime
     ↓
Docker Container

This allows the application to be built and deployed without requiring a locally generated "target" directory.

⚙️ Environment Variables

The application uses environment variables for sensitive configuration:

DB_URL
DB_USERNAME
DB_PASSWORD
JWT_SECRET

Sensitive credentials are not stored in the GitHub repository.

💻 Running Locally

1. Clone the repository

git clone https://github.com/Mitta-Sushma/Employee-management-system.git

2. Navigate into the project

cd Employee-management-system

3. Configure environment variables

Set the required database and JWT environment variables:

DB_URL
DB_USERNAME
DB_PASSWORD
JWT_SECRET

4. Build the project

mvn clean package

5. Run the application

java -jar target/*.jar

The application runs on:

http://localhost:8080

6. Open Swagger

http://localhost:8080/swagger-ui/index.html

🐳 Running with Docker

Build the Docker image:

docker build -t employee-management-system .

Run the container:

docker run -p 8080:8080 \
-e DB_URL="your-database-url" \
-e DB_USERNAME="your-username" \
-e DB_PASSWORD="your-password" \
-e JWT_SECRET="your-jwt-secret" \
employee-management-system

📁 Project Structure

src
└── main
    ├── java
    │   └── com.sushma.Employee_management_system
    │       ├── controller
    │       ├── service
    │       ├── repository
    │       ├── entity
    │       ├── dto
    │       ├── security
    │       ├── exception
    │       └── EmployeeManagementSystemApplication.java
    │
    └── resources
        └── application.properties

Dockerfile
pom.xml
README.md

🎯 Learning & Project Goals

This project was developed to demonstrate practical knowledge of:

- Java backend development
- Spring Boot
- REST API development
- Spring Security
- JWT authentication
- Role-based authorization
- Database integration
- Clean layered architecture
- Exception handling
- Docker
- Cloud deployment
- API documentation

🔮 Future Improvements

- Frontend application
- Email notifications
- Pagination and sorting
- Advanced search and filtering
- Audit logging
- Unit and integration test expansion
- Microservices architecture

👩‍💻 Author

Sushma

B.Tech Computer Science & Engineering

GitHub:
https://github.com/Mitta-Sushma

LinkedIn:
Add your LinkedIn profile here

---

⭐ If you find this project useful, consider giving the repository a star!
