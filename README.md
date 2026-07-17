# Smart Mess Attendance System (Backend)

A Spring Boot-based backend application for managing mess attendance using QR codes. The system allows administrators to generate meal-specific QR codes and enables students to mark their attendance by scanning the QR code.

## Features

- User Registration and Login
- Role-Based Access (Admin & Student)
- QR Code Generation for Each Meal
- Meal Management
- Attendance Management
- Prevent Duplicate Attendance
- RESTful APIs
- PostgreSQL Database Integration

## Tech Stack

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA (Hibernate)
- PostgreSQL
- Maven
- QR Code Generator (ZXing)
- REST API

## Project Structure

```
src
├── main
│   ├── java
│   │   └── com.jsp.messmang
│   │       ├── controller
│   │       ├── service
│   │       ├── repository
│   │       ├── dto
│   │       ├── entity
│   │       ├── exception
│   │       ├── qr
│   │       └── util
│   └── resources
│       ├── application.properties
│       └── qrcodes
```

## Modules

### User Module
- User Registration
- User Login
- Update User
- Delete User
- View User Details

### Meal Module
- Add Meal
- Update Meal
- Delete Meal
- View Meals

### QR Code Module
- Generate QR Code for Each Meal
- Store QR Code Images
- Unique QR Code for Every Meal

### Attendance Module
- Mark Attendance
- View Attendance Records
- Delete Attendance
- Prevent Duplicate Attendance

## Database

- PostgreSQL

Example Database Name:

```
smart_mess_db
```

## API Testing

You can test all REST APIs using:

- Postman
- Thunder Client

## Getting Started

### Clone the Repository

```bash
git clone https://github.com/dhanashree-mahajan/Smart-Mess-Management-System-Backend.git
```

### Configure Database

Update the database configuration in:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/smart_mess_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Run the Project

```bash
mvn spring-boot:run
```

or run the `SmartMessManagementSystemApplication` class from your IDE.

## Future Enhancements

- JWT Authentication
- Email Notifications
- Dashboard Analytics
- Meal Booking
- Attendance Reports
- QR Code Expiry
- Mobile Application Integration

## Author

**Dhanashri Mahajan**

- GitHub: https://github.com/dhanashree-mahajan
- LinkedIn: www.linkedin.com/in/dhanashree-mahajan
