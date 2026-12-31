# Student Management System

A Java-based Student Management System using MySQL and JDBC.

## Features
- Add Student
- View Students
- Update Student
- Delete Student
- Input Validation

## Technologies Used
- Java
- MySQL
- JDBC
- VS Code

## Project Structure
- Main.java
- Student.java
- Database.java

## Author
Gulfan Khan

## How to Run

1. Install Java and MySQL.
2. Download the MySQL Connector/J JAR and place it inside the `lib` folder.
3. Open `schema.sql` in MySQL Workbench and run the entire script to create the database and table.
4. Set the `MYSQL_PASSWORD` environment variable.
5. Compile and run the project in PowerShell:

```powershell
javac -cp ".;lib/*" Main.java
java -cp ".;lib/*" Main
```
## Project Output

![Student Management System Menu](project-output.png)