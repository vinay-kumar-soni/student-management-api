# 🎓 Student Management API

A RESTful Student Management API built using **Java 21**, **Spring Boot**, **Spring Data JPA**, and **MySQL**. This project follows a clean layered architecture and demonstrates backend development best practices such as DTOs, validation, exception handling, and RESTful API design.

---

## 🚀 Features

* Create a new student
* Get all students
* Get student by ID
* Update student details
* Delete student
* Input validation using Jakarta Validation
* Global exception handling
* DTO-based API design
* Entity-DTO mapping
* MySQL database integration
* Layered architecture (Controller, Service, Repository)

---

## 🛠️ Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Lombok
* Postman

---

## 📁 Project Structure

```text
src/main/java/com/vinay/student_management_api
│
├── controller
├── dto
├── entity
├── exception
├── mapper
├── repository
├── service
└── StudentManagementApiApplication.java
```

---

## 📌 REST API Endpoints

| Method | Endpoint             | Description       |
| ------ | -------------------- | ----------------- |
| POST   | `/api/students`      | Create Student    |
| GET    | `/api/students`      | Get All Students  |
| GET    | `/api/students/{id}` | Get Student By ID |
| PUT    | `/api/students/{id}` | Update Student    |
| DELETE | `/api/students/{id}` | Delete Student    |

---

## 📥 Sample Request

### Create Student

```json
{
  "name": "Vinay Kumar Soni",
  "email": "vinaysoni@gmail.com",
  "course": "B.Tech CSE"
}
```

---

## 📤 Sample Response

```json
{
  "id": 1,
  "name": "Vinay Kumar Soni",
  "email": "vinaysoni@gmail.com",
  "course": "B.Tech CSE"
}
```

---

## ✅ Validation

The project validates incoming requests using Jakarta Validation.

Examples:

* Name cannot be blank
* Email must be valid
* Course cannot be blank

---

## ⚠️ Exception Handling

Global exception handling is implemented using:

* `@RestControllerAdvice`
* Custom `StudentNotFoundException`
* Custom error response format

Example:

```json
{
  "timestamp": "2026-06-28T17:41:50",
  "status": 404,
  "message": "Student not found with id: 999"
}
```

---

## ⚙️ Database Configuration

Before running the project, update the database configuration in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

## ▶️ How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Create a MySQL database named `student_db`.
4. Update `application.properties` with your MySQL credentials.
5. Run the Spring Boot application.
6. Test APIs using Postman.

---

## 📷 Screenshots

Create a `screenshots` folder and add:

* Create Student
* Get All Students
* Get Student By ID
* Update Student
* Delete Student
* Validation Error
* Student Not Found Error

---

## 👨‍💻 Author

**Vinay Kumar Soni**

Java Backend Developer | Spring Boot Enthusiast

GitHub: https://github.com/vinay-kumar-soni
