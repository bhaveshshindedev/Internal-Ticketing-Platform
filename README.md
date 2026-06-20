# Internal Ticketing Platform

## Project Overview

The Internal Ticketing Platform is a web-based application designed to streamline employee service requests across different departments within an organization.

Employees can raise tickets, track their status, and communicate through comments, while managers can review and resolve requests efficiently.

---

## Features

### User Management
- Employee Registration
- User Login
- Password Encryption using BCrypt
- JWT Token Generation

### Department Management
- Create Departments
- View Departments
- Assign Department Managers

### Ticket Management
- Create Tickets
- Generate Unique Ticket Numbers
- View All Tickets
- View Ticket Details
- Update Ticket Status

### Ticket Workflow
- OPEN
- RESOLVED
- CLOSED

### Comments
- Add Comments to Tickets
- View Ticket Comments

### Email Notification Structure
- Email service implemented
- Manager notification on ticket creation
- Employee notification on ticket resolution
- SMTP configuration required for production use

---

## Technology Stack

### Backend
- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- Maven

### Database
- PostgreSQL

### Utilities
- Lombok

### Testing
- Postman

---

## Project Architecture

Employee
↓
Controller Layer
↓
Service Layer
↓
Repository Layer
↓
PostgreSQL Database

---

## Database Tables

### Users

| Column |
|----------|
| id |
| name |
| email |
| password |
| role |

---

### Departments

| Column |
|----------|
| id |
| name |
| manager_id |

---

### Tickets

| Column |
|----------|
| id |
| ticket_number |
| title |
| description |
| status |
| created_at |
| resolved_at |
| closed_at |
| employee_id |
| manager_id |
| department_id |

---

### Comments

| Column |
|----------|
| id |
| message |
| created_at |
| user_id |
| ticket_id |

---

## API Endpoints

### Authentication

#### Register User

POST

```http
/api/auth/register
```

#### Login

```http
/api/auth/login
```

---

### Departments

#### Create Department

```http
POST /api/departments
```

#### Get All Departments

```http
GET /api/departments
```

---

### Tickets

#### Create Ticket

```http
POST /api/tickets/{employeeId}
```

#### Get All Tickets

```http
GET /api/tickets
```

#### Get Ticket By Id

```http
GET /api/tickets/{id}
```

#### Update Ticket Status

```http
PUT /api/tickets/{ticketId}/status
```

---

### Comments

#### Add Comment

```http
POST /api/comments/{userId}
```

#### Get Ticket Comments

```http
GET /api/comments/{ticketId}
```

---

## Setup Instructions

### Clone Project

```bash
git clone <repository-url>
```

### Create PostgreSQL Database

```sql
CREATE DATABASE ticketing_db;
```

### Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ticketing_db
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### Run Application

```bash
mvn spring-boot:run
```

Application runs on:

```text
http://localhost:8080
```

---

## Future Enhancements

- Complete JWT Authorization
- Role Based Access Control
- Email Notifications
- File Attachments
- Dashboard Analytics
- Ticket Escalation
- Export Reports (Excel/PDF)
- Reminder Scheduler for Pending Tickets

---

## Developed By

Bhavesh Shinde

Java Full Stack Developer Internship Assignment