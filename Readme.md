
# User Management System

A Spring Boot–based **User Management Application** that provides REST APIs for managing users, authentication, and JWT-based security. This project demonstrates backend development using Spring Boot, MySQL, JPA/Hibernate, and environment-based configuration. ([GitHub][1])

---

## Features

* User registration and login
* JWT-based authentication and authorization
* CRUD operations for user management
* MySQL database integration using Spring Data JPA
* Environment variable–based configuration
* RESTful API architecture

---

## Tech Stack

* **Backend:** Spring Boot
* **Database:** MySQL
* **ORM:** Hibernate / Spring Data JPA
* **Security:** JWT Authentication
* **Build Tool:** Maven

---

## Project Structure

```
User-management
│
├── src/main/java
│   ├── controller
│   ├── service
│   ├── repository
│   ├── model
│   └── security
│
├── src/main/resources
│   └── application.properties
│
├── pom.xml
└── README.md
```

---

## Environment Variables

Create a `.env` file (or configure environment variables in your deployment platform):

```
SPRING_APPLICATION_NAME=Usermanagement

DB_URL=jdbc:mysql://localhost:3306/usermanagement
DB_USERNAME=root
DB_PASSWORD=yourpassword

JPA_DDL_AUTO=update
JPA_SHOW_SQL=true
JPA_DIALECT=org.hibernate.dialect.MySQLDialect

JWT_SECRET=your_secret_key
JWT_EXPIRATION=3600000
```

---

## Running the Project

### 1. Clone Repository

```bash
git clone https://github.com/GaneshRagolu001/User-management.git
cd User-management
```

### 2. Configure Database

Create MySQL database:

```sql
CREATE DATABASE usermanagement;
```

### 3. Run Application

```bash
mvn spring-boot:run
```

Application runs at:

```
http://localhost:8080
```

---

## API Endpoints (Example)

| Method | Endpoint       | Description       |
| ------ | -------------- | ----------------- |
| POST   | /auth/register | Register user     |
| POST   | /auth/login    | Login and get JWT |
| GET    | /users         | Get all users     |
| PUT    | /users/{id}    | Update user       |
| DELETE | /users/{id}    | Delete user       |

---

## Future Improvements

* Role-based access control (Admin/User)
* Email verification
* Password reset
* Docker deployment
* Frontend integration (React)

---

## Author

**Ganesh Ragolu**

 