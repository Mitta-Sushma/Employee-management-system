👨‍💼 Employee Management System

A secure and scalable REST API for managing employees, departments, users, and role-based access control.

Built using Java 21 and Spring Boot, this project demonstrates practical backend development with JWT Authentication, Spring Security, MySQL, JPA/Hibernate, validation, exception handling, Docker, Swagger, and cloud deployment.

---

📌 Project Overview

The Employee Management System (EMS) is a backend application designed to manage employee and department information through secure REST APIs.

The application implements authentication and role-based authorization, allowing different users to access different operations based on their roles.

👥 User Roles

- 🔴 ADMIN – Full access to the system
- 🟠 MANAGER – Management-level access
- 🟢 EMPLOYEE – Employee-level access

---

✨ Key Features

- 🔐 JWT-based Authentication
- 🛡️ Role-Based Authorization
- 👥 Admin, Manager & Employee roles
- 👨‍💼 Employee Management
- 🏢 Department Management
- 🌐 RESTful APIs
- 📦 DTO Pattern
- ✅ Request Validation
- ⚠️ Global Exception Handling
- 🗄️ MySQL Database Integration
- 📚 Swagger / OpenAPI Documentation
- 🐳 Docker Containerization
- ☁️ Cloud Deployment
- 🔒 Environment Variables for Sensitive Data

---

🛠️ Technologies Used

Technology| Purpose
☕ Java 21| Programming Language
🌱 Spring Boot| Backend Framework
🔐 Spring Security| Authentication & Authorization
🎫 JWT| Token-Based Authentication
🗃️ Spring Data JPA| Database Access
⚙️ Hibernate| ORM
🐬 MySQL| Relational Database
📦 Maven| Build & Dependency Management
🐳 Docker| Containerization
📖 Swagger / OpenAPI| API Documentation
🔧 Git| Version Control
🐙 GitHub| Source Code Management
☁️ Aiven| Cloud MySQL Database
🚀 Render| Application Deployment

---

🏗️ Application Architecture

The application follows a layered architecture to keep the code organized, maintainable, and scalable.

👤 Client
│
▼
🎮 Controller Layer
│
▼
⚙️ Service Layer
│
▼
🗃️ Repository Layer
│
▼
🐬 MySQL Database

🎮 Controller Layer

Handles HTTP requests and responses and exposes REST API endpoints.

⚙️ Service Layer

Contains the application's business logic and coordinates operations between controllers and repositories.

🗃️ Repository Layer

Uses Spring Data JPA to communicate with the MySQL database.

🧩 Entity Layer

Represents the application's database entities and relationships.

📦 DTO Layer

Uses Data Transfer Objects to control the data exchanged between the client and application.

🔐 Security Layer

Handles authentication, JWT processing, password security, and role-based authorization.

⚠️ Exception Handling

Provides centralized and consistent error responses using global exception handling.

---

🔐 Authentication & Authorization

The application uses JWT (JSON Web Token) authentication.

🔄 Authentication Flow

👤 User
│
▼
🔑 Login
│
▼
🔐 Authentication
│
▼
🎫 JWT Token
│
▼
📨 Authorization Header
│
▼
🛡️ Protected API

After successful authentication, the server returns a JWT token.

The token is sent with protected requests using:

Authorization: Bearer <JWT_TOKEN>

---

👥 Role-Based Authorization

Access to APIs is controlled according to the authenticated user's role.

🔴 ADMIN

Admin users have the highest level of access and can perform administrative operations.

🟠 MANAGER

Managers can perform management-related operations according to the application's authorization rules.

🟢 EMPLOYEE

Employees can access operations permitted for the employee role.

---

👨‍💼 Employee Management

The system provides REST APIs for employee-related operations such as:

- ➕ Create employee
- 📋 Get employees
- 🔎 Get employee by ID
- ✏️ Update employee
- 🗑️ Delete employee
- 👤 View employee details

---

🏢 Department Management

The system also provides APIs for managing departments and their associated employees.

Operations include:

- ➕ Create department
- 📋 Get departments
- 🔎 Get department by ID
- ✏️ Update department
- 🗑️ Delete department
- 🔗 Manage employee-department relationships

---

✅ Validation

The application validates incoming request data before processing it.

Invalid requests are handled using validation annotations and return appropriate error responses.

This helps prevent invalid or incomplete data from being stored in the database.

---

⚠️ Global Exception Handling

A centralized exception-handling mechanism provides consistent and meaningful error responses.

Instead of exposing internal application errors directly to clients, the application returns structured error responses.

---

🗄️ Database

The application uses MySQL as its relational database.

Spring Data JPA and Hibernate are used for database access and object-relational mapping.

☁️ Production Database

The production MySQL database is hosted on Aiven.

Database credentials are provided through environment variables and are not stored in the source code.

