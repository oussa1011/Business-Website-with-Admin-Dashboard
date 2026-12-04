# Nova Digital — Business Website & Lead Management

A full-stack portfolio project for a fictional digital agency. The Angular client provides responsive agency pages, a validated contact form, and a protected lead dashboard. The Spring Boot API stores leads in MySQL and uses stateless JWT authentication for admin operations.

## Project layout

```text
frontend/                    Angular standalone application
  src/app/                   Public pages, services, admin features
backend/                     Spring Boot REST API
  src/main/java/com/novadigital/
    config/                  Security, CORS, initialization
    controller/              REST endpoints
    dto/                     Request and response contracts
    entity/                  JPA models
    exception/               API errors and exception advice
    repository/              Spring Data repositories
    security/                JWT filter and token service
    service/                 Business logic
  src/main/resources/        application configuration
```

## Requirements

- Node.js 20.19+ or 22.12+, npm
- Java 17+, Maven 3.9+

The backend uses an in-memory H2 database and development-only JWT/admin credentials by default, so it can run locally without MySQL or environment-variable setup. Data is cleared when the backend stops. To use MySQL instead, set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`. For any shared or production deployment, set strong unique values for `JWT_SECRET`, `ADMIN_EMAIL`, and `ADMIN_PASSWORD`; never use the local defaults.

## Run locally

1. Optional: create a MySQL database and application user if you do not want to use the default in-memory H2 database:

   ```sql
   CREATE DATABASE nova_digital CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   CREATE USER 'nova_app'@'localhost' IDENTIFIED BY 'change-this-password';
   GRANT ALL PRIVILEGES ON nova_digital.* TO 'nova_app'@'localhost';
   ```

2. Optional for MySQL or custom credentials: configure backend environment variables (PowerShell example):

   ```powershell
   $env:DB_URL='jdbc:mysql://localhost:3306/nova_digital?serverTimezone=UTC'
   $env:DB_USERNAME='nova_app'
   $env:DB_PASSWORD='change-this-password'
   $env:JWT_SECRET='replace-with-at-least-32-random-bytes-base64-encoded'
   $env:ADMIN_EMAIL='admin@novadigital.example'
   $env:ADMIN_PASSWORD='use-a-long-unique-password'
   cd backend
   mvn spring-boot:run
   ```

   On first launch, the admin account is created from `ADMIN_EMAIL` and `ADMIN_PASSWORD`. With defaults, sign in using `admin@localhost.test` / `LocalAdmin123!`. These credentials are for local development only. The backend listens on `http://localhost:8080`.

3. Start Angular in another terminal:

   ```powershell
   cd frontend
   npm install
   npm start
   ```

   Open `http://localhost:4200`. Set `NG_APP_API_URL` when the API runs at another URL (default `http://localhost:8080/api`).

## API

See [`backend/API.md`](backend/API.md) for request examples, validation rules, and response behavior.

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/contact` | Public | Submit a validated lead |
| POST | `/api/auth/login` | Public | Authenticate admin and return a JWT |
| GET | `/api/admin/leads?page=0&size=10&status=NEW&search=...` | Admin JWT | Paginated lead search/filter |
| GET | `/api/admin/leads/{id}` | Admin JWT | Read a lead |
| PATCH | `/api/admin/leads/{id}/status` | Admin JWT | Update lead status |
| DELETE | `/api/admin/leads/{id}` | Admin JWT | Delete a lead |

Lead statuses are `NEW`, `CONTACTED`, `IN_PROGRESS`, and `CLOSED`. Errors use a JSON `ProblemDetail` response. Admin routes require `Authorization: Bearer <token>` and are stateless; the API never returns password hashes.

## Configuration

Backend settings are provided through environment variables. See [`backend/.env.example`](backend/.env.example). Spring does not load `.env` files automatically; export the variables in your shell or use your IDE's environment configuration. Frontend API configuration is in `frontend/src/environments/environment.ts`.

## Screenshots

Add screenshots of the home page, mobile navigation, and admin lead dashboard here after running the application locally.

## Verification

Run `npm run build` in `frontend/` and `mvn verify` in `backend/`.
