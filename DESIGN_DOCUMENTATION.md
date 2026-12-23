
# Design Documentation
## Java Database & JDBC Management System

### 1. Project Overview

This project is a Java-based Student Management System connected to a MySQL database using JDBC.

It allows users to manage student information through a command-line interface.

### 2. System Architecture

The application follows a simple three-layer structure:

1. User Interface Layer – StudentManagementSystem.java
2. Data Access Layer – StudentDAO.java
3. Database Connection Layer – DBConnection.java

The Student class represents student information.

### 3. Class Responsibilities

#### DBConnection
- Establishes a connection to MySQL.
- Uses DriverManager to obtain database connections.
- Handles SQL connection exceptions.

#### Student
- Represents student details.
- Stores ID, name, email, course, and age.
- Provides getter and setter methods.

#### StudentDAO
- Performs database operations.
- Uses PreparedStatement for SQL queries.
- Supports Create, Read, Update, and Delete operations.
- Searches student records using student ID.

#### StudentManagementSystem
- Provides the console menu.
- Accepts user input.
- Calls StudentDAO methods.
- Displays operation results.

### 4. Database Design

Database: student_management

Table: students

| Column | Data Type | Description |
|---|---|---|
| id | INT | Primary Key |
| name | VARCHAR(100) | Student Name |
| email | VARCHAR(150) | Unique Email |
| course | VARCHAR(100) | Course Name |
| age | INT | Student Age |
| created_at | TIMESTAMP | Record Creation Time |

### 5. JDBC Workflow

1. Load the JDBC driver through the MySQL Connector/J dependency.
2. Establish a database connection.
3. Prepare an SQL statement.
4. Execute the SQL query.
5. Process the ResultSet when retrieving records.
6. Close database resources automatically using try-with-resources.

### 6. CRUD Operations

- Create: Insert new student records.
- Read: Retrieve all student records.
- Update: Modify existing student information.
- Delete: Remove student records.
- Search: Retrieve a student using their ID.

### 7. Security and Validation

- PreparedStatement is used for parameterized SQL queries.
- User input is validated before database operations.
- Database resources are closed using try-with-resources.
- Database credentials should not be committed to public repositories.
- Email uniqueness is enforced by the database.

### 8. Testing Plan

| Test | Expected Result |
|---|---|
| Add student | Student record inserted |
| View students | Records displayed |
| Search valid ID | Student details displayed |
| Search invalid ID | Student not found |
| Update student | Record updated |
| Delete student | Record deleted |
| Duplicate email | Database rejects duplicate |

### 9. Future Enhancements

- Add transaction management using commit and rollback.
- Add login and authentication.
- Develop a graphical user interface.
- Add automated unit tests.
- Improve database credential management.

### 10. Conclusion

This project demonstrates the integration of Java and MySQL using JDBC.

It provides practical experience in database connectivity, SQL queries, PreparedStatement, and CRUD operations.
