# 🏢 Digital Visitor Management System

A secure backend application built using **Spring Boot**, **Spring Security**, **JWT Authentication**, and **MySQL** to manage visitors digitally. The system provides role-based access, visitor registration, check-in/check-out, visit logging, and secure REST APIs documented using Swagger.

---

## ✨ Features

- 🔐 JWT Authentication
- 👥 Role-Based Access Control (Admin / Security / Employee)
- 📝 Visitor Registration
- 🚪 Visitor Check-In & Check-Out
- 📅 Visit Scheduling
- 📧 Email Notifications
- 📜 Visitor History & Logs
- ✅ Input Validation
- 📖 Swagger API Documentation
- 🗄 MySQL Database Integration

- ---

## 🧰 Tech Stack

| Layer | Technology |
|--------|------------|
| Language | Java 21 |
| Framework | Spring Boot 3 |
| Security | Spring Security, JWT Authentication |
| Database | MySQL |
| ORM | Hibernate, Spring Data JPA |
| Build Tool | Maven |
| API Documentation | Swagger (OpenAPI) |
| Validation | Jakarta Bean Validation |
| Version Control | Git & GitHub |
| IDE | IntelliJ IDEA / Eclipse |

---

## 🏗️ System Architecture

```text
                    Client (Postman / Frontend)
                              │
                              ▼
                     Spring Boot REST API
                              │
            ┌─────────────────┴─────────────────┐
            ▼                                   ▼
     Spring Security                    Business Logic
       (JWT Auth)                        (Services)
            │                                   │
            └─────────────────┬─────────────────┘
                              ▼
                    Spring Data JPA (Hibernate)
                              │
                              ▼
                           MySQL Database
```
