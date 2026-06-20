# Project Architecture Document

# Internal Ticketing Platform

## Architecture Overview

The Internal Ticketing Platform follows a layered architecture using Spring Boot.

The application is divided into the following layers:

1. Presentation Layer (Controllers)
2. Business Layer (Services)
3. Data Access Layer (Repositories)
4. Database Layer (PostgreSQL)

---

# High Level Architecture

```text
+----------------------+
|      Employee        |
|      Manager         |
+----------+-----------+
           |
           v
+----------------------+
|    REST APIs         |
|    Controllers       |
+----------+-----------+
           |
           v
+----------------------+
|    Service Layer     |
| Business Logic       |
+----------+-----------+
           |
           v
+----------------------+
| Repository Layer     |
| Spring Data JPA      |
+----------+-----------+
           |
           v
+----------------------+
| PostgreSQL Database  |
+----------------------+
```

---

# Request Flow

## Ticket Creation Flow

```text
Employee
   |
   v
TicketController
   |
   v
TicketService
   |
   +--> Validate Employee
   |
   +--> Validate Department
   |
   +--> Generate Ticket Number
   |
   +--> Create Ticket
   |
   v
TicketRepository
   |
   v
PostgreSQL Database
```

---

# Authentication Flow

```text
User
   |
   v
AuthController
   |
   v
AuthService
   |
   +--> Verify Email
   |
   +--> Verify Password
   |
   +--> Generate JWT Token
   |
   v
Response
```

---

# Layer Responsibilities

## Controller Layer

Purpose:

* Handle HTTP Requests
* Validate Request Payloads
* Return API Responses

Controllers:

* AuthController
* DepartmentController
* TicketController
* CommentController

---

## Service Layer

Purpose:

* Business Logic
* Validation
* Workflow Management

Services:

* AuthService
* DepartmentService
* TicketService
* CommentService
* EmailService
* JwtService

---

## Repository Layer

Purpose:

* Database Operations
* CRUD Functionality

Repositories:

* UserRepository
* DepartmentRepository
* TicketRepository
* CommentRepository

---

## Database Layer

Technology:

* PostgreSQL

Stores:

* Users
* Departments
* Tickets
* Comments

---

# Security Architecture

```text
User Login
    |
    v
AuthenticationManager
    |
    v
CustomUserDetailsService
    |
    v
UserRepository
    |
    v
Database
```

JWT Token Generation:

```text
Login Success
      |
      v
JwtService
      |
      v
Generate JWT Token
      |
      v
Return Token to User
```

---

# Entity Relationships

```text
User
 |
 +------< Ticket >------ Department
 |
 +------< Comment >------ Ticket
```

Relationship Summary:

User → Ticket = One To Many

Department → Ticket = One To Many

Ticket → Comment = One To Many

User → Comment = One To Many

Manager → Ticket = One To Many

---

# Ticket Lifecycle

```text
OPEN
  |
  v
RESOLVED
  |
  v
CLOSED
```

Workflow:

1. Employee creates ticket.
2. Ticket assigned to department manager.
3. Manager works on request.
4. Ticket marked as RESOLVED.
5. Employee verifies solution.
6. Ticket marked as CLOSED.

---

# Technology Stack

Backend:

* Java 21
* Spring Boot
* Spring Data JPA
* Spring Security
* JWT

Database:

* PostgreSQL

Build Tool:

* Maven

Testing:

* Postman

Utilities:

* Lombok

---

# Future Enhancements

1. Role-Based Access Control (RBAC)
2. Email Notifications
3. File Attachments
4. Dashboard Analytics
5. SLA Monitoring
6. Escalation Management
7. Excel/PDF Export
8. Audit Logging
9. Department Reports
10. Reminder Scheduler

---

# Architecture Benefits

* Clean Layered Design
* Easy Maintenance
* Scalable Structure
* Separation of Concerns
* Database Independence via JPA
* Secure Authentication using JWT
* Easily Extendable for Future Features

```
```
