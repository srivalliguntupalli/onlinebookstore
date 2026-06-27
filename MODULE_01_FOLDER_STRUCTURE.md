# Module 1: Folder Structure

Project name: Online Book Store Management System

Corrected technology stack:

- Frontend: React.js, Node.js tooling, JavaScript, HTML5, CSS3, Bootstrap 5.
- Backend: Java 17, Spring Boot 3.x, Spring Security, Spring Data JPA, REST APIs.
- Database: MySQL.

Base folder:

```text
online-book-store-management-system/
```

## Complete Project Structure

```text
online-book-store-management-system/
|-- README.md
|-- MODULE_01_FOLDER_STRUCTURE.md
|-- backend/
|   |-- pom.xml
|   |-- src/
|       |-- main/
|       |   |-- java/
|       |   |   |-- com/
|       |   |       |-- bookstore/
|       |   |           |-- OnlineBookStoreApplication.java
|       |   |           |-- config/
|       |   |           |-- constants/
|       |   |           |-- controller/
|       |   |           |-- dto/
|       |   |           |   |-- request/
|       |   |           |   |-- response/
|       |   |           |-- entity/
|       |   |           |-- exception/
|       |   |           |-- model/
|       |   |           |-- repository/
|       |   |           |-- security/
|       |   |           |-- service/
|       |   |           |   |-- impl/
|       |   |           |-- util/
|       |   |-- resources/
|       |       |-- application.properties
|       |-- test/
|           |-- java/
|           |   |-- com/
|           |       |-- bookstore/
|           |           |-- controller/
|           |           |-- repository/
|           |           |-- service/
|           |-- resources/
|-- frontend/
|   |-- package.json
|   |-- vite.config.js
|   |-- index.html
|   |-- public/
|   |-- src/
|       |-- App.jsx
|       |-- main.jsx
|       |-- api/
|       |   |-- axiosConfig.js
|       |   |-- authApi.js
|       |   |-- bookApi.js
|       |   |-- cartApi.js
|       |   |-- orderApi.js
|       |-- assets/
|       |   |-- images/
|       |   |   |-- books/
|       |   |   |-- ui/
|       |   |-- styles/
|       |       |-- index.css
|       |       |-- admin.css
|       |-- components/
|       |   |-- admin/
|       |   |-- books/
|       |   |-- cart/
|       |   |-- common/
|       |   |-- layout/
|       |-- contexts/
|       |   |-- AuthContext.jsx
|       |   |-- CartContext.jsx
|       |-- hooks/
|       |-- pages/
|       |   |-- Home.jsx
|       |   |-- About.jsx
|       |   |-- Contact.jsx
|       |   |-- Wishlist.jsx
|       |   |-- admin/
|       |   |   |-- AdminDashboard.jsx
|       |   |   |-- ManageBooks.jsx
|       |   |   |-- ManageCategories.jsx
|       |   |   |-- ManageOrders.jsx
|       |   |   |-- ManageUsers.jsx
|       |   |-- auth/
|       |   |   |-- ForgotPassword.jsx
|       |   |   |-- Login.jsx
|       |   |   |-- Register.jsx
|       |   |-- books/
|       |   |   |-- BookDetails.jsx
|       |   |   |-- BookListing.jsx
|       |   |   |-- SearchResults.jsx
|       |   |-- cart/
|       |   |   |-- Cart.jsx
|       |   |-- checkout/
|       |   |   |-- Checkout.jsx
|       |   |-- errors/
|       |   |   |-- ErrorPage.jsx
|       |   |   |-- NotFound.jsx
|       |   |-- orders/
|       |   |   |-- Invoice.jsx
|       |   |   |-- OrderHistory.jsx
|       |   |   |-- OrderTracking.jsx
|       |   |-- user/
|       |       |-- Profile.jsx
|       |-- routes/
|       |   |-- AppRoutes.jsx
|       |   |-- ProtectedRoute.jsx
|       |-- utils/
|           |-- constants.js
|           |-- formatters.js
|           |-- validators.js
|-- database/
|   |-- schema.sql
|   |-- seed-data.sql
|-- deployment/
|   |-- backend-prod.properties
|   |-- frontend-deployment.md
|   |-- deployment-guide.md
|-- docs/
|   |-- api/
|   |   |-- api-documentation.md
|   |-- diagrams/
|   |   |-- er-diagram.md
|   |   |-- class-diagram.md
|   |   |-- sequence-diagram.md
|   |-- manuals/
|       |-- installation-guide.md
|       |-- user-manual.md
|-- postman/
|   |-- online-book-store.postman_collection.json
```

## Backend Package Purpose

| Package | Purpose |
| --- | --- |
| `controller` | REST API controllers for user, admin, book, cart, order, payment, and review modules. |
| `service` | Service interfaces for business logic contracts. |
| `service.impl` | Service implementation classes. |
| `repository` | Spring Data JPA repositories. |
| `entity` | JPA entity classes mapped to MySQL tables. |
| `dto.request` | Request DTOs for create, update, login, checkout, filters, and admin actions. |
| `dto.response` | Response DTOs returned to the React frontend. |
| `config` | Spring, security, CORS, OpenAPI, and application configuration. |
| `security` | Authentication, authorization, JWT/session handling, and password security. |
| `exception` | Custom exceptions and global exception handling. |
| `util` | Common helpers such as invoice, transaction, date, and file utilities. |
| `model` | Enums and supporting domain models. |
| `constants` | Application constants and API route names. |

## Frontend Folder Purpose

| Folder | Purpose |
| --- | --- |
| `api` | Axios configuration and REST API client functions. |
| `assets` | Images and CSS files used by React components. |
| `components` | Reusable UI components grouped by feature. |
| `contexts` | React Context providers for authentication, cart, and shared state. |
| `hooks` | Reusable custom React hooks. |
| `pages` | Route-level React pages for user and admin workflows. |
| `routes` | React Router configuration and protected routes. |
| `utils` | Frontend constants, formatters, and validation helpers. |

## Current Module Status

Created the corrected directory skeleton for:

- React frontend using Node.js tooling and JavaScript.
- Spring Boot backend exposing REST APIs.
- MySQL database scripts.
- API docs, diagrams, installation guide, and user manual.
- Postman collection.
- Backend and frontend deployment documentation.
- Backend unit and integration test packages.

No application code has been generated yet. The next module is `Module 2: Database Schema`.
