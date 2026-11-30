# Updating an existing local FINORA database without deleting finance records

This procedure is intended for the original `personal_finance` database. It does not drop the database or delete transaction, budget, goal, or user rows.

## 1. Back up first (required)

In MySQL Workbench:

1. Open **Server → Data Export**.
2. Select the `personal_finance` schema.
3. Select **Dump Structure and Data**.
4. Choose **Export to Self-Contained File** and save the `.sql` backup somewhere outside the project folder.
5. Click **Start Export** and confirm the export completes.

Do not proceed until the backup file exists.

## 2. Apply the updated schema and demo-account migration

1. Open `sql/personal_finance.sql` in MySQL Workbench.
2. Confirm the active schema is `personal_finance` (the script also selects it).
3. Execute the script.

The script uses `CREATE DATABASE IF NOT EXISTS`, `CREATE TABLE IF NOT EXISTS`, targeted `UPDATE`, and `INSERT IGNORE`. It contains no `DROP`, `TRUNCATE`, or blanket delete statements. Existing financial records remain in place. The two original sample accounts are changed from their original sample plaintext passwords to a BCrypt hash for the local demo password `password` only when their stored values are still `1234` or `admin123`.

## 3. Existing non-demo user accounts

The updated `UserDAO` includes a temporary compatibility path: when an existing account successfully signs in with its old plaintext password, and that password meets the new 8-character / 72-byte policy, the application upgrades that one password column to BCrypt. It does not modify the user's transactions, budgets, goals, or profile.

Legacy passwords shorter than 8 characters cannot be upgraded through this path; reset those accounts' passwords using a trusted administrative process. Do not keep using plaintext passwords after migration.

## 4. Configure the application

Set `DB_USER` and `DB_PASSWORD` in the same Windows PowerShell session from which Tomcat is started. Never put real credentials in GitHub or in `.env.example`.

## 5. Verify the data

After the application starts, sign in and confirm that the existing transaction, budget, and goal records are still visible. If any data appears missing, stop the application and restore from the backup before making further changes.
