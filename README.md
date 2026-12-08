# ATM Interface – Java Project

## Internship
Oasis Infobyte – Java Development Internship (OIBSIP)

## Project Overview
The ATM Interface is a console-based Java application that simulates basic ATM operations. It allows users to securely log in using their User ID and PIN and perform banking transactions.

## Features
- User authentication with a maximum of 3 attempts.
- Check account balance.
- Withdraw money.
- Deposit money.
- Transfer money between accounts.
- View transaction history.
- Validate recipient accounts.
- Prevent transfers to the same account.

## Technologies Used
- Java
- Object-Oriented Programming
- ArrayList
- Scanner
- Java Date and Time API

## Project Structure
```text
Java-Task3-ATMInterface/
│
├── Main.java
├── ATM.java
├── Account.java
├── Bank.java
├── Transaction.java
├── README.md
│
└── screenshots/
    ├── 01-login.png
    ├── 02-deposit-balance.png
    ├── 03-withdrawal.png
    ├── 04-successful-transfer.png
    └── 05-invalid-transfer.png
```

## Test Login Details

| User ID | PIN | Initial Balance |
|---|---|---|
| user123 | 1234 | Rs. 10,000 |
| user456 | 5678 | Rs. 15,000 |

## How to Run

1. Open the project folder in VS Code.
2. Open the terminal.
3. Compile the Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java Main
```

## Learning Outcomes
- Understanding Java classes and objects.
- Using constructors and methods.
- Implementing encapsulation.
- Working with ArrayList.
- Handling user input.
- Implementing basic banking operations.

## Note
This is an educational console-based project. Account information and transaction history are stored in memory and reset when the application closes.