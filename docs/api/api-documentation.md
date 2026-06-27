# API Documentation

Base URL:

```text
http://localhost:8080/api/v1
```

## Auth

| Method | Endpoint | Access | Purpose |
| --- | --- | --- | --- |
| `POST` | `/auth/register` | Public | Register customer. |
| `POST` | `/auth/login` | Public | Login user or admin. |
| `POST` | `/auth/forgot-password` | Public | Generate reset token. |

## Catalog

| Method | Endpoint | Access | Purpose |
| --- | --- | --- | --- |
| `GET` | `/books` | Public | Search, filter, sort books. |
| `GET` | `/books/featured` | Public | Featured books. |
| `GET` | `/books/newest` | Public | Newest books. |
| `GET` | `/books/{bookId}` | Public | Book details. |
| `GET` | `/categories` | Public | Active categories. |

## User

| Method | Endpoint | Access | Purpose |
| --- | --- | --- | --- |
| `GET` | `/users/me` | User | Profile. |
| `PUT` | `/users/me` | User | Update profile. |
| `PATCH` | `/users/me/password` | User | Change password. |

## Cart, Wishlist, Orders, Reviews

| Method | Endpoint | Access | Purpose |
| --- | --- | --- | --- |
| `GET` | `/cart` | User | View cart. |
| `POST` | `/cart` | User | Add to cart. |
| `PUT` | `/cart` | User | Update quantity. |
| `DELETE` | `/cart/{bookId}` | User | Remove cart item. |
| `GET` | `/wishlist` | User | View wishlist. |
| `POST` | `/wishlist/{bookId}` | User | Add wishlist item. |
| `DELETE` | `/wishlist/{bookId}` | User | Remove wishlist item. |
| `POST` | `/orders/checkout` | User | Place order. |
| `GET` | `/orders` | User | Order history. |
| `GET` | `/orders/{orderNumber}` | User | Track order. |
| `GET` | `/orders/{orderNumber}/invoice` | User | Download invoice. |
| `GET` | `/reviews/books/{bookId}` | Public | Book reviews. |
| `POST` | `/reviews` | User | Add or edit review. |
| `DELETE` | `/reviews/{reviewId}` | User | Delete review. |

## Admin

All admin endpoints require `ROLE_ADMIN`.

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `GET` | `/admin/dashboard` | Statistics. |
| `GET` | `/admin/users` | Manage users. |
| `PATCH` | `/admin/users/{userId}/enabled` | Enable or disable user. |
| `GET` | `/admin/categories` | List categories. |
| `POST` | `/admin/categories` | Create category. |
| `PUT` | `/admin/categories/{categoryId}` | Update category. |
| `DELETE` | `/admin/categories/{categoryId}` | Disable category. |
| `POST` | `/admin/books` | Add book. |
| `PUT` | `/admin/books/{bookId}` | Update book. |
| `DELETE` | `/admin/books/{bookId}` | Disable book. |
| `GET` | `/admin/orders` | Manage orders. |
| `PATCH` | `/admin/orders/{orderId}/status` | Update order tracking. |
| `GET` | `/admin/reviews` | Manage reviews. |
| `PATCH` | `/admin/reviews/{reviewId}/approval` | Approve or hide review. |
