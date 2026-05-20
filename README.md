# Restaurant Backend

This is the Spring Boot backend for the WokUP restaurant food ordering system.

## Technologies
- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker
- Maven
- JaCoCo for test coverage

## Main Features
- Manage categories
- Manage food items
- Create customer orders
- View all orders
- Mark orders as delivered
- Delete orders
- PostgreSQL database with Docker setup
- Test coverage above 90%

## How to Run

Start PostgreSQL database:

docker compose up -d

Run the Spring Boot application:

./mvnw spring-boot:run

Backend runs on:

http://localhost:8080

## Main API Endpoints

Categories:
GET /api/categories
POST /api/categories

Food items:
GET /api/food-items
POST /api/food-items
PUT /api/food-items/{id}
DELETE /api/food-items/{id}

Orders:
GET /api/orders
POST /api/orders
PUT /api/orders/{id}/delivered
DELETE /api/orders/{id}

## Testing

Run tests:

./mvnw test

Coverage report:

target/site/jacoco/index.html
