# FINORA - Personal Finance Management System

FINORA is a Java web application for managing personal finances. It provides a place to record expenses, manage budgets, set financial goals and review financial activity.

The project was developed as a Java web-based academic project.

## What the application does

- Allows users to register and log in.
- Stores user passwords using BCrypt hashing.
- Allows users to record and view financial transactions.
- Provides budget and financial goal management.
- Displays a dashboard with financial summaries.
- Provides role-based access for administrative pages.
- Includes a password reset process using email OTP.

The budget section currently supports budget management. Automatic spend-versus-budget calculations are not implemented yet.

## Technologies used

- Java 17
- Jakarta Servlets 6.0.0
- JSP 3.1.1
- HTML, CSS and JavaScript
- MySQL 8
- JDBC and MySQL Connector/J 9.0.0
- JSTL 3.0.1
- jBCrypt 0.4
- Angus Mail 2.0.3
- Apache Maven
- Apache Tomcat 10.1
- JUnit 5.11.0
- WAR packaging

## Project structure

```text
PersonalFinanceManagement/
|
|-- src/
|   |-- main/
|   |   |-- java/com/finance/
|   |   |   |-- dao/
|   |   |   |-- model/
|   |   |   |-- security/
|   |   |   |-- service/
|   |   |   |-- web/
|   |   |
|   |   |-- webapp/
|   |       |-- css/
|   |       |-- WEB-INF/
|   |       |-- JSP pages
|   |
|   |-- test/
|
|-- sql/
|-- docs/
|-- pom.xml
|-- README.md
|-- .env.example
```

## Database

The application uses MySQL. The main database is named `personal_finance`.

The SQL script is available at `sql/personal_finance.sql`.

It contains tables for users, transactions, budgets, financial goals and password-reset OTP records.

For an existing database, read `docs/EXISTING_DATABASE_MIGRATION.md` and take a database backup before applying schema changes.

## Requirements

- JDK 17
- Maven 3.8 or later
- MySQL 8
- Apache Tomcat 10.1 or later

## Database configuration

Create the database and import the SQL file:

```sql
CREATE DATABASE personal_finance;
USE personal_finance;
SOURCE sql/personal_finance.sql;
```

## Email configuration

The password-reset feature uses email OTP.

Configure these environment variables:

- FINORA_MAIL_USERNAME - sender email address
- FINORA_MAIL_PASSWORD - email provider app password

Restart Tomcat after changing system environment variables. Never upload real email credentials to GitHub.

.env.example contains placeholders only. The application does not automatically load a .env file.

## Build and run

Run these commands from the project directory:

mvn clean test
mvn clean package

Deploy the generated WAR file from the target directory to Tomcat's webapps directory.

Open:

http://localhost:8080/PersonalFinanceManagement/

## Security and validation

The project includes:

- BCrypt password hashing.
- Role checks for restricted administrative pages.
- CSRF token validation for POST requests.
- Session ID renewal during login.
- Prepared statements for database queries.
- Server-side input validation.
- BigDecimal for monetary calculations.
- DECIMAL(12,2) for monetary database columns.

These features are part of an academic project and are not a substitute for a complete production security review.

## Tests

JUnit 5 is used for automated unit tests.

Run:

mvn clean test

The test suite covers selected utility, security and service logic. Full database integration testing has not yet been implemented.

## Current limitations

- Automatic expense-versus-budget comparison is not implemented.
- Bank account integration is not available.
- Full database integration testing is pending.
- Settings-related database tables do not provide actual database encryption.
- HTTPS and a complete production security review are required before real-world deployment.

## Project documentation

- docs/DATABASE_DESIGN.md - database design.
- docs/PROJECT_COMPLETION_CHECKLIST.md - project completion checklist.
- docs/EXISTING_DATABASE_MIGRATION.md - database migration notes.
- docs/GITHUB_UPDATE_STEPS.md - repository update notes.

## Repository

GitHub: https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform
