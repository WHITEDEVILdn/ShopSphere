# ShopSphere: Smart E-Commerce & Inventory Management System

Java 17, Spring Boot 3.5, MySQL 8, HTML, CSS and JavaScript.

## Status
- Working in code (not yet compiled or run): registration, login, product search and filters, cart, checkout with coupons, order history and cancellation, stock control, admin REST APIs for products, categories and orders.
- Not built yet: admin pages, wishlist, reviews, recommendations, analytics, profile page, automated tests, interview guide.

## Run on Windows
1. Install JDK 17, Maven, MySQL Server 8, MySQL Workbench and the VS Code "Extension Pack for Java".
2. Extract the ZIP and open the `ShopSphere` folder in VS Code.
3. In MySQL Workbench run `database/schema.sql`, then `database/sample-data.sql`.
4. In the VS Code PowerShell terminal:

        $env:DB_USERNAME="root"
        $env:DB_PASSWORD="your_password"
        mvn spring-boot:run

5. Open http://localhost:8080

## Demo accounts (development only)
| Role | Email | Password |
|---|---|---|
| Customer | customer@shopsphere.local | Customer@123 |
| Admin | admin@shopsphere.local | Admin@123 |

Coupons: WELCOME10 (orders from Rs. 500), FEST20 (from Rs. 3000).

## Common errors
- `Access denied for user`: check DB_USERNAME and DB_PASSWORD.
- `Schema-validation`: run schema.sql on an empty database.
- Port 8080 in use: set `$env:SERVER_PORT="8081"`.

## Manual test checklist
- [ ] Register, sign in, sign out
- [ ] Search, filter, sort and change page
- [ ] Add, increase, decrease and remove cart items
- [ ] Order more than the stock and see it rejected
- [ ] Place orders with and without a coupon
- [ ] Cancel an order and confirm the stock returns
