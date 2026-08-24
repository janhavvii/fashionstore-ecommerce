# FashionStore – Full-Stack E-Commerce Web Application

FashionStore is a full-stack e-commerce web application developed using Java and Spring Boot. The application provides a complete online shopping experience with product browsing, search and filtering, shopping cart, wishlist, orders, reviews, user authentication, and an admin management panel.

## Features

* 🏠 Home Page
* 👗 Product & Category Pages
* 🔍 Product Search & Category Filter
* 🗄️ MySQL Database
* ☕ Spring Boot Backend
* 🔗 REST API
* 👤 User Registration & Login
* 🛒 Shopping Cart
* ❤️ Wishlist
* 📦 Order Placement & Order History
* ⭐ Product Reviews & Ratings
* 🧑‍💼 Admin Panel
* 📊 Admin Dashboard
* ➕ Add Products
* ✏️ Edit Products
* 🗑️ Delete Products
* 🔐 Authentication & Role-Based Authorization
* 🚪 Logout

## Technologies Used

### Backend

* Java
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* REST API

### Frontend

* HTML
* CSS
* JavaScript
* Thymeleaf

### Database

* MySQL

### Tools

* IntelliJ IDEA
* Git
* GitHub
* Maven

## User Features

Users can:

* Register and log in securely
* Browse products
* Search for products
* Filter products by category
* View product details
* Add products to the shopping cart
* Add products to the wishlist
* Place orders
* View order history
* Submit product reviews and ratings
* Log out securely

## Admin Features

Administrators have access to a dedicated admin dashboard where they can:

* View products
* Add new products
* Edit existing products
* Delete products
* Manage the e-commerce product catalog

Admin access is protected using Spring Security and role-based authorization.

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── fashionstore/
│   │       ├── controller/
│   │       ├── entity/
│   │       ├── repository/
│   │       └── ...
│   │
│   └── resources/
│       ├── static/
│       │   └── images/
│       └── templates/
│
└── test/
```

## Database Configuration

The application uses MySQL.

Create a database named:

```sql
CREATE DATABASE fashionstore;
```

Configure your local database credentials in `application.properties`.

For security, database passwords should not be committed to GitHub.

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/janhavvii/fashionstore-ecommerce.git
```

### 2. Open the project

Open the project in IntelliJ IDEA.

### 3. Configure MySQL

Make sure MySQL is running and the `fashionstore` database exists.

### 4. Run the application

Run:

```text
FashionstoreApplication.java
```

### 5. Open the website

Visit:

```text
http://localhost:8080
```

## Authentication

The application uses Spring Security for:

* User authentication
* Login and logout
* Password encryption
* Role-based authorization
* Admin-only access

## API

The application provides a product REST API:

```text
GET /products/api
```

This endpoint returns the available products as JSON.

## Future Improvements

Possible future enhancements include:

* Online payment integration
* Product quantity management
* Order cancellation
* Email notifications
* Product image upload
* Deployment to a cloud platform

## Author

**Janhavi**

GitHub:
https://github.com/janhavvii
