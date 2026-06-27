# Module 4: Entity Classes

Backend entity folder:

```text
backend/src/main/java/com/bookstore/entity/
```

Backend enum/model folder:

```text
backend/src/main/java/com/bookstore/model/
```

## Entity Classes Generated

| Entity | Table |
| --- | --- |
| `BaseEntity` | Shared audit fields for all entities. |
| `Role` | `roles` |
| `User` | `users` |
| `UserRole` | `user_roles` |
| `UserRoleId` | Composite key for `user_roles`. |
| `Category` | `categories` |
| `Book` | `books` |
| `Order` | `orders` |
| `OrderItem` | `order_items` |
| `Payment` | `payments` |
| `Cart` | `cart` |
| `Wishlist` | `wishlist` |
| `Review` | `reviews` |

## Enum Classes Generated

| Enum | Purpose |
| --- | --- |
| `AvailabilityStatus` | Book stock availability values. |
| `OrderStatus` | Order tracking status values. |
| `PaymentMethod` | Supported payment methods. |
| `PaymentStatus` | Payment processing status values. |

## Mapping Highlights

- All entities use Jakarta Persistence APIs required by Spring Boot 3.x.
- Lombok is used for getters, setters, constructors, and identity-safe equality.
- `BaseEntity` uses Hibernate `@CreationTimestamp` and `@UpdateTimestamp`.
- Relationships are mapped with `@ManyToOne`, `@OneToMany`, `@OneToOne`, `@EmbeddedId`, and `@MapsId`.
- Large text fields use `TEXT` column definitions.
- Money fields use `BigDecimal`.
- Dates use `LocalDate` and `LocalDateTime`.
- Enum fields are stored as strings for readable database values.

## Current Module Status

Completed:

- All JPA entity classes for the database schema.
- Composite user-role mapping.
- Domain enums for availability, order, and payment workflows.
- Audit field superclass.

The next module is `Module 5: Repository Layer`.
