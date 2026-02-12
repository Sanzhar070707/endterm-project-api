# Assignment 4 – DBMS Project

## A. Project Overview
This project was developed as part of Assignment 4 for the DBMS course.  
It demonstrates CRUD operations using Spring Boot and PostgreSQL with entities: Doctor, Patient, Service, Payment, and Appointment.  
The goal is to show practical implementation of REST APIs, design principles, and database integration.

---

## B. REST API Documentation

### Endpoint List
- Doctor
- Patient
- Service
- Payment
- Appointment

### Postman Screenshots
![img.png](img.png)
![img_2.png](img_2.png)
![img_3.png](img_3.png)
![img_4.png](img_4.png)
![img_5.png](img_5.png)
![img_6.png](img_6.png)
![img_7.png](img_7.png)


---

## C. Design Patterns Section
- **Singleton** – used for database connection utility to ensure only one instance is created.
- **Factory** – applied in repository creation to encapsulate object instantiation logic.
- **Builder** – used in models to simplify object construction with multiple fields.

---

## D. Component Principles Section
- **Controller Layer** – handles HTTP requests and responses.
- **Service Layer** – contains business logic and validation.
- **Repository Layer** – manages data persistence and retrieval.
- **Utility Classes** – provide helper functions (sorting, reflection, database connection).

---

## E. SOLID & OOP Summary
- **Single Responsibility Principle** – each class has one clear responsibility.
- **Open/Closed Principle** – code is open for extension but closed for modification.
- **Liskov Substitution Principle** – interfaces ensure substitutability of entities.
- **Interface Segregation Principle** – separate interfaces avoid forcing classes to implement unused methods.
- **Dependency Inversion Principle** – controllers depend on abstractions, not concrete implementations.

---

## F. Database Schema
Tables: Doctor, Patient, Service, Payment, Appointment.  
Relationships:
- Doctor ↔ Appointment (1:N)
- Patient ↔ Appointment (1:N)
- Service ↔ Payment (1:N)
- Patient ↔ Payment (1:N)

---

## G. System Architecture Diagram
![img_8.png](img_8.png)

---

## H. Instructions to Run the Spring Boot Application
1. Clone the repository.
2. Configure `application.properties` with PostgreSQL credentials.
3. Run `Application.java`.
4. Access endpoints via `http://localhost:8081/api/...`.
5. Test using Postman (CRUD operations).

---

## I. Reflection Section
This project helped me understand how to structure a Spring Boot application with multiple layers.  
I practiced applying SOLID principles, design patterns, and REST API design.  
Testing with Postman confirmed that CRUD operations work correctly.  
The assignment improved my confidence in combining theory with practical implementation.

---

## Soft Delete Feature

**Objective**  
Enhance the application by implementing a soft delete mechanism instead of permanently removing records.

**Implementation**
- Added `isDeleted` field to `Patient` entity.
- Updated database schema (`patients` table) with `is_deleted BOOLEAN DEFAULT FALSE`.
- Modified repository methods:
    - Retrieval (`getAll`, `getById`) excludes records where `is_deleted = true`.
    - Delete operation sets `is_deleted = true` instead of removing the record.
- Service layer prevents updates on deleted records.
- Controller endpoints (`DELETE /api/patients/{id}`) now perform logical deletion.

**Demo (Postman + SQL)**
1. Delete patient → `DELETE /api/patients/{id}`  
  ![img_9.png](img_9.png)

2. Get all patients  → patient no longer visible  
   ![img_10.png](img_10.png)

3. Check database → `SELECT * FROM patients;` shows record with `is_deleted = true`  
  ![img_11.png](img_11.png)