# ER Diagram

```mermaid
erDiagram
    USERS ||--o{ USER_ROLES : has
    ROLES ||--o{ USER_ROLES : maps
    USERS ||--o{ ORDERS : places
    USERS ||--o{ CART : owns
    USERS ||--o{ WISHLIST : saves
    USERS ||--o{ REVIEWS : writes
    CATEGORIES ||--o{ BOOKS : contains
    CATEGORIES ||--o{ CATEGORIES : parent
    BOOKS ||--o{ CART : appears
    BOOKS ||--o{ WISHLIST : appears
    BOOKS ||--o{ REVIEWS : receives
    ORDERS ||--o{ ORDER_ITEMS : contains
    BOOKS ||--o{ ORDER_ITEMS : purchased
    ORDERS ||--|| PAYMENTS : paid_by
    ORDER_ITEMS ||--o{ REVIEWS : verifies
```