---

🔒 Environment Variables

The application uses environment variables for sensitive configuration:

DB_URL
DB_USERNAME
DB_PASSWORD
JWT_SECRET

🔐 Keeping credentials outside the source code helps protect sensitive information.

---

📚 API Documentation

Swagger / OpenAPI is integrated into the application for interactive API documentation.

Swagger allows developers to:

- 📋 View available endpoints
- 📝 View request and response formats
- 🧪 Test REST APIs
- 🔐 Authenticate using JWT
- 📊 Inspect API responses

🚀 Live Swagger

Swagger UI:
👉 https://employee-management-system-w0w8.onrender.com/swagger-ui/index.html

---

📸 Screenshots

📖 Swagger API Documentation
![img.png](img.png)

🔐 Authentication
![img_1.png](img_1.png)
![img_2.png](img_2.png)
![img_3.png](img_3.png)
![img_4.png](img_4.png)

👨‍💼 Employee API
![img_7.png](img_7.png)
![img_8.png](img_8.png)

🏢 Department API
![img_5.png](img_5.png)
![img_6.png](img_6.png)

🗄️ Database
![img_9.png](img_9.png)

🚀 Deployment
![img_10.png](img_10.png)
![img_11.png](img_11.png)

---

🐳 Docker

The application is fully containerized using Docker.

A multi-stage Docker build is used to build the Spring Boot application and create the final runtime image.

📦 Maven Build
│
▼
☕ Spring Boot JAR
│
▼
☕ Java 21 Runtime
│
▼
🐳 Docker Container

This allows the application to be built and deployed without depending on a locally generated "target" directory.

---

☁️ Deployment

The backend application is deployed on Render.

The production MySQL database is hosted separately on Aiven.

👤 Client
│
▼
🚀 Render
│
▼
🌱 Spring Boot Application
│
▼
☁️ Aiven MySQL

🌐 Live Application

👉 Add your Render URL here

---

💻 Running the Project Locally

📋 Prerequisites

Make sure you have:

- ☕ Java 21
- 📦 Maven
- 🐬 MySQL
- 🔧 Git
- 🐳 Docker (optional)

1️⃣ Clone the Repository

git clone https://github.com/Mitta-Sushma/Employee-management-system.git

2️⃣ Navigate to the Project

cd Employee-management-system

3️⃣ Configure Environment Variables

Configure the following variables:

DB_URL
DB_USERNAME
DB_PASSWORD
JWT_SECRET

4️⃣ Build the Application

mvn clean package

5️⃣ Run the Application

java -jar target/*.jar

The application runs on:

http://localhost:8080

6️⃣ Open Swagger

http://localhost:8080/swagger-ui/index.html

---

📁 Project Structure

Employee-management-system
│
├── 📁 src
│   └── 📁 main
│       ├── 📁 java
│       │   └── 📁 com.sushma.Employee_management_system
│       │       ├── 📁 controller
│       │       ├── 📁 service
│       │       ├── 📁 repository
│       │       ├── 📁 entity
│       │       ├── 📁 dto
│       │       ├── 📁 security
│       │       ├── 📁 exception
│       │       └── ☕ EmployeeManagementSystemApplication.java
│       │
│       └── 📁 resources
│           └── ⚙️ application.properties
│
├── 🐳 Dockerfile
├── 📦 pom.xml
└── 📖 README.md

---

🧪 API Testing

The APIs can be tested using Swagger UI or Postman.

🔄 Typical Authentication Flow

1️⃣ Register / Login
↓
2️⃣ Receive JWT Token
↓
3️⃣ Authorize using JWT
↓
4️⃣ Access Protected Endpoints
↓
5️⃣ Receive API Response

---

🎯 Project Highlights

This project demonstrates practical experience with:

- ☕ Java backend development
- 🌱 Spring Boot
- 🌐 REST API development
- 🔐 Spring Security
- 🎫 JWT Authentication
- 🛡️ Role-Based Authorization
- 🗄️ MySQL Database Integration
- 🗃️ JPA / Hibernate
- 📦 DTO Pattern
- ✅ Validation
- ⚠️ Global Exception Handling
- 🐳 Docker
- ☁️ Cloud Deployment
- 📚 Swagger / OpenAPI

---

🔮 Future Improvements

Some possible future enhancements:

- 🎨 Frontend application
- 📄 Pagination and sorting
- 🔎 Advanced employee search
- 📧 Email notifications
- 📝 Audit logging
- 🧪 More comprehensive integration testing
- 🏗️ Microservices architecture

---

👩‍💻 Author

Sushma

🎯 Aspiring Java Full Stack Developer

🔗 GitHub:
https://github.com/Mitta-Sushma


---

⭐ If you found this project useful, feel free to explore the repository and give it a star!