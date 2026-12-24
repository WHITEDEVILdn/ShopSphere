
# ShopSphere – Smart E-Commerce & Inventory Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-green)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![JavaScript](https://img.shields.io/badge/JavaScript-ES6-yellow)
![HTML](https://img.shields.io/badge/HTML-5-orange)
![CSS](https://img.shields.io/badge/CSS-3-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)

## Project Overview

ShopSphere is a full-stack e-commerce web application
developed using Java, Spring Boot, MySQL and vanilla
JavaScript.

The application provides an interactive shopping
experience with product discovery, authentication,
shopping cart management, checkout, discount coupons,
order management and automated inventory control.

The project demonstrates practical full-stack development,
REST API integration, relational database management,
transaction handling and responsive web design.

## Key Features

## Application Preview

### Homepage

![ShopSphere Homepage](docs/screenshots/homepage.png)

### Customer Features

- User registration and login
- Product catalogue with 30 products across six categories
- Live product search
- Category and price filtering
- Product sorting and pagination
- Product quick view
- Shopping cart management
- Checkout with discount coupons
- Order history and cancellation
- Browser-based wishlist

### Frontend Features

- Premium navy and purple user interface
- Interactive promotional banner carousel
- Individual product photographs
- Responsive product grid
- Grid and list view switching
- Light and dark mode
- Product hover animations
- Stock availability indicators

### Backend Features

- RESTful API architecture
- Spring Security authentication
- Session-based authentication
- CSRF protection
- Spring Data JPA and Hibernate
- Transactional order processing
- Automatic inventory deduction
- Stock restoration after order cancellation
- Optimistic locking for inventory consistency
- Environment-based database configuration

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | HTML5, CSS3, JavaScript |
| Backend | Java 17, Spring Boot 3.5 |
| Security | Spring Security |
| ORM | Spring Data JPA, Hibernate |
| Database | MySQL 8 |
| API | REST APIs |
| Build Tool | Apache Maven |
| Version Control | Git and GitHub |
| IDE | Visual Studio Code |

## System Architecture

```mermaid
flowchart TD
    A[Customer Browser] --> B[HTML CSS JavaScript]
    B -->|HTTP / REST API| C[Spring Boot Controllers]
    C --> D[Service Layer]
    D --> E[Repository Layer]
    E --> F[(MySQL Database)]
    G[Spring Security] --> C
```

The application follows a layered architecture,
separating presentation, business logic and
database operations.

## Database Design

The application uses nine relational database tables.

| Table | Purpose |
|---|---|
| users | User accounts and roles |
| categories | Product categories |
| products | Product details, prices and stock |
| cart_items | Shopping cart items |
| wishlist_items | Wishlist data structure |
| coupons | Discount coupon information |
| orders | Customer orders |
| order_items | Individual order products |
| reviews | Product review data structure |

Wishlist and review tables are available in the
database schema. The current storefront wishlist
uses browser storage.

## Product Categories

- Electronics
- Fashion
- Footwear
- Accessories
- Home and Living
- Sports and Fitness

## Project Structure

```text
ShopSphere/
├── database/
│   ├── schema.sql
│   └── sample-data.sql
├── docs/
├── src/
│   └── main/
│       ├── java/
│       └── resources/
│           ├── static/
│           │   ├── css/
│           │   ├── js/
│           │   ├── images/
│           │   │   ├── products/
│           │   │   └── banners/
│           │   ├── index.html
│           │   ├── login.html
│           │   ├── cart.html
│           │   └── orders.html
│           └── application.properties
├── .gitignore
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- Java JDK 17
- Apache Maven
- MySQL Server 8
- MySQL Workbench
- Git
- Visual Studio Code or IntelliJ IDEA

### 1. Clone the Repository

```bash
git clone https://github.com/WHITEDEVILdn/ShopSphere.git
cd ShopSphere
```

### 2. Configure the Database

Open MySQL Workbench and execute the following
SQL files in order:

1. database/schema.sql
2. database/sample-data.sql

The application uses the shopsphere_db database.

### 3. Configure Environment Variables

For Windows Command Prompt:

```cmd
set "DB_USERNAME=root"
set "DB_PASSWORD=your_mysql_password"
```

For Windows PowerShell:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

Database credentials are supplied through environment
variables instead of hardcoding passwords in source code.

### 4. Build and Run

```bash
mvn clean spring-boot:run
```

### 5. Open the Application

Visit:

http://localhost:8080

## Demo Accounts

The following accounts are provided for local
development and demonstration only.

| Role | Email | Password |
|---|---|---|
| Customer | customer@shopsphere.local | Customer@123 |
| Admin | admin@shopsphere.local | Admin@123 |

Do not use these default credentials in production.
A dedicated admin dashboard is not included in the
current frontend.

## Discount Coupons

| Coupon | Minimum Order Value |
|---|---|
| WELCOME10 | INR 500 |
| FEST20 | INR 3000 |

## Inventory Management

When a customer places an order, the application
validates the available stock and deducts the
purchased quantity.

If an eligible order is cancelled, the corresponding
stock quantity is restored.

Transaction management and optimistic locking
help maintain inventory consistency.

## Testing

The application has been compiled and executed
successfully in a local development environment.

Manually verified workflows include:

- Customer login
- Product catalogue loading
- Shopping cart
- Checkout with discount coupons
- Order history
- Order cancellation
- Inventory deduction and restoration
- Product image loading

Automated test coverage and comprehensive
regression testing remain future improvements.

## Future Enhancements

- Dedicated admin dashboard
- Database-connected wishlist
- Product ratings and reviews
- Online payment gateway integration
- Advanced order tracking
- Sales analytics
- Automated testing
- Cloud deployment

## Learning Outcomes

Through this project, I gained practical experience in:

- Java full-stack application development
- REST API development and integration
- Relational database design
- Authentication and application security
- Transaction and inventory management
- Responsive frontend development
- Git version control and project documentation

## Developer

**Vaibhav Sharma**

B.Tech – Computer Science and Information Technology

GitHub: https://github.com/WHITEDEVILdn

---

ShopSphere is an educational full-stack portfolio
project developed to demonstrate practical software
engineering and e-commerce application development.
