# SecretOfBeauty - Backend 🛍️

**Full-stack E-commerce Beauty Store - Spring Boot Backend (Part 1 of 2)**

RESTful API backend for a modern beauty e-commerce platform.

---

## 🔗 Project Links

- **Backend Repository** (You are here): [SecretOfBeauty-Backend](https://github.com/rabeeaib/SecretOfBeauty-Backend)
- **Frontend Repository**: [SecretOfBeauty-Frontend](https://github.com/rabeeaib/SecretOfBeauty-Frontend)

> This project is split into two separate repositories as part of the full-stack architecture.

---

## 📋 About The Project

SecretOfBeauty Backend is a comprehensive REST API that powers the e-commerce platform, providing:

- 🔐 User authentication and authorization
- 📦 Product management (30+ beauty products)
- 🛒 Shopping cart operations
- ❤️ Favorites/wishlist system
- 📋 Order management with status tracking
- 📍 Shipping address handling
- 🗑️ Complete user account management

---

## 🛠️ Built With

- **Java 17** - Programming language
- **Spring Boot 3.x** - Backend framework
- **Spring Data JPA** - Data persistence
- **Spring Security** - Authentication & authorization
- **MySQL** - Database
- **Maven** - Build tool
- **Lombok** - Code generation

---

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

### Database Setup

1. Create MySQL database:
```sql
CREATE DATABASE secret_of_beauty;
```

2. Update `application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/secret_of_beauty
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Installation

1. Clone the repository:
```bash
git clone https://github.com/rabeeaib/SecretOfBeauty-Backend.git
```

2. Navigate to project directory:
```bash
cd SecretOfBeauty-Backend
```

3. Install dependencies and run:
```bash
./mvnw spring-boot:run
```

Or on Windows:
```bash
mvnw.cmd spring-boot:run
```

4. Server will start on:
```
http://localhost:8080
```

---

## 📁 Project Structure
```
backend/
├── src/main/java/com/secretofbeauty/backend/
│   ├── config/
│   │   ├── DataInitializer.java
│   │   └── SecurityConfig.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── CartController.java
│   │   ├── FavoriteController.java
│   │   ├── OrderController.java
│   │   └── ProductController.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Product.java
│   │   ├── CartItem.java
│   │   ├── Favorite.java
│   │   ├── Order.java
│   │   └── OrderItem.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── ProductRepository.java
│   │   ├── CartItemRepository.java
│   │   ├── FavoriteRepository.java
│   │   └── OrderRepository.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── ProductService.java
│   │   ├── CartItemService.java
│   │   ├── FavoriteService.java
│   │   └── OrderService.java
│   └── BackendApplication.java
└── pom.xml
```

---

## 🌟 Features

### Authentication
- ✅ User registration
- ✅ User login
- ✅ Password encryption (BCrypt)
- ✅ Account deletion

### Product Management
- ✅ 30+ pre-loaded beauty products
- ✅ Products categorized (Makeup, Skin Care, Body Care)
- ✅ Stock management
- ✅ Product search and filtering

### Shopping Cart
- ✅ Add items to cart
- ✅ Update quantities
- ✅ Remove items
- ✅ Cart persistence per user

### Favorites
- ✅ Add/remove favorite products
- ✅ View favorites list
- ✅ Persistent across sessions

### Order System
- ✅ Create pending orders (TEMP status)
- ✅ Complete payment (CLOSE status)
- ✅ Order history
- ✅ Shipping address tracking
- ✅ Order item details

---

## 🔗 API Endpoints

### Authentication
```
POST   /api/auth/register        - Register new user
POST   /api/auth/login           - Login user
DELETE /api/auth/delete/{userId} - Delete user account
```

### Products
```
GET    /api/products              - Get all products
GET    /api/products/{id}         - Get product by ID
GET    /api/products/category/{category} - Get products by category
GET    /api/products/search?name={name}  - Search products
```

### Cart
```
GET    /api/cart/user/{userId}    - Get user's cart
POST   /api/cart/add              - Add item to cart
PUT    /api/cart/update           - Update cart item quantity
DELETE /api/cart/remove/{userId}/{productId} - Remove from cart
```

### Favorites
```
GET    /api/favorites/user/{userId} - Get user's favorites
POST   /api/favorites/add           - Add to favorites
DELETE /api/favorites/remove/{userId}/{productId} - Remove from favorites
```

### Orders
```
GET    /api/orders/user/{userId}     - Get user's orders
GET    /api/orders/pending/{userId}  - Get pending order
POST   /api/orders/create/{userId}   - Create order from cart
POST   /api/orders/close/{userId}    - Complete payment
GET    /api/orders/{orderId}         - Get order by ID
```

---

## 💾 Database Schema

### Tables
- `users` - User accounts
- `products` - Product catalog
- `cart_items` - Shopping cart items
- `favorites` - User favorite products
- `orders` - Order records
- `order_items` - Items in each order

### Key Relationships
- User → Cart Items (One-to-Many)
- User → Favorites (One-to-Many)
- User → Orders (One-to-Many)
- Order → Order Items (One-to-Many)
- Product → Cart Items (One-to-Many)
- Product → Order Items (One-to-Many)

---

## 🔒 Security

- CORS configuration for cross-origin requests
- Password encryption using BCrypt
- Input validation
- SQL injection prevention via JPA

---

## 👤 Author

**Rabeea Ibrahim**

- GitHub: [@rabeeaib](https://github.com/rabeeaib)

---

## 📝 License

This project was created as part of a Full-stack Web Development course.

---

## 🙏 Acknowledgments

- Spring Boot framework
- MySQL database
- Lombok library

---

## 📧 Contact

For questions or feedback, please open an issue in this repository.

---

**Note**: Make sure to configure your MySQL database before running the application.
