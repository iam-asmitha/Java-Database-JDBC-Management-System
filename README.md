
# Java Database & JDBC Management System

## Project Overview

The Java Database & JDBC Management System is a console-based application developed using Java and MySQL.

It demonstrates how Java applications connect with relational databases using JDBC and perform database operations.

## Technologies Used

- Java
- MySQL
- JDBC
- SQL
- VS Code

## Features

- Add new student records
- View all student records
- Search students by ID
- Update student details
- Delete student records
- Store student information in MySQL database
- Use PreparedStatement for database queries

## JDBC Concepts

- JDBC Architecture
- Database Connection
- DriverManager
- Connection
- PreparedStatement
- ResultSet
- executeQuery()
- executeUpdate()
- Exception Handling

## Database Structure

Database Name: student_management

Table Name: students

| Column | Data Type |
|---|---|
| id | INT |
| name | VARCHAR(100) |
| email | VARCHAR(150) |
| course | VARCHAR(100) |
| age | INT |
| created_at | TIMESTAMP |

## Project Structure

```text
Java-Database-JDBC-Management-System/
│
├── src/
│   ├── DBConnection.java
│   ├── Student.java
│   ├── StudentDAO.java
│   └── StudentManagementSystem.java
│
├── database/
│   └── schema.sql
│
├── README.md
├── DESIGN_DOCUMENTATION.md
└── .gitignore
```

## Setup Instructions

1. Install Java JDK.
2. Install MySQL Server.
3. Create the database by executing database/schema.sql.
4. Add the MySQL Connector/J library to the project.
5. Configure the database username and password.
6. Compile and run the Java application.

## Run the Application

Compile the Java files with the MySQL Connector/J JAR available:

```bash
javac -cp ".;lib/mysql-connector-j.jar" -d out src/*.java
```

Run the application:

```bash
java -cp "out;lib/mysql-connector-j.jar" StudentManagementSystem
```

## Learning Outcomes

- Understanding relational database concepts.
- Connecting Java with MySQL using JDBC.
- Performing CRUD operations.
- Using PreparedStatement for parameterized SQL queries.
- Managing database records through a Java CLI application.

## Conclusion

This project provides practical experience in Java database connectivity and demonstrates how JDBC can be used to build database-driven applications.
