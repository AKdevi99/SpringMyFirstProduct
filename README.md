

# SpringMyFirstProduct
<img width="1536" height="1024" alt="image" src="https://github.com/user-attachments/assets/ebec5b76-261c-4bb9-bff7-40c803321145" />


A production-style RESTful backend built using **Spring Boot**, **Spring Data JPA**, **MySQL**, and **Spring Security**.

This project demonstrates real-world backend architecture including:

* Layered design (Controller → Service → Repository)
* JPA-based persistence
* Role-based authentication & authorization
* Pagination & sorting
* Global exception handling
* Transaction management

---

## 🚀 Tech Stack

* Java 17+
* Spring Boot 3
* Spring Data JPA (Hibernate)
* MySQL
* Spring Security 6
* Maven
* BCrypt password encoding

---

## 🏗️ Architecture

```
Client
   ↓
Spring Security Filter Chain
   ↓
Controller Layer
   ↓
Service Layer (@Transactional)
   ↓
JPA Repository
   ↓
MySQL Database
```

---

## 📌 Features

### 1️⃣ CRUD Operations

* Create book
* Get book by ID
* Get all books
* Update book
* Delete book

### 2️⃣ Validation

* `@NotBlank`
* `@Size`
* Global validation error handling

### 3️⃣ Global Exception Handling

Custom handling for:

* `BookNotFoundException`
* Validation errors

Returns structured JSON responses.

### 4️⃣ Pagination & Sorting

Example:

```
GET /api/book/paged?page=0&size=5&sort=title,asc
```

Returns `Page<Book>` with metadata:

* totalPages
* totalElements
* numberOfElements

### 5️⃣ Search Functionality

Derived query method:

```java
findByAuthorContainingIgnoreCase(String author)
```

Example:

```
GET /api/book/search?author=robert
```

### 6️⃣ Transaction Management

Uses `@Transactional` in Service layer to ensure:

* Atomic operations
* Automatic rollback on failure

### 7️⃣ Spring Security

* HTTP Basic Authentication
* BCrypt password hashing
* Role-based access control

Users:

| Username | Password  | Role  |
| -------- | --------- | ----- |
| aditya   | spring123 | USER  |
| admin    | admin123  | ADMIN |

Access Rules:

* `/api/book/paged` → Public
* `/api/book/**` → ADMIN only
* Other endpoints → Authenticated

HTTP Status Handling:

* 401 → Not authenticated
* 403 → Authenticated but unauthorized

---

## 🗄️ Database Configuration

MySQL configuration in `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/bookdb
    username: root
    password:
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

Table auto-created via JPA:

```
book
 ├── id (bigint, auto_increment, primary key)
 ├── title (varchar)
 └── author (varchar)
```

---

## 🔐 Security Notes

* Passwords are encoded using BCrypt.
* Roles internally stored as:

  * ROLE_USER
  * ROLE_ADMIN
* Uses modern `SecurityFilterChain` configuration (Spring Security 6+).

---

## 🧠 What This Project Demonstrates

This project is not just CRUD.

It demonstrates understanding of:

* JPA entity lifecycle
* Transaction boundaries
* Filter chain architecture
* Authentication vs Authorization
* Role-based access control
* RESTful API design
* Clean layered architecture

---

## 🧪 Running the Project

1. Ensure MySQL is running.
2. Create database:

```sql
CREATE DATABASE bookdb;
```

3. Update credentials in `application.yml` if needed.
4. Run:

```
mvn spring-boot:run
```

---

## 📚 Future Improvements

* JWT-based authentication
* Docker containerization
* Database migration with Flyway
* Unit & integration testing
* Production-ready exception handling for security

---

# ✅ Status

Backend foundation complete.

---
