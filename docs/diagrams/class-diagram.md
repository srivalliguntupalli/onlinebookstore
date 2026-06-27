# Class Diagram

```mermaid
classDiagram
    User --> UserRole
    Role --> UserRole
    Category --> Book
    Book --> Cart
    Book --> Wishlist
    Book --> Review
    User --> Cart
    User --> Wishlist
    User --> Review
    User --> Order
    Order --> OrderItem
    Order --> Payment
    Book --> OrderItem
    OrderItem --> Review
```
