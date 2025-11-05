Student Management System

A Spring Boot web application for managing student records.

Quick Start

```bash
# Clone and run
git clone https://github.com/ghftabc.haniquet/Student-Management-System.git
cd Student-Management-System
mvn spring-boot:run
```

Then visit: http://localhost:8080

What It Does

· Add, edit, delete students
· View student lists
· Search functionality
· REST API endpoints
· Database persistence

Tech Stack

· Backend: Spring Boot, Spring MVC, Spring Data JPA
· Database: H2 (dev) / MySQL (prod)
· Frontend: Thymeleaf, Bootstrap
· Build: Maven

Project Structure

```
src/main/java/
├── controller/     # Web controllers
├── model/          # Entity classes
├── repository/     # Data access layer
├── service/        # Business logic
└── Application.java
```

API Examples

```bash
GET    /api/students          # Get all students
GET    /api/students/1        # Get student by ID  
POST   /api/students          # Create student
PUT    /api/students/1        # Update student
DELETE /api/students/1        # Delete student
```

Database Console

H2 Console: http://localhost:8081/h2-console

· JDBC URL: jdbc:h2:mem:studentdb
· Username: sa
· Password: password

For Developers

```bash
mvn clean install     # Build project
mvn test             # Run tests
mvn package          # Create JAR file
```

---

Third year CS project - Spring Boot + JPA + Thymeleaf
