# Supermarket Inventory & Sales Management System

A robust, desktop-based retail management system developed in **Java**. The application follows an Object-Oriented approach to manage product stock, customer orders, and sales data persistence using a dual-role interface for Administrators and Customers.

## 🌟 Key Features

### 🛠 Administrative Tools
* **Inventory Control**: Full CRUD capabilities to add, edit, and update products including title, category, price, and stock levels.
* **Dynamic Categorization**: Products are organized into a multi-level hierarchy (e.g., Fresh Food → Fruits, Dairy → Yogurt).
* **Stock Monitoring**: Specialized views to identify "Out of Stock" items instantly.
* **Popularity Analytics**: Tracks and displays the most popular products based on customer purchase frequency ("Hot" items).

### 🛒 Customer Experience
* **Advanced Search**: Normalize-based search that ignores accents and case sensitivity to help users find products easily.
* **Shopping Cart Management**: Add items with real-time stock validation to ensure availability before purchase.
* **Order Completion**: Automatic calculation of total costs and stock deduction upon checkout.
* **Personalized History**: Customers can view a detailed log of all their past transactions.

### 🔐 Security & Persistence
* **Authentication**: Secure login system with separate workflows for admins and registered customers.
* **File-Based Storage**: All data (products, user credentials, shopping carts, and popularity logs) are persisted in `.txt` files.
* **Session Handling**: Ensures that cart progress and history are saved locally when a user logs out or closes the application.

---

## 🏗 System Architecture

The project is structured into modular packages for clean separation of concerns:
* **`gui`**: Manages the Swing-based windows, dialogs, and interactive tables.
* **`api`**: Handles the backend logic for authentication and command processing.
* **`menu`**: Defines the `Items` blueprint and the `Menu` controller for product operations.
* **`Users`**: Contains the hierarchy for `Admin` and `Customer`, along with `Cart` and `History` management.

---

## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK) 8** or higher.
* **Required Data Files**: Ensure the following files exist in the root directory for the app to function correctly:
    * `Admin.txt`
    * `Customer.txt`
    * `hot.txt`

### Installation & Execution
1. **Clone the Repository**:
   ```bash
   git clone [[https://github.com/yourusername/supermarket-management-system.git](https://github.com/yourusername/supermarket-management-system.git)](https://github.com/auth-csd-oop-2024/mymarket-4705-4702.git)
