# Student Management System

A desktop Student Management System built with Java Swing and SQLite.

## Features
- Dashboard with student count
- Add, update, delete and search students
- Student list in a sortable table
- Local SQLite database (created automatically)
- Input validation and confirmation dialogs

## Requirements
- JDK 17 or later
- Eclipse IDE with Maven support (Eclipse IDE for Java Developers)

## Run in Eclipse
1. Extract this ZIP file.
2. Open Eclipse and choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `StudentManagementSystem` folder and click **Finish**.
4. Wait for Maven to download the SQLite JDBC dependency.
5. Open `src/main/java/com/studentmanagement/Main.java`.
6. Right-click → **Run As → Java Application**.

The database file `students.db` is created in the project working directory automatically.

## Run from terminal
From the project folder:
```bash
mvn clean package
mvn exec:java -Dexec.mainClass="com.studentmanagement.Main"
```
If you do not have the Maven exec plugin configured, simply run `com.studentmanagement.Main` from Eclipse.

## Push to GitHub
1. Create a new empty repository on GitHub.
2. Open a terminal in this project folder and run:
```bash
git init
git add .
git commit -m "Initial Student Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
Replace the URL with your own GitHub repository URL.

## Notes
- Uses Java Swing for the graphical interface; it is not console-based.
- SQLite stores data locally in `students.db`.
- Do not upload your personal database file to GitHub; it is excluded by `.gitignore`.
