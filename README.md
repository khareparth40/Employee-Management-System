# Employee Management System – Backend

A secure and production-ready **Employee Management System (EMS) backend** built using **Spring Boot 3**, **Spring Security 6**, and **MySQL**.  
This project demonstrates clean REST API design, modern Spring Security configuration, and a layered backend architecture.

---

##  Features

- RESTful APIs for Employee management (CRUD)
- Email-based authentication using HTTP Basic Auth
- Password encryption using BCrypt
- Secured endpoints with Spring Security 6
- MySQL database integration with Spring Data JPA
- Clean layered architecture (Controller → Service → Repository)
- DTO pattern to avoid exposing entities
- Proper HTTP status handling using `ResponseEntity`

---

##  Tech Stack

| Layer        | Technology |
|-------------|------------|
| Language     | Java 17 |
| Framework    | Spring Boot 3.x |
| Security     | Spring Security 6 (HTTP Basic Auth) |
| Database     | MySQL |
| ORM          | Spring Data JPA + Hibernate |
| Build Tool   | Maven |
| API Testing  | Postman |

---

##  Security Overview

- Authentication is based on **email + password**
- Passwords are stored using **BCrypt hashing**
- `POST /api/employees` is publicly accessible (user registration)
- All other `/api/employees/**` endpoints are secured
- Custom `UserDetailsService` is used to load users from the database

---

## 📁 Project Structure

