A simple **E-Commerce Backend REST API** built using Java and Spring Boot.  
This project provides APIs to manage users, categories, products, and orders, with data stored in MySQL.

## 🚀 Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Docker
- Postman
- Git & GitHub

## 📌 Features

### 👤 User Management
- Add users
- View users
- Update user details
- Delete users

### 📦 Product Management
- Add products
- View products
- Update products
- Delete products

### 🗂️ Category Management
- Add categories
- View categories
- Update categories
- Delete categories

### 🛒 Order Management
- Create orders
- View orders
- Update order status
- Delete orders

## 🏗️ Project Architecture

```text
Client / Postman
       |
       v
REST Controller
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
MySQL Database




ecommerce-backend
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.ecommerce
│   │   │       ├── controller
│   │   │       │   ├── ProductController.java
│   │   │       │   ├── CategoryController.java
│   │   │       │   ├── UserController.java
│   │   │       │   └── OrderController.java
│   │   │       │
│   │   │       ├── entity
│   │   │       │   ├── Product.java
│   │   │       │   ├── Category.java
│   │   │       │   ├── User.java
│   │   │       │   └── Order.java
│   │   │       │
│   │   │       ├── repository
│   │   │       │   ├── ProductRepository.java
│   │   │       │   ├── CategoryRepository.java
│   │   │       │   ├── UserRepository.java
│   │   │       │   └── OrderRepository.java
│   │   │       │
│   │   │       ├── service
│   │   │       │   ├── ProductService.java
│   │   │       │   ├── CategoryService.java
│   │   │       │   ├── UserService.java
│   │   │       │   └── OrderService.java
│   │   │       │
│   │   │       └── EcommerceBackendApplication.java
│   │   │
│   │   └── resources
│   │       └── application.properties
│   │
├── Dockerfile
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
