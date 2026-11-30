# Finora â€” Personal Finance Management Platform

A Java 17 web application for recording expenses, setting budgets, and tracking savings goals. The project uses Jakarta Servlets/JSP, JDBC, MySQL, Maven, and Apache Tomcat 10.1+.

## Review 2 overview

Finora is a servlet based web project. The browser submits forms to servlet controllers; controllers call finance services and DAO classes; DAOs use parameterized JDBC statements to read and write MySQL data.

```mermaid
flowchart LR
  Browser[Responsive JSP and CSS] -->|HTTP forms| Filter[Security filter]
  Filter --> Servlet[Jakarta servlet controllers]
  Servlet --> Service[Finance services and validation]
  Service --> DAO[JDBC DAO layer]
  DAO --> DB[(MySQL database)]
```

### Project structure

```text
src/main/java/com/finance/
  dao/          JDBC connection and data access objects
  exception/    Domain exceptions
  interfaces/   DAO and finance operation contracts
  model/        User, transaction, budget, and goal models
  security/     Authentication helpers and request security filter
  service/      Business validation and finance operations
  web/          Servlet controllers
src/main/webapp/
  WEB-INF/      Web application configuration
  css/          Responsive styles
  *.jsp         Login, dashboard, transactions, budgets, goals, admin views
sql/            MySQL schema and local demo accounts
src/test/java/  Automated unit tests
```

## Features

- Self-service USER registration and login with BCrypt password verification and role-based admin access. Public registration cannot assign ADMIN privileges.
- Session ID rotation after login, 20-minute inactivity timeout, and HTTP-only session cookies.
- CSRF tokens for form posts; deletion and logout use POST requests.
- User-scoped transaction, budget, and goal deletion; admin-only user management.
- Expense, budget, and goal amounts stored and calculated with `BigDecimal` and MySQL `DECIMAL(12,2)`.
- Dashboard, responsive navigation, transaction history, budgets, and savings goals. Budget setup is implemented; actual spend-vs-budget calculation is not yet implemented.
- DAO-based MySQL connectivity using prepared statements and environment-based credentials.
- Escaped user-controlled text in the main JSP views to reduce reflected/stored HTML injection risk.

## Requirements

- JDK 17+
- Maven 3.8+
- MySQL 8+
- Apache Tomcat 10.1+

## Run locally

1. Create a local database and demo data:

   ```sql
   SOURCE sql/personal_finance.sql;
   ```

   You can also open the SQL file in MySQL Workbench and run it.

2. Set the database credentials in your shell before starting Tomcat.

   **PowerShell**
   ```powershell
   $env:DB_USER = "your_mysql_user"
   $env:DB_PASSWORD = "your_mysql_password"
   ```

   **macOS/Linux**
   ```sh
   export DB_USER='your_mysql_user'
   export DB_PASSWORD='your_mysql_password'
   ```

3. Set `DB_USER` and `DB_PASSWORD` in the environment used by Tomcat. The application intentionally fails with a clear database-configuration error if either is missing.

4. Build and run the automated tests:

   ```sh
   mvn clean test
   ```

5. Create the deployable WAR:

   ```sh
   mvn package
   ```

6. Copy `target/PersonalFinanceManagement.war` into Tomcat's `webapps` folder, start Tomcat, and open:
   `http://localhost:8080/PersonalFinanceManagement/`

 ### Email configuration (Forgot Password)

The Forgot Password feature sends a one-time password (OTP) through Gmail SMTP.

Configure these environment variables in the environment used by Tomcat:

- `FINORA_MAIL_USERNAME` â€” Gmail sender address.
- `FINORA_MAIL_PASSWORD` â€” Gmail App Password (not your regular Gmail password).

For Gmail, enable 2-Step Verification and generate an App Password. Keep this value private. Never commit it to GitHub or place it directly in source code.

The password-reset OTP is stored as a BCrypt hash, expires after 5 minutes, and is verified before allowing a password reset.

The SQL setup script creates the `password_reset_otps` table automatically.

### Local demo accounts

The SQL script contains these BCrypt hashed demo accounts:

- User: `satyam@gmail.com` / `password`
- Admin: `admin@finance.com` / `password`

These shared demo credentials are for a local classroom demonstration only. Change or remove them before using any shared or hosted deployment. Do not commit real passwords or database credentials.

### Existing local database

For an existing local database, back it up first and follow [`docs/EXISTING_DATABASE_MIGRATION.md`](docs/EXISTING_DATABASE_MIGRATION.md). The SQL script does not drop tables or delete finance records. It updates only the two original sample-account passwords when their stored values are still the original demo values. Other legacy accounts are upgraded to BCrypt after a successful login if their old password meets the current 8-character / 72-byte policy; shorter legacy passwords need a trusted password reset.

## Database design

| Table | Purpose | Key relationships |
|---|---|---|
| `users` | Login identity, role and status | Parent of transactions, budgets and goals |
| `transactions` | Expense category, amount, date and description | `user_id` references `users.id` |
| `budgets` | Category spending limit and period | `user_id` references `users.id` |
| `goals` | Savings target, current savings and deadline | `user_id` references `users.id` |
| `security_settings` | Original project settings scaffold | Future configuration area; not an active encryption control |
| `system_settings` | Original project settings scaffold | Future configuration area |

All persisted currency amounts use MySQL `DECIMAL(12,2)`. Application money values use Java `BigDecimal` to avoid floating point rounding.

## Automated tests

Run `mvn test`. Current unit tests cover password hashing and verification, short and overlong password rejection, HTML escaping, exact decimal values, invalid transaction amounts, excess decimal places, DECIMAL capacity, goal progress, and goal amount validation. Database integration tests require a configured MySQL instance and are not included yet.

## Review 2 submission checklist

See [`docs/REVIEW2_CHECKLIST.md`](docs/REVIEW2_CHECKLIST.md) for the rubric checklist, and [`docs/DATABASE_DESIGN.md`](docs/DATABASE_DESIGN.md) for the ER diagram and relationship notes. For the existing database migration and backup procedure, see [`docs/EXISTING_DATABASE_MIGRATION.md`](docs/EXISTING_DATABASE_MIGRATION.md). To update the existing public GitHub repository without creating a new one, follow [`docs/GITHUB_UPDATE_STEPS.md`](docs/GITHUB_UPDATE_STEPS.md).

## Current limits

- This is a classroom project, not a production financial service.
- The application tracks expenses and goals but is not connected to banks.
- HTTPS must be configured by the Tomcat deployment environment before exposing it beyond a local classroom network.
- The original settings tables are scaffolding; they do not enable data encryption or notification delivery.
- HTML escaping is applied to the main user-controlled text outputs; complete production hardening should also include a dedicated template escaping review, Content Security Policy, HTTPS, and integration tests.

## Repository

[Online Personal Finance Management Platform](https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform)

