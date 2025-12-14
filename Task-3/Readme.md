# 🏦 ATM System - Java Servlet Web Application

A comprehensive ATM (Automated Teller Machine) simulation system built using Java Servlets, JSP, HTML, and CSS. This project demonstrates enterprise-level web application development with session management, MVC architecture, and secure banking operations.

## 📋 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [Usage Guide](#usage-guide)
- [Sample User Accounts](#sample-user-accounts)
- [Architecture](#architecture)
- [API Endpoints](#api-endpoints)
- [Screenshots](#screenshots)


## ✨ Features

### Core Functionalities

1. **User Authentication**
   - Secure login with User ID and PIN
   - Session management
   - Automatic logout functionality

2. **Account Management**
   - View current balance
   - Display account information
   - User profile details

3. **Transaction Operations**
   - **Withdraw**: Remove funds with balance validation
   - **Deposit**: Add funds to account
   - **Transfer**: Send money to other accounts
   - **Transaction History**: View complete transaction log

4. **Security Features**
   - Session-based authentication
   - PIN validation
   - Insufficient balance checks
   - Input validation

5. **User Interface**
   - Responsive design
   - Clean and intuitive layout
   - Real-time feedback
   - Error and success notifications

## 🛠️ Technologies Used

- **Backend**: Java Servlets (Servlet API 4.0+)
- **Frontend**: HTML5, CSS3, JavaScript
- **Server**: Apache Tomcat 9.0+
- **Build Tool**: Maven (optional)
- **JDK**: Java 8 or higher
- **Architecture**: MVC (Model-View-Controller) Pattern

## 📁 Project Structure

```
ATM-Servlet-System/
│
├── src/
   └── main/
        ├── java/
        │   └── com/
        │       └── atm/
        │           |
        │           ├── User.java
        │           ├── Account.java
        │           ├── Transaction.java
        │           ├── UserDatabase.java
        │           ├── LoginServlet.java
        │           ├── DashboardServlet.java
        │           ├── WithdrawServlet.java
        │           ├── DepositServlet.java
        │           ├── TransferServlet.java
        │           ├── TransactionHistoryServlet.java
        │           └── LogoutServlet.java
        │
        └── webapp/
            ├── WEB-INF/
            │   ├── web.xml
            │   └── lib/
            │
            ├── style.css
            ├── index.jsp
            ├── dashboard.jsp
            ├── withdraw.jsp
            ├── deposit.jsp
            ├── transfer.jsp
            └── transactions.jsp
```

## 📋 Prerequisites

Before running this application, ensure you have:

- **Java Development Kit (JDK)**: Version 8 or higher
- **Apache Tomcat Server**: Version 9.0 or higher
- **IDE** (Optional but recommended): Eclipse, IntelliJ IDEA, or NetBeans
- **Maven** (Optional): For dependency management

## 🚀 Installation & Setup

### Method 1: Using IDE (Eclipse/IntelliJ)

1. **Clone or Download the Project**
   ```bash
   git clone <repository-url>
   cd ATM-Servlet-System
   ```

2. **Import into IDE**
   - **Eclipse**: File → Import → Existing Projects into Workspace
   - **IntelliJ IDEA**: File → Open → Select project folder

3. **Configure Tomcat Server**
   - Add Tomcat server to your IDE
   - Configure deployment settings

4. **Add Servlet API Library**
   - Right-click project → Build Path → Add External JARs
   - Add `servlet-api.jar` from Tomcat's `lib` folder

### Method 2: Using Maven

1. **Create Maven Project**
   ```bash
   mvn archetype:generate -DgroupId=com.atm -DartifactId=atm-system
   ```

2. **Add Dependencies to pom.xml**
   ```xml
   <dependencies>
       <dependency>
           <groupId>javax.servlet</groupId>
           <artifactId>javax.servlet-api</artifactId>
           <version>4.0.1</version>
           <scope>provided</scope>
       </dependency>
   </dependencies>
   ```

3. **Build Project**
   ```bash
   mvn clean install
   ```

### Method 3: Manual Setup

1. **Create Project Structure** as shown above

2. **Compile Java Files**
   ```bash
   javac -cp /path/to/servlet-api.jar -d WEB-INF/classes src/com/atm/**/*.java
   ```

3. **Create WAR File**
   ```bash
   jar -cvf atm-system.war *
   ```

4. **Deploy to Tomcat**
   - Copy WAR file to Tomcat's `webapps` folder
   - Start Tomcat server

## ▶️ Running the Application

### Starting the Server

1. **Start Tomcat Server**
   - Via IDE: Right-click project → Run As → Run on Server
   - Via Command Line:
     ```bash
     cd /path/to/tomcat/bin
     ./startup.sh   # Linux/Mac
     startup.bat    # Windows
     ```

2. **Access the Application**
   - Open browser and navigate to:
   ```
   http://localhost:8080/atm-system/
   ```

3. **Login with Demo Credentials** (see below)

### Stopping the Server

```bash
cd /path/to/tomcat/bin
./shutdown.sh   # Linux/Mac
shutdown.bat    # Windows
```

## 📖 Usage Guide

### 1. Login
- Enter User ID and 4-digit PIN
- Click "Login" button
- Invalid credentials will show error message

### 2. Dashboard
- View current balance
- See account information
- Access all ATM operations

### 3. Withdraw Money
- Enter withdrawal amount (minimum ₹100)
- System validates sufficient balance
- Confirms transaction and updates balance

### 4. Deposit Money
- Enter deposit amount (minimum ₹100)
- Instantly updates account balance
- Records transaction

### 5. Transfer Money
- Enter recipient account number
- Enter transfer amount
- Validates balance and processes transfer

### 6. View Transactions
- See complete transaction history
- View date, type, and amount
- Color-coded credits (green) and debits (red)

### 7. Logout
- Click "Quit" or "Logout" button
- Ends session securely
- Returns to login page

## 👥 Sample User Accounts For Test Case

### Account 1
- **User ID**: `1001`
- **PIN**: `1234`
- **Name**: Athiresh
- **Account Number**: ACC1234567890
- **Initial Balance**: ₹50,000

### Account 2
- **User ID**: `1002`
- **PIN**: `5678`
- **Name**: Dhanusha
- **Account Number**: ACC9876543210
- **Initial Balance**: ₹75,000

### Account 3
- **User ID**: `1003`
- **PIN**: `9012`
- **Name**: Bhanu
- **Account Number**: ACC5555666677
- **Initial Balance**: ₹100,000

## 🏗️ Architecture

### MVC Pattern Implementation

#### Model Layer
- **User.java**: User entity with credentials
- **Account.java**: Account details and balance
- **Transaction.java**: Transaction records
- **UserDatabase.java**: In-memory data storage

#### Controller Layer (Servlets)
- **LoginServlet**: Handles authentication
- **DashboardServlet**: Main menu controller
- **WithdrawServlet**: Processes withdrawals
- **DepositServlet**: Processes deposits
- **TransferServlet**: Handles transfers
- **TransactionHistoryServlet**: Displays transaction log
- **LogoutServlet**: Session termination

#### View Layer (JSP)
- JSP pages for UI rendering
- HTML/CSS for presentation
- JavaScript for client-side validation

### Session Management
- HttpSession for user state
- Secure session handling
- Automatic timeout configuration

## 🔌 API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/login` | POST | User authentication |
| `/dashboard` | GET | Main dashboard |
| `/withdraw` | GET/POST | Withdraw money |
| `/deposit` | GET/POST | Deposit money |
| `/transfer` | GET/POST | Transfer funds |
| `/transactions` | GET | View transaction history |
| `/logout` | GET | End session |

## 📸 Screenshots

### Login Screen
- Clean authentication interface
- User ID and PIN input fields
- Demo credentials display

### Dashboard
- Current balance display
- Menu with all operations
- User information header

### Transaction Operations
- Withdrawal interface with validation
- Deposit form
- Transfer form with recipient details

### Transaction History
- Chronological transaction list
- Color-coded amounts
- Date and type information


## 🐛 Troubleshooting

### Common Issues

**Issue**: 404 Error when accessing application
- **Solution**: Check Tomcat deployment, verify context path

**Issue**: ClassNotFoundException
- **Solution**: Ensure servlet-api.jar is in classpath

**Issue**: Session lost on refresh
- **Solution**: Check session timeout configuration in web.xml

**Issue**: Servlet not found
- **Solution**: Verify servlet mappings in web.xml