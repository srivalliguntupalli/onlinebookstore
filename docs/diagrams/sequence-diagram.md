# Checkout Sequence Diagram

```mermaid
sequenceDiagram
    participant U as User
    participant R as React Frontend
    participant A as Spring Boot API
    participant D as MySQL

    U->>R: Submit checkout
    R->>A: POST /api/v1/orders/checkout
    A->>D: Load cart and books
    A->>A: Validate stock and totals
    A->>D: Save order, items, payment
    A->>D: Clear cart
    A-->>R: OrderResponse
    R-->>U: Show tracking page
```
