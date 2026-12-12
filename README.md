# Spring Boot Security - User Registration & Login

A Spring Boot web application demonstrating user registration, authentication, and secure login functionality using Spring Security.

## 📌 Project Overview

This project demonstrates how to implement user registration and login functionality using Spring Boot and Spring Security.

It focuses on authentication, secure password handling, database integration, and backend application development using layered architecture.

## 🚀 Features

- User Registration
- User Login and Authentication
- Spring Security Configuration
- Password Encryption using Password Encoder
- Database Integration
- Form Validation (if implemented)
- Secure Access to Protected Resources
- Layered Application Architecture

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend Programming |
| Spring Boot | Application Development |
| Spring Security | Authentication and Authorization |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| MySQL | Database |
| Maven | Dependency Management |
| HTML/CSS/Thymeleaf | User Interface (if implemented) |

## 🏗️ Application Architecture

The application follows a layered architecture to separate responsibilities.

```text
             Client / Browser
                    |
                    v
              Controller
                    |
                    v
                Service
                    |
                    v
               Repository
                    |
                    v
                 MySQL
```

Spring Security is responsible for processing authentication requests and protecting configured application resources.

## 📂 Project Structure

```text
SpringBoot_Security_Register_Login
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.example
│   │   │       ├── controller
│   │   │       ├── service
│   │   │       ├── repository
│   │   │       ├── entity
│   │   │       └── config
│   │   │
│   │   └── resources
│   │       ├── application.properties
│   │       └── templates
│   │
│   └── test
│
├── pom.xml
└── README.md
```

*Note: Update the package and folder names above to match the actual project structure.*

## ⚙️ Prerequisites

Make sure the following software is installed:

- JDK 17 or the Java version configured in the project
- Maven
- MySQL Server
- Eclipse / Spring Tool Suite / IntelliJ IDEA

## ▶️ How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/sathyasoma/SpringBoot_Security_Register_Login.git
```

### 2. Open the Project

Import the project into Eclipse, Spring Tool Suite, or IntelliJ IDEA as an existing Maven project.

### 3. Configure MySQL

Create a database in MySQL.

```sql
CREATE DATABASE spring_security_db;
```

Update the database configuration in `application.properties` according to your local MySQL username, password, and database name.

### 4. Build the Application

```bash
mvn clean install
```

### 5. Run the Application

Run the main Spring Boot application class or execute:

```bash
mvn spring-boot:run
```

### 6. Access the Application

Open the application URL configured in your project.

Default Spring Boot port is `8080`, unless configured differently.

## 🔐 Security Concepts Demonstrated

- Authentication
- Authorization
- Spring Security Filter Chain
- Password Encoding
- User Details Management
- Securing Application Endpoints

*Only the security concepts actually implemented in the repository should be considered completed features.*

## 🎯 Learning Outcomes

Through this project, developers can understand:

- How Spring Boot applications are structured
- How user registration and login workflows operate
- How Spring Security integrates with Spring Boot
- How passwords can be stored securely
- How to integrate Spring Data JPA with MySQL
- How to organize backend code using layered architecture

## 👨‍💻 Author

**Sathya Soma**

Java & Python Full Stack Trainer | Software Developer

- GitHub: https://github.com/sathyasoma

---

⭐ If you find this project useful, feel free to explore the repository and provide feedback.
