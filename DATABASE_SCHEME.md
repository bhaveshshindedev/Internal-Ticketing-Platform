# Database Schema Document

## Project Name

Internal Ticketing Platform

---

# Database: ticketing_db

The application uses PostgreSQL as the database management system.

---

# Entity Relationship Overview

User
|
├── Creates Tickets
├── Adds Comments
└── Can be Department Manager

Department
|
└── Contains Multiple Tickets

Ticket
|
├── Belongs to Employee
├── Assigned to Manager
├── Belongs to Department
└── Contains Multiple Comments

Comment
|
├── Belongs to User
└── Belongs to Ticket

---

# Table: users

Stores employee and manager information.

| Column Name | Data Type    | Constraints      |
| ----------- | ------------ | ---------------- |
| id          | BIGINT       | Primary Key      |
| name        | VARCHAR(255) | Not Null         |
| email       | VARCHAR(255) | Unique, Not Null |
| password    | VARCHAR(255) | Not Null         |
| role        | VARCHAR(50)  | Not Null         |

### Sample Data

| id | name       | email                                             | role          |
| -- | ---------- | ------------------------------------------------- | ------------- |
| 1  | IT Manager | [manager@company.com](mailto:manager@company.com) | ROLE_MANAGER  |
| 2  | Bhavesh    | [bhavesh@gmail.com](mailto:bhavesh@gmail.com)     | ROLE_EMPLOYEE |

---

# Table: departments

Stores department details.

| Column Name | Data Type    | Constraints            |
| ----------- | ------------ | ---------------------- |
| id          | BIGINT       | Primary Key            |
| name        | VARCHAR(255) | Not Null               |
| manager_id  | BIGINT       | Foreign Key (users.id) |

### Sample Data

| id | name | manager_id |
| -- | ---- | ---------- |
| 1  | IT   | 1          |
| 2  | HR   | 1          |

---

# Table: tickets

Stores all service requests raised by employees.

| Column Name         | Data Type    | Constraints                  |
| ------------------- | ------------ | ---------------------------- |
| id                  | BIGINT       | Primary Key                  |
| ticket_number       | VARCHAR(50)  | Unique                       |
| title               | VARCHAR(255) | Not Null                     |
| description         | TEXT         | Not Null                     |
| status              | VARCHAR(50)  | OPEN / RESOLVED / CLOSED     |
| created_at          | TIMESTAMP    | Not Null                     |
| resolved_at         | TIMESTAMP    | Nullable                     |
| closed_at           | TIMESTAMP    | Nullable                     |
| employee_id         | BIGINT       | Foreign Key (users.id)       |
| assigned_manager_id | BIGINT       | Foreign Key (users.id)       |
| department_id       | BIGINT       | Foreign Key (departments.id) |

### Sample Data

| id | ticket_number | title        | status |
| -- | ------------- | ------------ | ------ |
| 1  | TKT-A1B2C3D4  | Laptop Issue | OPEN   |

---

# Table: comments

Stores communication related to tickets.

| Column Name | Data Type | Constraints              |
| ----------- | --------- | ------------------------ |
| id          | BIGINT    | Primary Key              |
| message     | TEXT      | Not Null                 |
| created_at  | TIMESTAMP | Not Null                 |
| user_id     | BIGINT    | Foreign Key (users.id)   |
| ticket_id   | BIGINT    | Foreign Key (tickets.id) |

### Sample Data

| id | message                 | ticket_id |
| -- | ----------------------- | --------- |
| 1  | Please resolve urgently | 1         |

---

# Relationships

## User → Ticket

One User can create many Tickets.

Relationship:

1 : N

users.id → tickets.employee_id

---

## Manager → Ticket

One Manager can handle many Tickets.

Relationship:

1 : N

users.id → tickets.assigned_manager_id

---

## Department → Ticket

One Department can contain many Tickets.

Relationship:

1 : N

departments.id → tickets.department_id

---

## Ticket → Comment

One Ticket can contain many Comments.

Relationship:

1 : N

tickets.id → comments.ticket_id

---

## User → Comment

One User can create many Comments.

Relationship:

1 : N

users.id → comments.user_id

---

# Ticket Workflow

OPEN
↓
RESOLVED
↓
CLOSED

Workflow Rules:

1. Employee creates ticket.
2. Ticket status starts as OPEN.
3. Manager resolves ticket.
4. Status changes to RESOLVED.
5. Employee verifies resolution.
6. Status changes to CLOSED.

---

# Future Enhancements

1. File Attachments
2. Email Notifications
3. Escalation Matrix
4. SLA Tracking
5. Dashboard Analytics
6. Department-wise Reporting
7. Excel/PDF Export
8. Role-Based Access Control (RBAC)

---

# Database Technology

Database: PostgreSQL

ORM Framework: Spring Data JPA / Hibernate

Primary Key Strategy: Auto Increment Identity

Naming Convention: Snake Case

Migration Strategy: Hibernate ddl-auto=update
