# Supermarket Checkout System | Génie Logicielle – 2025

## Overview
This project is a modular supermarket checkout system that simulates the full purchase workflow: adding items, applying discounts, calculating delivery fees, and processing payments via a POS and simulated bank authorization system. Designed with flexibility and extensibility in mind using interfaces and design patterns.

## Features
- **Customer & Bank Account Management:** Handles multiple clients, accounts, and cards with unique IDs.
- **Flexible Payment System:** Implements `IPaymentStrategy` for credit/debit card payments, easily extendable to new payment methods.
- **Item & Discount Management:** Supports item-level and category-specific discounts via `IItemCategoryDiscount`, and client-specific loyalty plans via `ICustomerPlan`.
- **Delivery Fee Calculation:** Computes fees based on total weight and distance, applying client-specific discounts.
- **Modular & Extensible Architecture:** Uses Strategy and Singleton design patterns for flexibility.
- **Testing:** Full JUnit suite covering all requirements for reliability and correctness.

## Technologies Used
- **Language:** Java  
- **Testing:** JUnit  
- **Design Patterns:** Strategy, Singleton  
- **IDE:** IntelliJ IDEA

## Architecture & Design
- **Strategy Pattern:** Applied for payment processing and discount management, enabling modular and interchangeable strategies.  
- **Singleton Pattern:** Ensures unique IDs for customers, cards, and supermarkets via `IdGenerator`.  
- **Interfaces:** `IPaymentStrategy`, `ICustomerPlan`, and `IItemCategoryDiscount` enable modular and extendable code.

## Main Modules
1. **Customer & Bank Accounts**
   - `Customer.java`, `CustomerBankAccount.java`, `Bank.java`  
   - Handles client info, accounts, and transaction validation.
2. **Payment System**
   - `POS.java`, `BankAuthorizationSystem.java`, `BankCard.java`, `CreditCardPayment.java`, `DebitCardPayment.java`  
   - Processes payments with validation and bank authorization.
3. **Items & Discounts**
   - `Item.java`, `IItemCategoryDiscount.java`, `DairyProductsCategoryDiscount.java`, `FreshVegetablesCategoryDiscount.java`  
   - Applies category-specific and client loyalty discounts.
4. **Delivery Management**
   - `DeliveryCalculator.java`, `SupermarketController.java`  
   - Calculates delivery fees considering weight, distance, and client plan.

## UML Diagrams
- **Class Diagrams:** Shows relationships between Customers, Items, Bank, POS, and SupermarketController.  
- **Sequence Diagrams:** Illustrates the flow of adding items, applying discounts, calculating delivery, and processing payments.

## Testing
- Implemented comprehensive JUnit tests for all requirements:  
  - **BankTest, CustomerTest, DeliveryCalculatorTest, ItemTest, PaymentSystemTest, POSTest, SupermarketControllerTest**  
- Ensures correct item pricing, discount application, payment authorization, and delivery fee calculation.

## Usage
1. Clone the repository:  
```bash
git clone <repo_url>
```
2. Run Main.java and use the terminal to do several operations. UI is not yet implemented.
