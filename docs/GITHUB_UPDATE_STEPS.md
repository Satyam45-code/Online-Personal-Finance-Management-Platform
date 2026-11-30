# Updating the existing GitHub repository (Windows 11)

Repository: https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform

## Recommended route: GitHub Desktop

1. Install/open GitHub Desktop and sign in to the GitHub account that owns the repository.
2. Choose **File → Clone repository** and select `Satyam45-code/Online-Personal-Finance-Management-Platform`.
3. Keep the cloned repository folder as the destination. This folder contains the `.git` metadata; do not delete it.
4. Make a backup copy of the cloned folder outside the repository.
5. Extract the supplied FINORA project ZIP. Copy the contents of its `FINORA` folder into the cloned repository folder, allowing files to be replaced. Do not copy any `.env` file or database backup into the repository.
6. In GitHub Desktop, inspect the **Changes** list. Confirm that only intended project files are changed/added and that no secrets, local database dumps, `target/`, or personal files are included.
7. Enter a summary such as `Prepare FINORA for Review 2` and choose **Commit to main**.
8. Choose **Push origin**. Open the repository page and verify the updated README and files.

## Alternative: Git command line

Open PowerShell in the parent folder where you want the repository:

```powershell
git clone https://github.com/Satyam45-code/Online-Personal-Finance-Management-Platform.git
cd Online-Personal-Finance-Management-Platform
```

Copy the contents of the extracted `FINORA` folder into this cloned folder (not the outer `FINORA` folder itself), then run:

```powershell
git status
git add README.md pom.xml .gitignore .env.example docs sql src
git status
git commit -m "Prepare FINORA for Review 2"
git push origin main
```

If `git status` shows `.env`, a database dump, or any password/credential file, stop and remove it from the staging area before committing. Never force-push and never delete the existing repository to upload this update.
