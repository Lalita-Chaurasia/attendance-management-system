📝 Attendance Management System – Spring Boot

A simple and efficient Attendance Management System built using Spring Boot, JPA/Hibernate, MySQL, and REST APIs.
This backend project manages students, attendance records, and classes with clean architecture and layered structure.


🚀 Features

📌 Add, update, delete, and fetch student records

📌 Mark daily attendance

📌 Fetch attendance by date or student

📌 Layered architecture (Controller → Service → Repository)

📌 DTOs for clean API communication

📌 Global exception handling

📌 MySQL database integration

📌 Built using Dependency Injection & Spring Boot best practices


🛠 Tech Stack

Layer / Tool	Technology

Backend	Spring Boot
Database	MySQL
ORM	JPA / Hibernate
Build Tool	Maven
Language	Java 17+
API Style	REST

📦 Project Structure

src/main/java
 ├── controllers
 ├── dto
 ├── entities
 ├── repository
 ├── service
 ├── exception
 └── AttendanceManagementSystemApplication.java


🔗 API Endpoints

Student APIs

Method	Endpoint	Description

POST	/students	Add new student
GET	/students	Get all students
GET	/students/{id}	Get student by ID
PUT	/students/{id}	Update student
DELETE	/students/{id}	Delete student


Attendance APIs

Method	Endpoint	Description

POST	/attendance/mark	Mark attendance
GET	/attendance/student/{id}	Get attendance of a student
GET	/attendance/date/{date}	Get attendance by date




⚙ How to Run

1. Clone the project

git clone https://github.com/your-username/attendance-management-system.git


2. Configure MySQL

Create a database:

CREATE DATABASE attendance_db;


3. Update application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/attendance_db
spring.datasource.username=root
spring.datasource.password=yourPassword
spring.jpa.hibernate.ddl-auto=update


4. Run the project

mvn spring-boot:run

