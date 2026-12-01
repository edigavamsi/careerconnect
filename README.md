# CareerConnect

A job portal web application with separate student and admin modules.

## Tech Stack
- Backend: Spring Boot 4.1.2 (Java)
- Database: MySQL 8
- Frontend: HTML, JavaScript
- Security: BCrypt password hashing

## Features
- User registration and login (student and admin roles)
- Student module: browse jobs and apply
- Admin module: manage jobs and applications
- Passwords stored securely using BCrypt

## Setup
1. Install Java 17+ and MySQL 8
2. Create a database named `careerconnect`
3. Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties` and add your MySQL username and password
4. Run: `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`)
5. Open http://localhost:8080

## Testing
15 test cases executed, all passed.

## Author
Ediga Krishna Vamsi