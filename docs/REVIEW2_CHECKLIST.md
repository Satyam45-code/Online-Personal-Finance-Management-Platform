# Review 2 readiness checklist

## Java web project rubric

### Code quality and testing — 10 marks
- [x] Servlet/JSP project has a modular package structure (web, service, DAO, model, security).
- [x] MySQL schema and JDBC connectivity are documented.
- [x] Passwords are BCrypt hashed; raw passwords are not returned in mapped user objects.
- [x] Session authentication and admin role authorization are enforced by a servlet filter.
- [x] CSRF token checks cover POST requests; state changes and logout use POST.
- [x] Transaction, budget, and goal deletion is scoped to the signed in user.
- [x] Financial amounts use Java `BigDecimal` and MySQL `DECIMAL(12,2)`.
- [x] Automated unit tests cover password handling, financial validation, and the SQL demo hash.
- [x] Setup and run instructions are in the README.
- [ ] Demo the packaged WAR on the review computer with the database configured.
- [ ] Capture final screenshots from the running application and place them in the presentation.

### Teamwork and collaboration — 5 marks
- [ ] Add all team member names and each member's contribution to the presentation.
- [ ] Ensure each team member can explain one project area (database, servlet/service flow, security, or UI).
- [ ] Verify the GitHub repository is public and current before submission.

### Innovation / extra effort — 2 marks
- [x] Dashboard, expense categories, budgets, and financial goal progress are included.
- [x] Added security controls and precise currency calculations beyond the initial feature set.
- [ ] Prepare a short live walkthrough of adding an expense and setting a savings goal.

## GUI-based rubric applicability

This project is a Java web application, not a desktop GUI project. If the review form applies the GUI-based rubric, demonstrate the servlet endpoints and form submissions and confirm the assessor accepts the web implementation for that category.

## Submission items

- [x] Public repository link: https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform
- [x] README with requirements, setup, test and run steps.
- [ ] Upload the presentation file through the provided submission form.
- [ ] Confirm the uploaded file opens and the repository URL is correct.
