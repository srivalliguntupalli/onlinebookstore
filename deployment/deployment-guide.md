# Deployment Guide

## Backend

```bash
cd backend
mvn clean package
java -jar target/online-book-store-backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

Required environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`
- `FRONTEND_ORIGIN`

## Frontend

```bash
cd frontend
npm install
npm run build
```

Serve `frontend/dist` from a static hosting provider.
