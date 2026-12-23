# FINORA — Personal Finance Management Platform

**Track. Plan. Manage. Grow.**

FINORA is a Java-based web application designed to help users manage their personal finances through a centralized platform.

It provides features for tracking transactions, managing budgets, setting financial goals, and reviewing financial activity through a dashboard.

The project demonstrates practical implementation of Java web development, database connectivity, authentication, authorization, and application security.

## Key Features

### 1. User Management

- User registration and login.

- Secure password storage using BCrypt hashing.

- Session-based authentication.

- Role-based access control.

### 2. Financial Management

- Add and manage financial transactions.

- Manage personal budgets.

- Set and track financial goals.

- View financial summaries through the dashboard.

### 3. Account Recovery

- Email-based OTP password reset.

- OTP expiry validation.

- Secure password update process.

### 4. Admin Portal

- Admin-only access.

- User management.

- User account status management.

- Role management.

- Case-insensitive search by the beginning of a user's name or email.

- Separate role and account-status filters.

## Technology Stack

| Component | Technology |

|---|---|

| Programming Language | Java 17 |

| Backend | Jakarta Servlets 6.0.0 |

| Frontend | JSP 3.1.1, HTML, CSS, JavaScript |

| Database | MySQL 8 |

| Database Connectivity | JDBC, MySQL Connector/J 9.0.0 |

| JSP Tag Library | JSTL 3.0.1 |

| Password Security | jBCrypt 0.4 |

| Email Functionality | Angus Mail 2.0.3 |

| Build Tool | Apache Maven |

| Application Server | Apache Tomcat 10.1 |

| Testing Framework | JUnit 5.11.0 |

| Packaging | WAR |

## Application Architecture

FINORA follows a layered architecture to separate responsibilities and improve maintainability.

### Architecture Layers

- **Web Layer:** Handles HTTP requests and responses using Servlets and JSP.

- **Service Layer:** Contains application and business logic.

- **DAO Layer:** Handles database operations using JDBC.

- **Model Layer:** Represents application data.

- **Security Layer:** Handles authentication, authorization, and request security.

- **Database Layer:** Stores user and financial information in MySQL.

## Security Implementation

The application includes the following security measures:

- BCrypt password hashing.

- Role-based access control.

- CSRF token validation for protected requests.

- Session ID renewal after login.

- Prepared statements for database operations.

- Server-side input validation.

- `BigDecimal` for financial calculations.

- Email OTP-based password reset with expiry validation.

## Project Structure

```text

PersonalFinanceManagement/

│

├── src/

│   ├── main/

│   │   ├── java/com/finance/

│   │   │   ├── dao/

│   │   │   ├── model/

│   │   │   ├── security/

│   │   │   ├── service/

│   │   │   └── web/

│   │   │

│   │   └── webapp/

│   │       ├── css/

│   │       ├── WEB-INF/

│   │       └── JSP pages

│   │

│   └── test/

│       └── java/

│

├── sql/

│   └── personal_finance.sql

│

├── docs/

│

├── pom.xml

└── README.md

```

## Database Design

The application uses a MySQL database named:

`personal_finance`

The database contains tables for managing:

- User accounts.

- Financial transactions.

- Budgets.

- Financial goals.

- Password-reset OTP information.

Database initialization script:

`sql/personal_finance.sql`

For existing database setup and migration instructions, refer to:

`docs/EXISTING_DATABASE_MIGRATION.md`

## Prerequisites

Before running FINORA, make sure the following software is installed:

- JDK 17 or compatible Java installation.

- Apache Maven.

- MySQL 8.

- Apache Tomcat 10.1.

## Getting Started

### 1. Clone the Repository

```bash

git clone https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform.git

```

### 2. Navigate to the Project

```bash

cd Online-Personal-Finance-Management-Platform

```

### 3. Configure the Database

Start MySQL and initialize the database using:

```sql

SOURCE sql/personal_finance.sql;

```

Make sure your database connection settings match your local MySQL configuration.

### 4. Configure Email

The application uses these environment variable names:

```text

FINORA_MAIL_USERNAME

FINORA_MAIL_PASSWORD

```

Configure the values in your runtime environment before using email-based functionality.

The application does not automatically load `.env` files.

**Important:** Never commit real credentials or passwords to GitHub.

### 5. Run Tests

```bash

mvn clean test

```

### 6. Build the Application

```bash

mvn clean package

```

### 7. Deploy to Apache Tomcat

After a successful build, the WAR file is generated at:

```text

target/PersonalFinanceManagement.war

```

Copy the WAR file into the Tomcat `webapps` directory and start the Tomcat server.

### 8. Open the Application

```text

http://localhost:8080/PersonalFinanceManagement/

```

## Testing

The project includes JUnit 5 tests covering selected utility, security, and service-layer functionality.

**Latest verified local test result:**

- Tests run: 22

- Failures: 0

- Errors: 0

- Skipped: 0

- Build status: SUCCESS

Full database integration testing is not yet implemented.

## Future Improvements

Potential enhancements include:

- Budget-versus-actual-spending analytics.

- Advanced financial reports and visualizations.

- Expanded database integration tests.

- Financial data export functionality.

- Additional production security hardening.

- HTTPS deployment and configuration.

## Documentation

Additional documentation is available in the `docs/` directory:

- `DATABASE_DESIGN.md`

- `EXISTING_DATABASE_MIGRATION.md`

- `GITHUB_UPDATE_STEPS.md`

## Developer

**Developed by:** Satyam Jha

**GitHub:** [Satyam45-code](https://github.com/Satyam45-code)

**Project Repository:**

https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform

---

**FINORA — Track. Plan. Manage. Grow.**
