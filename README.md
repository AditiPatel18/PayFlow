# 💳 PayFlow – Digital Wallet & Banking System

PayFlow is a secure digital wallet and banking web application built using **Java, JSP, Servlets, JDBC, MySQL, and Apache Tomcat**. It allows users to manage their wallet, transfer money, view transaction history, and monitor financial activities through an intuitive dashboard.

---

## 🚀 Features

### 🔐 Authentication
- User Registration
- Secure Login & Logout
- Session Management
- Password Encryption (PBKDF2)
- Change Password

### 💰 Wallet Management
- View Wallet Balance
- Add Money
- Withdraw Money
- Real-time Balance Updates

### 💸 Money Transfer
- Transfer Money Between Users
- Balance Validation
- Transaction Status Tracking
- Secure Transfer Processing

### 📜 Transaction History
- Complete Transaction Records
- Search Transactions
- Filter by Type, Status, Date & Amount
- Sort Transactions
- Pagination

### 📊 Dashboard & Analytics
- Dynamic Wallet Balance
- Monthly Income
- Monthly Expenses
- Spending Analytics
- Recent Transactions

### ⚙️ Account Settings
- Update Profile Information
- Change Password
- Secure Account Management

---

# 🛠️ Tech Stack

### Frontend
- JSP
- HTML5
- CSS3
- JavaScript
- Bootstrap

### Backend
- Java
- Jakarta Servlet
- JDBC

### Database
- MySQL

### Server
- Apache Tomcat 10

### IDE
- Apache NetBeans

---

# 🏗️ Architecture

The project follows the **MVC (Model-View-Controller)** architecture.

```
PayFlow
│
├── src
│   ├── dao
│   ├── model
│   ├── servlet
│   ├── util
│   └── filter
│
├── web
│   ├── jsp
│   ├── css
│   ├── js
│   └── images
│
└── Database
```

---

# 📷 Screenshots

Add screenshots here after uploading them.

Example:

- 🏠 Landing Page
- 📊 Dashboard
- 💳 Wallet
- 💸 Transfer Money
- 📜 Transaction History
- 📈 Analytics
- ⚙️ Settings

---

# ⚙️ Installation

## Clone Repository

```bash
git clone https://github.com/AditiPatel18/PayFlow.git
```

Open the project in **Apache NetBeans**.

---

## Configure Database

Create a MySQL database.

Example:

```sql
CREATE DATABASE payflow;
```

Import the provided SQL file into MySQL.

Update your database credentials in the JDBC configuration.

---

## Configure Apache Tomcat

- Install Apache Tomcat 10
- Add Tomcat Server in NetBeans
- Set the project server to Tomcat

---

## Run Project

1. Build Project
2. Run Project
3. Open

```
http://localhost:8080/PayFlow
```

---

# 📌 Functional Modules

- User Authentication
- Wallet Management
- Deposit Money
- Withdraw Money
- Money Transfer
- Transaction History
- Dashboard Analytics
- Account Settings
- Change Password
- Search & Filter Transactions

---

# 🔒 Security Features

- Password Hashing using PBKDF2
- PreparedStatement (SQL Injection Prevention)
- Session-based Authentication
- Input Validation
- Authentication Filters
- Secure Password Verification

---

# 📈 Future Enhancements

- Email Notifications
- PDF Bank Statement
- Admin Dashboard
- Mobile Responsive Improvements
- OTP Verification
- Two-Factor Authentication

---

# 👩‍💻 Author

**Aditi Patel**

B.Tech Information Technology  
Dharmsinh Desai University

GitHub: https://github.com/AditiPatel18

---

# ⭐ If you like this project

Please consider giving it a ⭐ on GitHub!
