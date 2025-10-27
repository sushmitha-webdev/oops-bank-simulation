# Java Bank Account Simulation

This repository contains a simple Java application that simulates basic bank account operations using Object-Oriented Programming (OOP) principles. It allows for account creation, deposits, withdrawals, and maintains a transaction history. The currency used in this simulation is Indian Rupees (INR).

## Features

-   **Account Creation**: Create bank accounts with an account number, account holder name, and initial balance.
-   **Deposit Functionality**: Add funds to the account.
-   **Withdrawal Functionality**: Remove funds from the account, with checks for sufficient balance.
-   **Transaction History**: Maintain a detailed record of all deposits and withdrawals, including the balance after each transaction.
-   **Balance Inquiry**: Easily retrieve the current account balance.
-   **INR Currency**: All transactions and balance displays are formatted in Indian Rupees (₹).

## Project Structure

The project consists of three main Java classes:

1.  **`Transaction.java`**: Represents a single bank transaction, storing its type (deposit/withdraw), amount, and the account balance *after* the transaction.
2.  **`Account.java`**: Manages an individual bank account, including its balance, account holder details, and a list of `Transaction` objects forming the transaction history. It provides methods for `deposit`, `withdraw`, `getBalance`, and `printTransactionHistory`.
3.  **`BankSimulation.java`**: The main class containing the `main` method. It demonstrates the usage of the `Account` class by creating an account and performing a series of deposit and withdrawal operations.

## How It Works 

The code simulates a bank by creating an `Account` object. This `Account` object manages its own `balance` and keeps a `List` of `Transaction` objects. When a `deposit` or `withdraw` method is called on the `Account`, it updates the `balance` and adds a new `Transaction` record to its `history` list. The `BankSimulation` class orchestrates these actions, simulating a real-world scenario of banking operations.

## Getting Started

### Prerequisites

*   Java Development Kit (JDK) 8 or higher
*   A code editor (like VS Code, IntelliJ IDEA, Eclipse) or a terminal for compilation.

### Running the Application

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/YOUR_USERNAME/java-bank-simulation.git
    cd java-bank-simulation
    ```
    

2.  **Compile the Java files:**
    Navigate to the directory where the `.java` files are located in your terminal and compile them:
    ```bash
    javac BankSimulation.java Transaction.java Account.java
    ```

3.  **Run the application:**
    After successful compilation, run the `BankSimulation` class:
    ```bash
    java BankSimulation
    ```
   ## Visual Representation

The following diagram illustrates the high-level class structure and their interactions within the simulation:
<img width="1024" height="1024" alt="image" src="https://github.com/user-attachments/assets/cf7cdfef-1e9a-44f6-bc48-d927f5a7ed6c" />


## Example Output
<img width="941" height="510" alt="Screenshot 2025-10-27 150643" src="https://github.com/user-attachments/assets/b537dd56-b57f-4264-9aa5-da85ece56363" />
