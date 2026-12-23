# FINORA Project Changes and Improvements

## Project overview

FINORA is a Java-based personal finance management platform developed using Java, JSP, Jakarta Servlets, JDBC, MySQL, Maven, and Apache Tomcat.

The application helps users manage personal transactions, budgets, savings goals, and financial information.

## Security and reliability improvements

- Passwords are stored using BCrypt hashing instead of plaintext storage.
- Authentication and ADMIN authorization are enforced through a servlet filter.
- CSRF validation protects POST requests.
- Session identifiers are rotated after successful login.
- Logout and financial record deletion use POST requests.
- Financial record deletion is restricted to the signed-in user.
- Financial calculations use Java `BigDecimal` and MySQL `DECIMAL(12,2)`.
- Database credentials are read from environment variables.
- User-controlled text is escaped before being displayed in JSP pages.
- Input validation helps prevent invalid financial values.

## Application functionality

- User registration and login.
- Dashboard with financial summaries.
- Income and expense management.
- Expense categories.
- Budget management.
- Financial goal tracking.
- Administrator user management.
- Password recovery functionality.

## Testing and build verification

The project includes automated JUnit tests covering password handling, financial validation, and related application functionality.

A previous local verification completed successfully with:

- 22 tests executed.
- 0 failures.
- 0 errors.
- 0 skipped tests.
- Successful WAR packaging.

For future changes, run the following commands from the project root:

```powershell
mvn clean test
mvn clean package
```

## Deployment

The application can be deployed as a WAR file on Apache Tomcat 10.1 with a configured MySQL database.

Refer to `README.md` and the database documentation for setup instructions.
