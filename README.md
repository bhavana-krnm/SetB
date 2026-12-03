# Student Management System

## Overview
Student Management System is a Java-based console application developed using JDBC and MySQL. The project demonstrates Core Java, OOP concepts, MySQL database operations, and JDBC CRUD functionality.

## Technologies Used
- Java
- JDBC
- MySQL
- SQL
- Object-Oriented Programming

## Project Modules

### Section A - Core Java Programs
- Even or Odd using Ternary Operator
- Largest of Three Numbers
- Multiplication Table using For Loop
- Sum of Digits of a Number
- Palindrome Number

### Section B - MySQL Queries
- Create Database
- Create Table
- Insert Record
- Select Records with Condition
- Update Records

### Section C - OOP Concepts

#### Student Class
- Private Variables
- Parameterized Constructor
- Getter Methods
- Setter Methods
- displayDetails() Method

#### Inheritance and Method Overriding
- Parent Class: Student
- Child Class: ScholarshipStudent
- Method Overriding
- Display Student and Scholarship Details

### Section D - JDBC CRUD Application

Database Name: `college_db`

Table Name: `students`

| Column Name | Data Type |
|------------|------------|
| student_id | INT |
| student_name | VARCHAR(100) |
| age | INT |
| department | VARCHAR(50) |
| marks | DOUBLE |

## Features

### Student Management Operations
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Exit

## Database Setup

### Create Database

```sql
create database college_db;
```

### Use Database

```sql
use college_db;
```

### Create Table

```sql
create table students(
    student_id int,
    student_name varchar(100),
    age int,
    department varchar(50),
    marks double
);
```

### Sample Record

```sql
insert into students
values(101,'Bhavana',21,'AI',90);
```

## JDBC Concepts Used
- DriverManager
- Connection
- PreparedStatement
- Statement
- ResultSet
- executeUpdate()
- executeQuery()

## Learning Outcomes
- Java Fundamentals
- Conditional Statements
- Loops
- String Handling
- OOP Concepts
- Inheritance
- Method Overriding
- MySQL Database Management
- JDBC Connectivity
- CRUD Operations
- Method Overriding
- MySQL Database Management
- JDBC

## Author
Bhavana 
