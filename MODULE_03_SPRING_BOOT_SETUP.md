# Module 3: Spring Boot Setup

Backend folder:

```text
backend/
```

## Files Generated

| File | Purpose |
| --- | --- |
| `backend/pom.xml` | Maven build file with Spring Boot, JPA, Security, Validation, MySQL, JWT, Lombok, Actuator, OpenAPI, and test dependencies. |
| `backend/src/main/java/com/bookstore/OnlineBookStoreApplication.java` | Main Spring Boot application entry point. |
| `backend/src/main/java/com/bookstore/constants/ApiConstants.java` | Central API path constants. |
| `backend/src/main/java/com/bookstore/config/CorsConfig.java` | CORS setup for the React frontend. |
| `backend/src/main/java/com/bookstore/controller/HealthController.java` | Basic `/api/v1/health` REST endpoint. |
| `backend/src/main/resources/application.properties` | Main backend configuration. |
| `backend/src/test/resources/application-test.properties` | Test configuration that validates against MySQL. |
| `backend/src/test/java/com/bookstore/OnlineBookStoreApplicationTests.java` | Basic Spring context load test. |
| `.gitignore` | Ignores Java, Maven, Node, build, IDE, environment, and log files. |
| `README.md` | Initial project README. |

## Backend Configuration

Default backend URL:

```text
http://localhost:8080
```

Default React frontend origin:

```text
http://localhost:5173
```

Health endpoint:

```text
GET http://localhost:8080/api/v1/health
```

## Environment Variables

| Variable | Default |
| --- | --- |
| `SERVER_PORT` | `8080` |
| `DB_URL` | `jdbc:mysql://localhost:3306/online_book_store_db?...` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | `root` |
| `FRONTEND_ORIGIN` | `http://localhost:5173` |
| `JWT_SECRET` | Development fallback secret |
| `JWT_EXPIRATION_MS` | `86400000` |

## Current Module Status

Completed:

- Maven Spring Boot backend setup.
- Java 17 configuration.
- Spring Boot 3.x parent configuration.
- MySQL runtime database configuration.
- REST API base path constants.
- CORS configuration for React.
- Main application class.
- Basic health endpoint.
- Application configuration.
- Test profile configuration.
- Initial README and `.gitignore`.

The next module is `Module 4: Entity Classes`.
