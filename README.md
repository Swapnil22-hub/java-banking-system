# Java Banking System

A console-based Java application demonstrating core object-oriented programming concepts for basic banking operations.

## Features

- Account creation with encapsulated account number, holder name, and balance
- Deposit and withdrawal validation (rejects invalid amounts and insufficient funds)
- Account-to-account fund transfers with validation
- Per-account transaction history tracking and reporting

## Run Locally

Requires Java (JDK 8 or higher):

```bash
git clone git@github.com:Swapnil22-hub/java-banking-system.git
cd java-banking-system
javac Main.java
java Main
```

## Project Structure

- `Main.java` — `BankAccount` model and demo runner in `Main`
- `.gitignore` — Excludes compiled `.class` files and IDE metadata
