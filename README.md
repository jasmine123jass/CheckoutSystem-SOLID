# Checkout System using SOLID Principles

## Overview

This project demonstrates a Java-based Checkout System designed using SOLID principles and Object-Oriented Programming concepts. It simulates a real-world checkout process with multiple payment providers, fraud checks, and split payments.

## Features

- Multiple Payment Providers
  - Stripe
  - PayPal
  - Store Credit
- Fraud Check before Payment
- EU 3D Secure Verification
- Split Payments
- Rollback Concept
- Easy to Extend using Interfaces
- Unit Test Friendly (No External API Calls)

## Technologies

- Java
- Object-Oriented Programming (OOP)
- SOLID Principles

## SOLID Principles Used

- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Liskov Substitution Principle (LSP)
- Interface Segregation Principle (ISP)
- Dependency Inversion Principle (DIP)

## Sample Output

```text
EU Fraud Check Passed
3D Secure Verification Passed
Store Credit deducted $30.0
Stripe charged $70.0
Checkout Successful
```

## Future Improvements

- Retry Strategy (Idempotent vs Non-Idempotent)
- Partial Capture Support
- Provider Capability Interfaces
- Unit Tests using JUnit

## Author

**Srujitha Jasmine Baggam**
