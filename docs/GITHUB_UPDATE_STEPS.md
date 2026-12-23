# Updating the FINORA GitHub Repository (Windows 11)

Repository: https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform

## Recommended route: GitHub Desktop

1. Open GitHub Desktop and sign in to your GitHub account.
2. Select File > Clone repository.
3. Choose `Satyam45-code/Online-Personal-Finance-Management-Platform`.
4. Make a backup copy of the cloned repository.
5. Copy the required FINORA project files into the cloned repository folder.
6. Never copy `.env` files, database dumps, passwords, credentials, or personal backup files.
7. Review the Changes list carefully.
8. Enter a meaningful commit summary, such as `Update project documentation`.
9. Select Commit to main, then Push origin.
10. Verify the updated files on GitHub.

## Alternative: Git command line

Open PowerShell in the parent folder where you want the repository:

```powershell
git clone https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform.git
cd Online-Personal-Finance-Management-Platform
```

Copy the required project files into the cloned repository, then run:

```powershell
git status
git add -n README.md pom.xml .gitignore .env.example docs sql src
git add README.md pom.xml .gitignore .env.example docs sql src
git status
git diff --cached
```

Review the staged changes. Never commit `.env` files, database dumps, passwords, credentials, or personal backup files.

When the changes are correct:

```powershell
git commit -m "Update project documentation"
git push origin main
```

## Important precautions

- Never commit passwords, API keys, or other secrets.
- Keep database backups outside the Git repository.
- Do not delete the `.git` directory.
- Review `git status` before every commit.
- Keep a separate backup before major updates.
