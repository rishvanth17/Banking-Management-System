# 🏦 Banking Management System

A console-based **Banking Management System** built using **Core Java, JDBC, and MySQL**. This project demonstrates bank account management with CRUD operations, deposit and withdrawal functionality, balance enquiry, account management, exception handling, and database connectivity using Object-Oriented Programming concepts.

---

# 📖 About the Project

The Banking Management System is designed to manage customer bank accounts in a secure and efficient way. It allows users to create Savings and Current accounts, deposit money, withdraw money, check account balance, view account details, delete accounts, and manage records stored in a MySQL database.

This project was developed to strengthen my understanding of **Core Java, JDBC, SQL, MySQL, and Object-Oriented Programming (OOP)** while implementing a menu-driven banking application with real database connectivity.

---

# ✨ Features

🏦 Create Savings Account

💳 Create Current Account

💰 Deposit Money

💸 Withdraw Money

📊 Check Account Balance

👤 View Account Details

❌ Delete Account

🔍 Search Account using Account Number

✅ Input Validation

⚠ Exception Handling

🗄️ MySQL Database Connectivity

📋 Menu Driven Console Application

---

# 🛠️ Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- IntelliJ IDEA
- MySQL Connector/J

---

# 📂 Project Structure

```text
BankingManagementSystem
│
├── src
│   ├── DBConnection.java
│   ├── Main.java
│   ├── BankAccount.java
│   ├── SavingsAccount.java
│   └── CurrentAccount.java
│
├── bank.sql
│
└── README.md
```

---

# 🗄️ Database Schema

### Database

```sql
CREATE DATABASE bankdb;
USE bankdb;
```

### Bank Account Table

```sql
CREATE TABLE bank_account (

    account_number INT PRIMARY KEY,

    name VARCHAR(100),

    account_type VARCHAR(20),

    balance DOUBLE

);
```

---

# 🚀 How to Run the Project

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-github-username/Banking-Management-System.git
```

---

### 2️⃣ Open in IntelliJ IDEA

Import the project into IntelliJ IDEA.

---

### 3️⃣ Create the Database

Create the **bankdb** database and the **bank_account** table in MySQL.

---

### 4️⃣ Configure Database Connection

Update your database credentials inside

```
DBConnection.java
```

Example

```java
String url = "jdbc:mysql://localhost:3306/bankdb";

String username = "root";

String password = "your_password";
```

---

### 5️⃣ Add MySQL JDBC Driver

Download **MySQL Connector/J** and add the JAR file to your project's libraries.

---

### 6️⃣ Run the Application

Run

```
Main.java
```

---

# 💻 Sample Console Output

```text
========================================
      BANKING MANAGEMENT SYSTEM
========================================

1. Create Bank Account
2. Deposit
3. Withdraw
4. Check Balance
5. Account Details
6. Delete Account
7. Exit

Enter Your Choice :
```

---

# 🏗️ Project Architecture

```text
                  Main.java
                       │
                       ▼
                BankAccount.java
                       │
        ┌──────────────┴──────────────┐
        ▼                             ▼
SavingsAccount.java          CurrentAccount.java
                       │
                       ▼
              DBConnection.java
                       │
                       ▼
                MySQL Database
```

---

# 📚 Concepts Covered

- Core Java
- Object-Oriented Programming (OOP)
- Inheritance
- Abstraction
- JDBC
- MySQL
- CRUD Operations
- PreparedStatement
- ResultSet
- SQL Queries
- Exception Handling
- Input Validation
- Menu Driven Programming

---

# 📸 Screenshots

Add your project screenshots inside a folder named **screenshots**.

Example

```text
screenshots/
│
├── menu.png
├── create-account.png
├── deposit.png
├── withdraw.png
├── balance.png
├── account-details.png
├── delete-account.png
└── database.png
```

Then they will appear like this

```md
![Main Menu](screenshots/menu.png)

![Create Account](screenshots/create-account.png)

![Deposit](screenshots/deposit.png)

![Withdraw](screenshots/withdraw.png)

![Balance](screenshots/balance.png)

![Account Details](screenshots/account-details.png)

![Database](screenshots/database.png)
```

---

# 🎯 Learning Outcomes

Through this project, I learned:

- Building a Java console application
- Connecting Java with MySQL using JDBC
- Performing CRUD operations
- Implementing Banking Transactions
- Applying Object-Oriented Programming concepts
- Writing SQL queries using PreparedStatement
- Working with ResultSet
- Handling exceptions
- Validating user input
- Managing database connectivity

---

# 🚀 Future Enhancements

- User Authentication
- Transaction History
- Fund Transfer
- Mini Statement
- Interest Calculation
- Password Encryption
- ATM Simulation
- GUI using JavaFX
- Spring Boot Web Version
- REST API Integration

---

# 👨‍💻 Author

**Rishvanth**

BE Electronics and Communication Engineering

Aspiring Java Backend Developer

---

⭐ If you found this project useful, consider giving it a **Star** on GitHub.
