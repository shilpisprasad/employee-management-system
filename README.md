# Employee Management System

A full-stack Employee Management System built with **Spring Boot**, **React Native**, and **MySQL**. The application provides secure OTP-based authentication, role-based access control, attendance tracking with a calendar interface, and comprehensive employee management capabilities.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
  - [Backend Setup](#backend-setup)
  - [Frontend Setup](#frontend-setup)
- [Environment Configuration](#environment-configuration)
- [API Overview](#api-overview)
- [Contributing](#contributing)
- [License](#license)

---

## Features

- **OTP Authentication** – Secure login using one-time password verification
- **JWT Authorization** – Stateless session management with JSON Web Tokens
- **Role-Based Access Control** – Distinct permissions for Admin and Employee roles
- **Employee Management** – Add, update, view, and manage employee records
- **Attendance Management** – Mark and track attendance with calendar-based UI
- **Employee Tracking** – Monitor employee activity and status
- **Spring Security Integration** – Robust security layer protecting all endpoints

---

## Tech Stack

### Backend
| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Core language |
| Spring Boot | 4.0.1 | Application framework |
| Spring Security | – | Authentication & authorization |
| Spring Data JPA | – | ORM / database access |
| MySQL | – | Relational database |
| JWT (jjwt) | 0.11.5 | Token-based auth |
| Lombok | – | Boilerplate reduction |
| Maven | – | Build tool |

### Frontend
| Technology | Purpose |
|---|---|
| React Native | Cross-platform mobile UI |
| JavaScript | Frontend logic |

---

## Project Structure

```
employee-management-system/
├── src/
│   └── main/
│       ├── java/com/example/employee-management/
│       │   ├── controller/      # REST API controllers
│       │   ├── service/         # Business logic
│       │   ├── repository/      # JPA repositories
│       │   ├── model/           # Entity classes
│       │   ├── dto/             # Data transfer objects
│       │   ├── security/        # JWT & Spring Security config
│       │   └── config/          # App configuration
│       └── resources/
│           └── application.properties
├── Frontend/
│   └── employee-frontend/       # React Native mobile app
├── pom.xml
├── mvnw / mvnw.cmd
└── README.md
```

---

## Prerequisites

Make sure you have the following installed:

- **Java 21+**
- **Maven 3.8+** (or use the included `./mvnw` wrapper)
- **MySQL 8+**
- **Node.js 18+** and **npm**
- **React Native CLI** or **Expo CLI**
- An Android/iOS emulator or physical device

---

## Getting Started

### Backend Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/shilpisprasad/employee-management-system.git
   cd employee-management-system
   ```

2. **Create the MySQL database**
   ```sql
   CREATE DATABASE employee_management;
   ```

3. **Configure `application.properties`**
   
   Open `src/main/resources/application.properties` and set your database credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
   spring.datasource.username=your_mysql_username
   spring.datasource.password=your_mysql_password
   spring.jpa.hibernate.ddl-auto=update

   # JWT Secret
   jwt.secret=your_jwt_secret_key
   jwt.expiration=86400000

   # OTP / Email (if applicable)
   spring.mail.host=smtp.gmail.com
   spring.mail.port=587
   spring.mail.username=your_email@gmail.com
   spring.mail.password=your_email_password
   ```

4. **Run the backend**
   ```bash
   ./mvnw spring-boot:run
   ```
   The API will start at `http://localhost:8080`.

---

### Frontend Setup

1. **Navigate to the frontend directory**
   ```bash
   cd Frontend/employee-frontend
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Update the API base URL**
   
   In your frontend config/constants file, point to the backend:
   ```javascript
   export const BASE_URL = "http://localhost:8080/api";
   ```

4. **Start the app**
   ```bash
   # For Expo
   npx expo start

   # For React Native CLI (Android)
   npx react-native run-android

   # For React Native CLI (iOS)
   npx react-native run-ios
   ```

---

## Environment Configuration

| Property | Description |
|---|---|
| `spring.datasource.url` | MySQL connection URL |
| `spring.datasource.username` | Database username |
| `spring.datasource.password` | Database password |
| `jwt.secret` | Secret key for signing JWT tokens |
| `jwt.expiration` | Token expiry time in milliseconds |
| `spring.mail.*` | SMTP config for OTP email delivery |

---

## API Overview

| Method | Endpoint | Description | Access |
|---|---|---|---|
| `POST` | `/api/auth/send-otp` | Send OTP to user email | Public |
| `POST` | `/api/auth/verify-otp` | Verify OTP & return JWT | Public |
| `GET` | `/api/employees` | List all employees | Admin |
| `POST` | `/api/employees` | Add new employee | Admin |
| `PUT` | `/api/employees/{id}` | Update employee details | Admin |
| `DELETE` | `/api/employees/{id}` | Remove an employee | Admin |
| `POST` | `/api/attendance/mark` | Mark attendance | Employee |
| `GET` | `/api/attendance/{employeeId}` | View attendance history | Admin/Employee |

> All protected endpoints require a valid `Authorization: Bearer <token>` header.

---

## Contributing

Contributions are welcome!

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature-name`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push to the branch: `git push origin feature/your-feature-name`
5. Open a Pull Request

---

## License

This project is open source. Feel free to use and modify it for personal or educational purposes.

---

> Built with ❤️ using Spring Boot & React Native
