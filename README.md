# Car Rental System

A full-stack web application for car rental management, supporting two user roles: **Customer** and **Car Rental Agency**. Built with Java 17+, Spring Boot, MySQL, and a simple HTML/CSS/JS frontend.

---

## Features

- **User Registration & Login** (Customer/Agency, JWT-based)
- **Role-Based Access Control** (RBAC)
- **Car Management** (Add/Update cars, Agency only)
- **Car Listing** (Public, with conditional UI)
- **Car Booking** (Customer only)
- **Booking Management** (Agency can view bookings for their cars)
- **Secure Password Hashing** (BCrypt)
- **RESTful API**

---

## Technology Stack

- **Backend:** Java 17+, Spring Boot, Spring Security, JPA/Hibernate
- **Frontend:** HTML5, CSS3, JavaScript
- **Database:** MySQL
- **Build Tool:** Maven

---

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven
- MySQL

### Setup
1. **Clone the repository:**
   ```sh
   git clone <repo-url>
   cd internshala-assignment
   ```
2. **Configure MySQL:**
   - Create a database named `internshala`.
   - Set environment variables for DB credentials and JWT:
     - `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `JWT_EXPIRATION_SECONDS`
3. **Update `application.properties` if needed.**
4. **Build and run the backend:**
   ```sh
   mvn clean install
   mvn spring-boot:run
   ```
5. **Access the app:**
   - Frontend: Open `http://localhost:8080/index.html` in your browser.
   - API: Base URL is `http://localhost:8080/api`

---

## API Endpoints

| Feature       | Method | Endpoint             | Role     |
| ------------- | ------ | -------------------- | -------- |
| Register      | POST   | /api/auth/register   | Public   |
| Login         | POST   | /api/auth/login      | Public   |
| Add Car       | POST   | /api/cars            | AGENCY   |
| Update Car    | PUT    | /api/cars/{id}       | AGENCY   |
| List Cars     | GET    | /api/cars            | Public   |
| Book Car      | POST   | /api/rentals         | CUSTOMER |
| View Bookings | GET    | /api/rentals/agency  | AGENCY   |

---

## Database Schema (Simplified)

- **User:** id, name, email, password, role
- **Car:** id, model, regNumber, seats, rentPerDay, agencyId
- **Rental:** id, userId, carId, startDate, numberOfDays

---


## Database Initialization

**No manual .sql file is required.**

The project includes a `DataInitializer` class that automatically inserts sample data (3 customers, 4 agencies, 30 cars, and 5 rentals) into the database on first startup if the tables are empty. This makes it easy to get started and test the application without importing any SQL files.

If you want to reset or customize the data, you can modify or remove the logic in `src/main/java/com/avinashee0012/internshala_assignment/config/DataInitializer.java`.

---

## Deployment

1. Ensure all environment variables are set.
2. Build and run as above.
3. For production, use a proper web server and secure your environment variables.

