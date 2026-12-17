# ShopEase Order Management System

A console-based Java application for managing customer orders at ShopEase, built with Object-Oriented Programming principles (encapsulation, inheritance, abstraction, interfaces, runtime polymorphism, and enums).

## Features
- View the fixed product catalog (`RegularProduct`, `BulkProduct`, `FragileProduct`).
- Create orders with auto-generated IDs (`ORD-1001`, `ORD-1002`, ...).
- Add or remove products on `PENDING` orders (adding the same product merges its quantity).
- Process simulated payments via `CashOnDelivery`, `CardPayment`, or `WalletPayment`.
- Enforce allowed order status transitions (`PENDING` -> `PAID` -> `SHIPPED` -> `DELIVERED`, or `CANCELLED` from `PENDING`/`PAID`).
- Refund the order total (excluding the payment fee) when cancelling a `PAID` order.

## Project Structure
```text
src/
├── Main.java
├── enums/
│   └── OrderStatus.java
├── management/
│   ├── Order.java
│   └── Store.java
├── payments/
│   ├── CardPayment.java
│   ├── CashOnDelivery.java
│   ├── PaymentMethod.java
│   └── WalletPayment.java
└── products/
    ├── BulkProduct.java
    ├── FragileProduct.java
    ├── OrderItem.java
    ├── Product.java
    └── RegularProduct.java