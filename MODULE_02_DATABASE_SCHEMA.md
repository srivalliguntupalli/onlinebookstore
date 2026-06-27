# Module 2: Database Schema

Database name:

```sql
online_book_store_db
```

Schema file:

```text
database/schema.sql
```

## Tables Created

| Table | Purpose |
| --- | --- |
| `roles` | Stores system roles such as admin and customer. |
| `users` | Stores registered user account and security details. |
| `user_roles` | Maps users to one or more roles. |
| `categories` | Stores book categories and optional parent categories. |
| `books` | Stores book catalog, pricing, stock, and rating data. |
| `orders` | Stores checkout, shipping, total, and tracking details. |
| `order_items` | Stores the books purchased inside each order. |
| `payments` | Stores payment method, status, transaction, and amount details. |
| `cart` | Stores each user's current cart items. |
| `wishlist` | Stores each user's wishlist books. |
| `reviews` | Stores user ratings and reviews for books. |

## Relationship Summary

```text
users 1--* orders
users 1--* cart
users 1--* wishlist
users 1--* reviews
users *--* roles through user_roles

categories 1--* books
categories 1--* categories through parent_category_id

books 1--* cart
books 1--* wishlist
books 1--* reviews
books 1--* order_items

orders 1--* order_items
orders 1--1 payments
order_items 1--* reviews, optional
```

## Constraints And Indexes

The schema includes:

- Primary keys on every table.
- Foreign keys for all table relationships.
- Unique constraints for emails, role names, category slugs, ISBNs, order numbers, cart items, wishlist items, and user-book reviews.
- Check constraints for price, discount, stock, quantity, totals, rating, login attempts, and review counts.
- Indexes for search, filter, sorting, joins, order tracking, payment tracking, and review moderation.
- `created_at` and `updated_at` audit columns on every table.

## Notes

- `user_roles` is included because role-based authentication needs a normalized mapping between users and roles.
- `cart` represents cart line items using `user_id`, `book_id`, and `quantity`.
- `order_items` stores book title, author, ISBN, and price snapshots so invoices remain correct even if book details change later.
- `payments` supports Cash on Delivery, UPI dummy payment, and Credit Card dummy payment.
- `orders.order_status` supports Pending, Confirmed, Shipped, Delivered, and Cancelled tracking states.

## Current Module Status

Completed:

- MySQL database creation script.
- All required project tables.
- Required keys, constraints, indexes, and relationships.
- Audit columns for created and updated dates.
- Optional real catalog upgrade script: `database/real-book-catalog.sql`.

The next module is `Module 3: Spring Boot Setup`.
