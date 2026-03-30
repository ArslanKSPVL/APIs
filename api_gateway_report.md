# LMS API Gateway 	- Technical Project Report

## 1. Project Overview

The project is a **Spring Boot REST API Gateway** for a Learning Management System (LMS). Rather than performing direct database operations, it acts as a centralized entry point handling all external HTTP client requests (e.g., from web or mobile apps). 

It authenticates requests, enforces role-based access control (RBAC), and proxies the actual business logic or data retrieval to an internal upstream microservice named `data-service` via **OpenFeign**.

## 2. Technical Details & Configuration

*   **Language:** Java 21
*   **Framework:** Spring Boot 3.2.4
*   **Spring Cloud Version:** 2023.0.1
*   **Build Tool:** Maven (`pom.xml` and `mvnw` wrapper provided)
*   **Authentication Mechanism:** Stateless JSON Web Token (JWT)
*   **Port:** Runs on `8585`
*   **Upstream Integration:** Connects to `data-service` running at `http://localhost:8989`
*   **Cross-Origin Resource Sharing (CORS):** Configured to allow requests from `http://localhost:5173` (likely a Vite frontend) and `http://localhost:3000` (likely a Next.js/React frontend).

## 3. Project Dependencies

The project leverages a comprehensive stack defined in `pom.xml`:

*   **`spring-boot-starter-web`**: For building RESTful web services.
*   **`spring-boot-starter-security`**: For implementing Authentication and Role-Based Authorization.
*   **`spring-boot-starter-validation`**: For payload constraint validations.
*   **`spring-cloud-starter-openfeign`**: For building declarative REST clients to communicate with the internal `data-service`.
*   **`jjwt-api`, `jjwt-impl`, `jjwt-jackson` (v0.12.5)**: For generating, signing, and parsing JWTs.
*   **`lombok`**: Reducing boilerplate code (Getters, Setters, Constructors).

## 4. Components & Architecture

The application is structured into several core packages under `com.lms.api`:

### A. Controllers (The API Surface)
The controllers are strictly separated by user roles, defining specific endpoints for different types of actors in the LMS. They use Spring Security's `@PreAuthorize` to prevent unauthorized access.
*   `StudentController`: Handles student-specific tasks like viewing dashboard, enrolling in offerings, viewing marks, attendance, and exam results.
*   `FacultyController`: Endpoints for faculty members to manage course offerings, assignments, and attendance.
*   `AdminController`: Endpoints for administrators (likely user/course provisioning).
*   `ExamController`: Endpoints catering to the exam cell.
*   `HodController`: Endpoints designed for the Head of Department.
*   `IqacController`: Endpoints designed for the Internal Quality Assurance Cell.
*   `AuthController`: Manages user authentication (e.g., login, obtaining JWT).

### B. Client (`DataServiceClient.java`)
This is a critical architectural component. 
*   It is an **OpenFeign Client** (`@FeignClient(name = "data-service")`) containing method signatures that correspond to actual REST endpoints on the internal data server (`/internal/*`). 
*   The gateway's controllers simply call methods on this interface (e.g., `dataServiceClient.getAllOfferings()`), delegating database interactions to the underlying microservice.

### C. Security Configuration
*   **`SecurityConfig.java`**: Declares Spring Security filter chains, configures CORS, switches off CSRF, configures the app to be completely stateless (`SessionCreationPolicy.STATELESS`), and lays down the URL path security rules based on roles (e.g., `/api/admin/**` requires `ADMIN` role).
*   **`JwtAuthFilter.java`**: A custom filter invoked before Spring's authentication sequence to intercept HTTP requests, extract the JWT from the `Authorization` header, and validate it.
*   **`JwtUtil.java`**: Utility to generate tokens and extract claims (usernames, roles, expiration).

### D. Data Transfer Objects (DTOs)
The `dto` package contains records or classes (like `UserDto`, `EnrollmentDto`, `CourseDto`, `AttendanceSessionDto`) that define the shape of JSON payloads navigating between clients, the API gateway, and the inner `data-service`.
