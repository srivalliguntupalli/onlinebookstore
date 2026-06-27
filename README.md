# Online Book Store Management System

A complete Java full stack bookstore project with a React frontend, Spring Boot REST API backend, and MySQL database.

## Technology Stack

- Frontend: React.js, JavaScript, Bootstrap 5, Vite, Axios
- Backend: Java 17, Spring Boot 3.x, Spring Security, Spring Data JPA, REST APIs
- Database: MySQL
- Testing: JUnit, Mockito, Spring Boot Test, Postman

## Project Structure

```text
online-book-store-management-system/
|-- backend/
|-- frontend/
|-- database/
|-- docs/
|-- deployment/
|-- postman/
```

## Features

- User registration and login.
- Admin login and role-based access.
- JWT authentication.
- Book listing, details, search, filtering, and sorting.
- Cart and wishlist.
- Checkout with dummy COD, UPI, and Credit Card payment.
- Order tracking and invoice generation.
- Review and rating system.
- Admin dashboard.
- Manage users, books, categories, orders, payments, inventory, and reviews.
- Responsive React UI.

## Quick Start

Create and seed the MySQL database:

```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/seed-data.sql
mysql -u root -p < database/real-book-catalog.sql
```

Run backend:

```bash
cd backend
mvn spring-boot:run
```

Run frontend:

```bash
cd frontend
npm install
npm run dev
```

Frontend:

```text
http://localhost:5173
```

Backend:

```text
http://localhost:8080
```

API docs:

```text
http://localhost:8080/swagger-ui/index.html
```

## Seed Login

Password for seeded users:

```text
password
```

Admin:

```text
admin@bookstore.com
```

Customer:

```text
aarav@example.com
```

## Verification

Backend:

```bash
cd backend
mvn test
```

Frontend:

```bash
cd frontend
npm run build
```

## Documentation

- `MODULE_01_FOLDER_STRUCTURE.md`
- `MODULE_02_DATABASE_SCHEMA.md`
- `MODULE_03_SPRING_BOOT_SETUP.md`
- `MODULE_04_ENTITY_CLASSES.md`
- `MODULE_05_REPOSITORY_LAYER.md`
- `MODULE_06_SERVICE_LAYER.md`
- `MODULE_07_CONTROLLER_LAYER.md`
- `MODULE_08_SECURITY.md`
- `MODULE_09_FRONTEND_PAGES.md`
- `MODULE_10_JAVASCRIPT.md`
- `MODULE_11_CSS.md`
- `MODULE_12_REST_APIS.md`
- `MODULE_13_TESTING.md`
- `MODULE_14_DOCUMENTATION.md`
- `MODULE_15_DEPLOYMENT.md`

Additional documentation is available in `docs/`.

## Catalog Data

The app uses MySQL as its real database. The base seed creates users, roles, categories, orders, and sample records, then `database/real-book-catalog.sql` upgrades the catalog to real book titles, authors, ISBN-based Open Library cover images, and demo INR prices.
