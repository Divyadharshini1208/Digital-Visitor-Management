# 🏢 Digital Visitor Management System

A secure **Spring Boot REST API** for managing visitors digitally within an organization. The application replaces traditional paper-based visitor registers with a modern digital system featuring **JWT authentication**, **role-based authorization**, **visitor tracking**, **appointment management**, and **RESTful APIs**.

---

# 📌 Overview

The Digital Visitor Management System enables organizations to securely manage visitor information, appointments, check-in/check-out activities, and visit history. The backend is built using **Spring Boot**, **Spring Security**, **JWT Authentication**, and **MySQL**, following a layered architecture for scalability and maintainability.

---

# ✨ Features

- 🔐 Secure JWT Authentication
- 👥 Role-Based Access Control (Admin / Employee / Security)
- 📝 Visitor Registration
- 📅 Appointment Scheduling
- 🚪 Visitor Check-In & Check-Out
- 📜 Visitor Visit History
- 👨 Host Management
- 🔔 Alert & Notification Management
- 📖 RESTful APIs
- 📑 Swagger API Documentation
- ✅ Input Validation
- ⚡ Exception Handling
- 🗄️ MySQL Database Integration

---

# 🧰 Tech Stack

| Category | Technology |
|----------|------------|
| Language | Java 17 |
| Framework | Spring Boot 3 |
| Security | Spring Security + JWT |
| Database | MySQL |
| ORM | Spring Data JPA + Hibernate |
| API Testing | Postman |
| API Documentation | Swagger (OpenAPI) |
| Validation | Jakarta Validation |
| Build Tool | Maven |
| Version Control | Git & GitHub |

---

# 🏗️ System Architecture

```text
                Client (Postman / Frontend)
                           │
                           ▼
                  Spring Boot REST API
                           │
      ┌────────────────────┴──────────────────┐
      ▼                                       ▼
Spring Security                    Business Services
(JWT Authentication)              (Business Logic)
      │                                       │
      └────────────────────┬──────────────────┘
                           ▼
                 Spring Data JPA (Hibernate)
                           │
                           ▼
                     MySQL Database
```

---

# 📂 Project Structure

```text
src
│
├── controller
│     REST API Endpoints
│
├── service
│     Business Logic
│
├── repository
│     Database Operations
│
├── model
│     Entity Classes
│
├── dto
│     Data Transfer Objects
│
├── security
│     JWT Authentication & Security
│
├── config
│     Swagger & Security Configuration
│
├── exception
│     Global Exception Handling
│
└── resources
      application.properties
```

---

# 🔐 Authentication

The project uses **JWT (JSON Web Token)** authentication.

Workflow:

1. User logs in.
2. JWT Token is generated.
3. Client stores the token.
4. Token is sent in every request.
5. Spring Security validates the token.
6. Authorized users can access protected APIs.

---

# 📚 REST API Modules

- Authentication
- Visitors
- Hosts
- Appointments
- Visit Logs
- Alert Notifications

---

# 📖 API Documentation

Swagger UI is available after running the application.

```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```
http://localhost:8080/v3/api-docs
```

---

# ⚙️ Installation

## Clone Repository

```bash
git clone https://github.com/Divyadharshini1208/Digital-Visitor-Management.git
```

## Navigate

```bash
cd Digital-Visitor-Management
```

## Configure Database

Update:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/visitor_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Run

```bash
mvn spring-boot:run
```

---

# 🗄️ Database Entities

- User
- Visitor
- Host
- Appointment
- VisitLog
- AlertNotification

---

# 🧪 Testing

The APIs can be tested using:

- Swagger UI
- Postman

---

# 🚀 Future Enhancements

- Email Notifications
- QR Code Based Check-In
- Visitor ID Card Generation
- Dashboard & Analytics
- SMS Notifications
- File Upload Support
- Docker Deployment
- CI/CD Integration

---

# 👩‍💻 Author

**Divya Dharshini**

GitHub: https://github.com/Divyadharshini1208

---

# ⭐ If you like this project

Give it a ⭐ on GitHub.
