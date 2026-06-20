# Setup and Deployment Instructions

# Internal Ticketing Platform

## Prerequisites

Before running the project, ensure the following software is installed:

### Required Software

* Java 21
* Maven 3.9+
* PostgreSQL 14+
* IntelliJ IDEA / Eclipse
* Postman

---

# Step 1: Clone or Download Project

Extract the project zip file or clone the repository.

```bash
git clone <repository-url>
```

Open the project in IntelliJ IDEA.

---

# Step 2: Create PostgreSQL Database

Open PostgreSQL and execute:

```sql
CREATE DATABASE ticketing_db;
```

Verify database creation:

```sql
SELECT datname FROM pg_database;
```

You should see:

```text
ticketing_db
```

---

# Step 3: Configure Database Connection

Open:

```text
src/main/resources/application.properties
```

Update the database configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ticketing_db
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace:

```text
your_password
```

with your PostgreSQL password.

---

# Step 4: Configure JWT Secret

In application.properties:

```properties
jwt.secret=your-secret-key
```

Use any secure random string with sufficient length.

Example:

```properties
jwt.secret=Uxv1cMHKEKcOmQ49m4G1YYKr5HpVNAdXEYGbjPR7E4T
```

---

# Step 5: Email Configuration (Optional)

The project includes email notification functionality.

To enable email sending, configure:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

Note:

For demonstration purposes, email sending may be disabled if SMTP credentials are unavailable.

---

# Step 6: Build Project

Open terminal in project root directory.

Execute:

```bash
mvn clean install
```

Expected result:

```text
BUILD SUCCESS
```

---

# Step 7: Run Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run:

```text
TicketingPlatformApplication.java
```

from the IDE.

Expected startup message:

```text
Started TicketingPlatformApplication
```

---

# Step 8: Verify Application

Application URL:

```text
http://localhost:8080
```

Test APIs using Postman.

---

# Sample API Testing

## Register User

POST

```http
http://localhost:8080/api/auth/register
```

Request Body:

```json
{
  "name":"Bhavesh",
  "email":"bhavesh@gmail.com",
  "password":"123456",
  "role":"ROLE_EMPLOYEE"
}
```

---

## Login

POST

```http
http://localhost:8080/api/auth/login
```

Request Body:

```json
{
  "email":"bhavesh@gmail.com",
  "password":"123456"
}
```

---

## Create Ticket

POST

```http
http://localhost:8080/api/tickets/1
```

Request Body:

```json
{
  "title":"Laptop Issue",
  "description":"Laptop not starting",
  "departmentId":1
}
```

---

# Database Verification

Open PostgreSQL and run:

```sql
SELECT * FROM users;
SELECT * FROM departments;
SELECT * FROM tickets;
SELECT * FROM comments;
```

Verify records are stored successfully.

---

# Deployment Approach

## Local Deployment

1. Install Java and PostgreSQL.
2. Configure application.properties.
3. Build project using Maven.
4. Run Spring Boot application.
5. Access APIs through Postman or frontend application.

---

## Production Deployment (Future Scope)

The application can be deployed using:

* AWS EC2
* Azure Virtual Machine
* Docker Containers
* Kubernetes
* Railway
* Render
* DigitalOcean

Production deployment would include:

* HTTPS Configuration
* Managed PostgreSQL Database
* Environment Variables
* SMTP Configuration
* Monitoring and Logging

---

# Troubleshooting

## Database Connection Error

Verify:

* PostgreSQL service is running
* Database exists
* Username and password are correct

---

## Port Already In Use

Change port:

```properties
server.port=8081
```

---

## Email Sending Error

Verify:

* SMTP credentials
* App password
* Internet connectivity

Or temporarily disable email notifications.

---

# Project Developed Using

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* PostgreSQL
* Maven
* JWT Authentication
* Lombok
