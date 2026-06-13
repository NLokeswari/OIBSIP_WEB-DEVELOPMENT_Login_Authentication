# Java Login Authentication System

## 📌 Project Overview

This project is a **Console-Based Login Authentication System** developed using **Java**, **JDBC**, and **MySQL**. It allows users to register, log in, and access a secured page after successful authentication.

The application connects to a MySQL database using the MySQL Connector/J JDBC driver and demonstrates database connectivity, user authentication, and CRUD concepts.

---

## ✨ Features

* User Registration
* User Login Authentication
* Username Validation
* Secure Database Connectivity using JDBC
* Access to Secured Page After Login
* MySQL Database Integration
* Console-Based User Interface

---

## 🛠️ Technologies Used

* Java
* JDBC (Java Database Connectivity)
* MySQL Database
* MySQL Connector/J (JAR File)
* VS Code

---

## 📂 Project Structure

```text
LoginSystem/
│
├── src/
│   ├── DBConnection.java
│   └── AuthSystem.java
│
├── lib/
│   └── mysql-connector-j-x.x.x.jar
│
└── README.md
```

---

## 🗄️ Database Setup

### Create Database

```sql
CREATE DATABASE login_system;
```

### Use Database

```sql
USE login_system;
```

### Create Users Table

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);
```

---

## ⚙️ Configure Database Connection

Update the database credentials in `DBConnection.java`.

```java
private static final String URL =
"jdbc:mysql://localhost:3306/login_system";

private static final String USER = "root";

private static final String PASSWORD = "your_password";
```

---

## 📦 JDBC Driver

Download and add the MySQL JDBC Driver:

* mysql-connector-j-x.x.x.jar

Add the JAR file to your project's classpath before running the application.

---

## 🚀 How to Run

### Compile

```bash
javac -cp ".;mysql-connector-j-x.x.x.jar" *.java
```

### Run

```bash
java -cp ".;mysql-connector-j-x.x.x.jar" AuthSystem
```

---

## 📋 Application Menu

```text
===== LOGIN SYSTEM =====

1. Register
2. Login
3. Exit
```

### Register

* Enter a unique username.
* Enter a password.
* User details are stored in the MySQL database.

### Login

* Enter registered credentials.
* Successful login grants access to the secured page.

### Secured Page

```text
===== SECURED PAGE =====

Welcome Username
Only logged-in users can access this page.

========================
```

---

## 🎯 Learning Outcomes

Through this project, I learned:

* Java Fundamentals
* JDBC Connectivity
* MySQL Database Operations
* SQL Queries
* Prepared Statements
* ResultSet Handling
* User Authentication Logic
* Exception Handling
* Project Structure and Organization

---

## 🔮 Future Enhancements

* Password Hashing using BCrypt
* Password Reset Functionality
* Email Verification
* GUI using Java Swing or JavaFX
* Role-Based Authentication
* Session Management
* Login Attempt Limitation

---

## 📸 Sample Output

```text
===== LOGIN SYSTEM =====

1. Register
2. Login
3. Exit

Choose Option: 1

Enter Username: lokeswari
Enter Password: ********

Registration Successful!
```

```text
Choose Option: 2

Enter Username: lokeswari
Enter Password: ********

Login Successful!
```

---

## 👩‍💻 Author

**Nunna Lokeswari**

Aspiring Full Stack Developer passionate about Java, MySQL, Web Development, and building real-world projects.

---

⭐ If you found this project useful, consider giving it a star on GitHub!
