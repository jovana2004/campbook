# CampBook

![CI](https://github.com/jovana2004/campbook/actions/workflows/ci.yml/badge.svg)

REST API for managing a campsite: campsites, guests and reservations with availability checks, check-in/check-out and role-based access.

Inspired by two seasons working at the front desk of a campsite in Luxembourg.

## Tech stack

- Java 25, Spring Boot 4, Maven
- Spring Data JPA (Hibernate), MySQL 8.4
- Spring Security with JWT (roles: ADMIN, RECEPTION, GUEST)
- JUnit 5, Mockito
- Swagger / OpenAPI
- Docker, Docker Compose, GitHub Actions (CI)

## Features

- CRUD for campsites and guests, with validation and consistent error responses (ProblemDetail)
- Reservations with overlap detection, capacity checks and automatic price calculation
- Reservation lifecycle: CONFIRMED → CHECKED_IN → CHECKED_OUT, or CANCELLED
- JWT authentication (register, login) and role-based authorization
- Admin account created on startup; admin can create staff accounts
- Unit tests for the reservation business logic

## Running locally

1. Create a `.env` file in the project root:

   ```
   DB_PASSWORD=your_db_password
   JWT_SECRET=output_of_openssl_rand_base64_32
   ADMIN_EMAIL=admin@campbook.com
   ADMIN_PASSWORD=your_admin_password
   ```

2. Start the app and the database:

   ```bash
   docker compose up --build
   ```

3. Open the API documentation: http://localhost:8080/swagger-ui.html

## API overview

| Endpoint | Access |
| --- | --- |
| `POST /api/auth/register`, `POST /api/auth/login` | public |
| `GET /api/campsites` | public |
| `POST/PUT/DELETE /api/campsites` | ADMIN |
| `/api/guests`, `/api/reservations` | ADMIN, RECEPTION |
| `/api/users` | ADMIN |