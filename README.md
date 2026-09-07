# ERS-Spring

Employee Reimbursement System (ERS) is a Spring Boot web application for managing employee expense reimbursement requests. It allows employees to register, log in, submit reimbursement requests, track status, and lets managers review and approve or deny those requests.

## Overview

This project combines a Java backend with a lightweight static front end to provide a full reimbursement workflow. The application is designed around a simple internal business process:

- Employees can create an account and sign in.
- Employees submit reimbursement requests for categories such as travel, food, lodging, or other expenses.
- Requests remain in a pending state until reviewed.
- Managers can view all pending reimbursement requests and approve or deny them.
- Users can view their own reimbursement history and current status.

## Tech Stack

- Java 17
- Spring Boot 4.1.0
- Spring MVC
- Spring Security
- Spring Data JPA
- PostgreSQL
- Maven
- HTML, CSS, and vanilla JavaScript for the UI

## Project Structure

```text
ERS-Spring/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/springboot/ersspring/
│   │   │       ├── config/
│   │   │       ├── controllers/
│   │   │       ├── dao/
│   │   │       ├── model/
│   │   │       ├── service/
│   │   │       └── utils/
│   │   └── resources/
│   │       ├── static/
│   │       └── application.properties
│   └── test/
│       └── java/
├── init/
│   └── init.sql
├── docker-compose.yml
├── pom.xml
├── mvnw
├── mvnw.cmd
├── LICENSE
├── README.md
└── Dockerfile
```

## Main Features

### Employee functionality
- Register a new account
- Sign in securely
- Submit reimbursement requests with amount, type, and description
- View submitted requests and statuses
- Update pending reimbursement entries

### Manager functionality
- View all employee reimbursement requests
- Filter by status and department
- Approve or deny pending requests
- See which manager resolved the request

### Security and access control
- Spring Security is configured for form-based login
- Static pages and public routes are permitted as needed
- Authenticated routes are required for reimbursement actions and dashboard access

## Application Flow

1. User visits the login page or registration page.
2. A user record is created via the `/ers/users` endpoint.
3. The user signs in with their username and password.
4. The dashboard loads the current user plus their reimbursement status.
5. Employees submit requests using the reimbursement page.
6. Managers review and decide whether to approve or reject those requests.

## Local Setup

### Prerequisites

- Java 17+
- Maven or the included Maven wrapper
- PostgreSQL database running locally or in Docker

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/ERS-Spring.git
cd ERS-Spring
```

### 2. Configure the database

This application expects the following environment variables to be set before startup:

```bash
export ERS_DB_URL=jdbc:postgresql://localhost:5432/erd
export ERS_DB_USER=your_db_user
export ERS_DB_PASS=your_db_password
```

On Windows PowerShell:

```powershell
$env:ERS_DB_URL="jdbc:postgresql://localhost:5432/erd"
$env:ERS_DB_USER="your_db_user"
$env:ERS_DB_PASS="your_db_password"
```

If you want to start PostgreSQL with Docker, use the included compose file:

```bash
docker compose up -d
```

### 3. Run the project

```bash
./mvnw spring-boot:run
```

Or on Windows:

```powershell
./mvnw.cmd spring-boot:run
```

### 4. Open the app

After starting the app, open:

- `http://localhost:8080/login.html` OR
- `http://localhost:8080/index.html`

## Application Endpoints

### User endpoints
- `POST /ers/users` - Create a user account

### Reimbursement endpoints
- `POST /ers/reimbursements` - Submit a new reimbursement request
- `GET /ers/reimbursements/{username}` - Get the current user's reimbursements
- `GET /ers/reimbursements` - Get all reimbursements
- `PATCH /ers/reimbursements/{id}` - Edit a pending reimbursement request
- `PATCH /ers/reimbursements/{id}/{status}` - Approve or deny a request

### Auth endpoints
- Spring Security handles the login flow using the configured form login page.
- `/getuser` returns the authenticated user information for the front-end dashboard.

## Example Workflow

1. Register a new employee account.
2. Sign in.
3. Click the reimbursement form from the dashboard.
4. Choose a request type, enter an amount, and add a description.
5. Submit the request.
6. A manager logs in and reviews submitted requests.
7. The manager approves or denies the reimbursement.

## Database Notes

The project is configured to use PostgreSQL with Hibernate and the database connection values loaded from environment variables. The expected schema is created or managed through the configured JPA setup and the SQL bootstrap in the `init` folder.

## Testing

The project includes unit tests for service-level behavior. Run them with:

```bash
./mvnw test
```

## License

This project is licensed under the terms of the [MIT License](LICENSE).
