# Supermarket Inventory & Sales Management System

A Java desktop app for managing a supermarket's inventory, orders, and sales. Built as a group project (2 people) for the OOP course at AUTH CSD, using an object-oriented approach with two user roles: Admin and Customer.

## Features

### Admin side
- Add, edit, and update products (title, category, price, stock)
- Multi-level product categories (e.g. Fresh Food → Fruits, Dairy → Yogurt)
- Quick view of out-of-stock items
- Popularity tracking — see which products sell the most ("hot" items)

### Customer side
- Search that ignores accents and case, so it's easier to find what you're looking for
- Shopping cart with real-time stock checks
- Checkout with automatic total calculation and stock deduction
- Purchase history per user

### Login & data storage
- Separate login flows for admins and customers
- Data (products, user credentials, carts, popularity stats) is stored in `.txt` files
- Cart and history persist between sessions

## Project structure

The code is split into packages:

- `gui` — Swing windows, dialogs, and tables
- `api` — authentication logic and command handling
- `menu` — the `Items` class and the `Menu` controller for product operations
- `Users` — `Admin`/`Customer` hierarchy, plus `Cart` and `History`

## Getting started

### Requirements
- JDK 8 or later
- `Admin.txt`, `Customer.txt`, and `hot.txt` must exist in the root directory, or the app won't start properly

### Installation

```bash
git clone https://github.com/auth-csd-oop-2024/mymarket-4705-4702.git
```
