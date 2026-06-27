# Module 8: Security

Generated JWT-based Spring Security configuration.

## Files

- `SecurityConfig`
- `JwtAuthenticationFilter`
- `JwtService`
- `CustomUserDetailsService`
- `UserPrincipal`

## Security Features

- User registration.
- User login.
- Admin login through the same login endpoint using `ROLE_ADMIN`.
- BCrypt password encryption.
- Role-based authorization.
- JWT bearer authentication.
- Stateless session management.
- Forgot password token generation.
- Method-level security enabled.
- CORS enabled for React frontend.

## Public Routes

- `POST /api/v1/auth/register`
- `POST /api/v1/auth/login`
- `POST /api/v1/auth/forgot-password`
- `GET /api/v1/health`
- `GET /api/v1/books/**`
- `GET /api/v1/categories/**`
- `GET /api/v1/reviews/books/**`
- Swagger/OpenAPI routes.

## Admin Routes

All routes under:

```text
/api/v1/admin/**
```

require:

```text
ROLE_ADMIN
```

Next generated module: `Module 9: Frontend Pages`.
