# jdbc-learning-project
# JDBC Learning Project (Java + MySQL)

##  Overview

This project contains my hands-on practice with JDBC (Java Database Connectivity) using MySQL.
It covers core database operations, connection handling, and advanced concepts like PreparedStatement and batch processing.

This repository is meant for:

* Understanding JDBC step-by-step
* Revising concepts quickly in the future


##  Technologies Used

* Java
* MySQL
* JDBC API
* Eclipse IDE


## Key Concepts Covered

* Loading JDBC Driver
* Establishing Database Connection
* Executing SQL Queries
* CRUD Operations (Create, Read, Update, Delete)
* Using Statement vs PreparedStatement
* Handling ResultSet
* Exception Handling (try-catch-finally)
* Batch Processing

##  File-wise Explanation

### 🔹 DBUtil.java

* Utility class to simplify JDBC operations
* Loads driver using static block
* Provides reusable `getConnection()` method
* Contains overloaded `close()` methods for resource management
  ✅ Helps avoid repeated code

### 🔹 LaunchApp1.java (INSERT using Statement)

* Basic JDBC program
* Steps:

  1. Load driver
  2. Create connection
  3. Create Statement
  4. Execute INSERT query
* Demonstrates `executeUpdate()`


### 🔹 LaunchApp2.java (UPDATE using Statement)

* Updates student age using SQL
* Uses `executeUpdate()`
* Shows how to modify existing records

### 🔹 LaunchApp3.java (SELECT using Statement)

* Retrieves all records from table
* Uses `ResultSet`
* Demonstrates:

  * `rs.next()` loop
  * Accessing data by column name

### 🔹 LaunchApp4.java (DELETE + Exception Handling)

* Deletes record from database
* Uses proper `try-catch-finally`
* Ensures resources are closed even on error
  ✅ Important for real-world coding

### 🔹 LaunchApp6.java (INSERT using PreparedStatement)

* Takes user input using Scanner
* Uses `PreparedStatement`
* Prevents SQL injection
* Demonstrates parameter binding (`?`)


### 🔹 LaunchApp7.java (UPDATE using PreparedStatement)

* Updates record using user input
* Uses parameterized query
* Safer and more flexible than Statement

### 🔹 LaunchApp8.java (DELETE using PreparedStatement)

* Deletes record based on user input
* Uses `PreparedStatement`
* Demonstrates dynamic query execution

### 🔹 LaunchAPP9.java (SELECT with Condition)

* Fetches specific record using ID
* Uses `PreparedStatement` + `ResultSet`
* Handles case when record does not exist

### 🔹 LaunchApp10.java (Batch Processing)

* Executes multiple SQL updates in one go
* Uses `addBatch()` and `executeBatch()`
* Improves performance for bulk operations
  ✅ Advanced JDBC concept

##  Database Used

**Database Name:** `jdbclearning`
**Table Name:** `studentinfo`

### Sample Table Structure:

```sql
CREATE TABLE studentinfo (
    id INT PRIMARY KEY,
    sname VARCHAR(50),
    sage INT
);
```

---

##  How to Run

1. Install MySQL and create database `jdbclearning`
2. Create table `studentinfo`
3. Update DB credentials in `DBUtil.java`
4. Add MySQL Connector JAR to project
5. Run each class individually

---

##  Notes

* MySQL should be running on port `3306`
* Default user: `root`
* Password is set in code (can be changed)
* Some files use hardcoded values, others use user input

##  What I Learned

* Complete flow of JDBC from connection to execution
* Difference between Statement and PreparedStatement
* Importance of resource management
* How to interact with database using Java
* Performance optimization using batch processing

##  Future Improvements

* Combine all operations into one menu-driven project
* Add validation and error handling
* Use connection pooling
* Build GUI (Swing/JavaFX)

##  Author

Yathika P Amin

⭐ This project represents my foundational learning in JDBC and database interaction using Java.
