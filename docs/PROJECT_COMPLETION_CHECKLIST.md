# FINORA Project Completion Checklist

## 1. Project structure and configuration

- [x] Java web application follows a modular package structure.
- [x] Servlet, service, DAO, model, and security components are organized separately.
- [x] Maven configuration includes required dependencies.
- [x] Application configuration and setup instructions are documented.

## 2. Database

- [x] MySQL schema and JDBC connectivity are documented.
- [x] Database credentials are configured through environment variables.
- [x] Financial amounts use `BigDecimal` and MySQL `DECIMAL(12,2)`.
- [ ] Back up the existing database before applying schema changes.
- [ ] Verify that existing financial records remain available after migration.

## 3. Security

- [x] Passwords are protected using BCrypt hashing.
- [x] Authentication is enforced.
- [x] Administrator authorization is enforced.
- [x] CSRF validation protects POST requests.
- [x] Session security settings are configured.
- [x] User-controlled text is escaped before rendering.
- [x] Financial record deletion is restricted to the signed-in user.

## 4. Application features

- [x] User registration and login.
- [x] Dashboard and financial summaries.
- [x] Income and expense management.
- [x] Budget management.
- [x] Financial goal tracking.
- [x] Administrator user management.
- [x] Password recovery functionality.

## 5. Testing and build

- [x] Automated JUnit tests are included.
- [x] Previous local verification completed with 22 passing tests.
- [x] Previous Maven WAR packaging completed successfully.
- [ ] Run the complete test suite after future code changes.
- [ ] Verify the packaged WAR on the deployment environment.

## 6. Deployment and maintenance

- [ ] Back up application configuration and database before major updates.
- [ ] Verify database connectivity on the deployment machine.
- [ ] Confirm the application works correctly on Apache Tomcat.
- [ ] Check application logs for unexpected errors.
- [ ] Keep documentation updated when application features change.

## 7. Repository maintenance

- [ ] Ensure no passwords, API keys, or credentials are committed.
- [ ] Keep `.env` files and database backups outside the repository.
- [ ] Review changes before committing.
- [ ] Maintain a separate backup of important project files.
