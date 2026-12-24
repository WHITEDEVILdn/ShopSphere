
# ShopSphere – Smart E-Commerce & Inventory Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-green)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![JavaScript](https://img.shields.io/badge/JavaScript-ES6-yellow)
![HTML](https://img.shields.io/badge/HTML-5-orange)
![CSS](https://img.shields.io/badge/CSS-3-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![Docker](https://img.shields.io/badge/Docker-Containerized-2496ED)
![Render](https://img.shields.io/badge/Render-Deployed-46E3B7)
![TiDB Cloud](https://img.shields.io/badge/TiDB-Cloud-4479A1)

## Live Demo

**Live Website:** [Explore ShopSphere](https://shopsphere-yzh1.onrender.com)

**Login Page:** [Sign in to ShopSphere](https://shopsphere-yzh1.onrender.com/login.html)

**Source Code:** [GitHub Repository](https://github.com/WHITEDEVILdn/ShopSphere)

> The application is hosted on Render's free tier. The first request after inactivity may take 50 seconds or longer.

## Project Overview

ShopSphere is a full-stack e-commerce web application developed using Java, Spring Boot, MySQL and vanilla JavaScript.

The application provides an interactive shopping experience with product discovery, authentication, shopping cart management, checkout, discount coupons, order management and automated inventory control.

The project demonstrates practical full-stack development, REST API integration, relational database management, transaction handling, responsive web design, containerization and cloud deployment.

## Application Preview

### Homepage

![ShopSphere Homepage](docs/screenshots/homepage.png)

## Key Features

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

### Cloud Deployment Features

- Multi-stage Docker build
- Java 17 container runtime
- Application hosting on Render
- MySQL-compatible TiDB Cloud database
- TLS-secured cloud database connection
- Environment-based credential management
- Publicly accessible application

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | HTML5, CSS3, JavaScript |
| Backend | Java 17, Spring Boot 3.5 |
| Security | Spring Security |
| ORM | Spring Data JPA, Hibernate |
| Local Database | MySQL 8 |
| Cloud Database | TiDB Cloud |
| API | REST APIs |
| Build Tool | Apache Maven |
| Containerization | Docker |
| Cloud Hosting | Render |
| Version Control | Git and GitHub |
| IDE | Visual Studio Code |

## System Architecture

```mermaid
flowchart TD
    A[Customer Browser] -->|HTTPS| B

    subgraph Render Cloud
        B[HTML CSS JavaScript]
        B -->|REST API| C[Spring Boot Controllers]
        C --> D[Service Layer]
        D --> E[Repository Layer]
        G[Spring Security] --> C
    end

    E -->|JDBC over TLS| F[(TiDB Cloud Database)]
```

The application follows a layered architecture, separating presentation, business logic and database operations.

The frontend and backend are deployed together as a Docker container on Render. Persistent application data is stored in TiDB Cloud.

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

The database uses primary keys, foreign keys, unique constraints, indexes and CHECK constraints to support data integrity.

Wishlist and review tables are available in the database schema. The current storefront wishlist uses browser storage.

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
│   ├── screenshots/
│   ├── api-documentation.md
│   ├── architecture.md
│   └── database-design.md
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
├── Dockerfile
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

Open MySQL Workbench and execute the following SQL files in order:

1. `database/schema.sql`
2. `database/sample-data.sql`

The application uses the `shopsphere_db` database.

### 3. Configure Environment Variables

For Windows Command Prompt:

```cmd
set "DB_URL=jdbc:mysql://localhost:3306/shopsphere_db"
set "DB_USERNAME=root"
set "DB_PASSWORD=your_mysql_password"
```

For Windows PowerShell:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/shopsphere_db"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

Database credentials are supplied through environment variables instead of hardcoding passwords in source code.

### 4. Build and Run

```bash
mvn clean spring-boot:run
```

### 5. Open the Application

Visit:

http://localhost:8080

## Docker Setup

Build the Docker image:

```bash
docker build -t shopsphere .
```

Run the application with Docker:

```bash
docker run -p 8080:10000 -e SERVER_PORT=10000 -e DB_URL=jdbc:mysql://host.docker.internal:3306/shopsphere_db -e DB_USERNAME=root -e DB_PASSWORD=your_mysql_password shopsphere
```

Open http://localhost:8080.

The example assumes Docker Desktop and a local MySQL server accessible from the container. Database permissions and networking may require additional configuration.

## Cloud Deployment

ShopSphere is deployed using Render and TiDB Cloud.

| Component | Platform |
|---|---|
| Application Hosting | Render Web Service |
| Deployment Runtime | Docker |
| Database Hosting | TiDB Cloud |
| Database Compatibility | MySQL |
| Source Repository | GitHub |
| Application Port | 10000 |

The following environment variables are configured on the hosting platform:

| Variable | Purpose |
|---|---|
| DB_URL | Cloud database JDBC connection URL |
| DB_USERNAME | Database username |
| DB_PASSWORD | Database password |
| SERVER_PORT | Application server port |

Cloud database credentials should never be committed to GitHub.

## Demo Accounts

For local development, the project provides demonstration accounts.

Default credentials must not be enabled on a public deployment.

For the live application, register a new customer account to explore the shopping experience.

A dedicated admin dashboard is not included in the current frontend.

## Discount Coupons

| Coupon | Discount | Minimum Order Value |
|---|---|---|
| WELCOME10 | 10% | INR 500 |
| FEST20 | 20% | INR 3000 |

Coupons are subject to their configured expiration dates and active status.

## Inventory Management

When a customer places an order, the application validates the available stock and deducts the purchased quantity.

If an eligible order is cancelled, the corresponding stock quantity is restored.

Transaction management and optimistic locking help maintain inventory consistency.

```mermaid
flowchart TD
    A[Customer Places Order] --> B[Validate Available Stock]
    B --> C{Stock Available?}
    C -->|No| D[Reject Order]
    C -->|Yes| E[Create Order]
    E --> F[Deduct Inventory]
    F --> G[Order Confirmed]
    G --> H{Order Cancelled?}
    H -->|Yes, if eligible| I[Restore Inventory]
    H -->|No| J[Continue Order Lifecycle]
```

## Testing

The application has been compiled and executed successfully in a local development environment.

Manually verified local workflows include:

- Customer login
- Product catalogue loading
- Shopping cart
- Checkout with discount coupons
- Order history
- Order cancellation
- Inventory deduction and restoration
- Product image loading

The application has also been successfully deployed on Render and connected to TiDB Cloud.

Automated test coverage and comprehensive regression testing remain future improvements.

## Documentation

- [API Documentation](docs/api-documentation.md)
- [System Architecture](docs/architecture.md)
- [Database Design](docs/database-design.md)

## Future Enhancements

- Dedicated admin dashboard
- Database-connected wishlist
- Product ratings and reviews
- Online payment gateway integration
- Advanced order tracking
- Sales analytics
- Automated testing
- Continuous integration and deployment improvements

## Learning Outcomes

Through this project, I gained practical experience in:

- Java full-stack application development
- REST API development and integration
- Relational database design
- Authentication and application security
- Transaction and inventory management
- Responsive frontend development
- Docker containerization
- Cloud application deployment
- Cloud database integration
- Environment-based configuration
- Git version control and project documentation

## Developer

**Vaibhav Sharma**

B.Tech – Computer Science and Information Technology

**GitHub:** [WHITEDEVILdn](https://github.com/WHITEDEVILdn)

**Live Project:** [ShopSphere](https://shopsphere-yzh1.onrender.com)

---

ShopSphere is an educational full-stack portfolio project developed to demonstrate practical software engineering and e-commerce application development.
