# Installation Guide

## Requirements

- Java 17+
- Maven 3.9+
- Node.js 18+
- MySQL 8+

## Database

This project uses MySQL for application data.

```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/seed-data.sql
mysql -u root -p < database/real-book-catalog.sql
```

## Backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:8080
```

## Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on:

```text
http://localhost:5173
```

## Seed Accounts

All seed accounts use password:

```text
password
```

Admin:

```text
admin@bookstore.com
```

The real catalog script updates the generated sample books to real book titles, authors, ISBN cover URLs, and demo INR prices.
