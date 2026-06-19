# Student Management System

A simple REST API built with Spring Boot to manage student records, using a 3-layer architecture (Controller → Service → Repository).

## Features

- Create, Read, Update, and Delete (CRUD) operations for students
- Built using Spring Boot, Spring Data JPA, and MySQL
- Layered architecture for clean separation of business logic, data access, and API endpoints

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Lombok
- Maven

## Project Structure

```
com.student.studentapp
 ├── entity      → Student.java
 ├── repository  → StudentRepository.java
 ├── service     → StudentService.java
 └── controller  → StudentController.java
```

## API Endpoints

| Method | Endpoint        | Description           |
|--------|-----------------|------------------------|
| POST   | /students       | Add a new student      |
| GET    | /students       | Get all students       |
| GET    | /students/{id}  | Get student by ID      |
| PUT    | /students/{id}  | Update student by ID   |
| DELETE | /students/{id}  | Delete student by ID   |

## Sample Request Body (POST / PUT)

```json
{
    "name": "Natasha",
    "email": "natasha@gmail.com",
    "age": 25,
    "city": "Delhi"
}
```

## How to Run

1. Clone the repository
2. Update `application.properties` with your own MySQL credentials
3. Run the application using your IDE or `mvn spring-boot:run`
4. Test endpoints using Postman at `http://localhost:8080/students`

## Author

Anushka Pawar
