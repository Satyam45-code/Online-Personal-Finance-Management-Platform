# Comparison: original laptop ZIP vs GitHub-downloaded ZIP

Sources:
- Original laptop archive: `Personal finance management platform main(2).zip` (35 files)
- GitHub-downloaded archive: `Online-Personal-Finance-Management-Platform-main.zip` (41 files)

Every file in the original laptop archive was present in the GitHub-downloaded archive. The GitHub archive added `.gitignore`, `docs/REVIEW2_CHECKLIST.md`, BCrypt/security code and JUnit tests. No laptop-only files were found.

## Key differences in the GitHub archive

- `pom.xml`: BCrypt and JUnit 5 dependencies.
- `UserDAO.java` / `PasswordUtil.java`: BCrypt password hashing and verification replaced plaintext handling.
- `SecurityFilter.java`: authentication, ADMIN authorization and POST CSRF validation.
- `LoginServlet.java`: session ID rotation after login.
- Logout and finance deletions use POST; deletes are scoped to the signed-in user.
- Models and DAOs use `BigDecimal` / `setBigDecimal` rather than `double` / `setDouble`.
- Database credentials come from environment variables.
- README documents architecture, database setup, tests and known limitations.

## Additional Review 2 hardening in this working copy

- Added public self-registration that always creates USER accounts.
- Added HTML escaping for user-controlled text in the main JSP pages and tests.
- Added BCrypt's 72 UTF-8 byte limit.
- Added currency scale/range validation for MySQL `DECIMAL(12,2)`.
- Added environment-variable validation and optional `DB_URL`.
- Added a 20-minute session timeout, HTTP-only session cookie and no-store response header.
- Added database ERD documentation and improved setup/checklist docs.
- Removed a decorative fixed 35% budget progress bar that did not represent actual spending.

## Verification boundary

The archives and source files were inspected. Maven is not installed in the preparation environment, so `mvn clean test` and `mvn clean package` have not been run here. Run them on the project laptop before claiming a successful build or deployment.
