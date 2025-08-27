# PromoQuoter - Cart Pricing & Reservation Microservice

A Spring Boot application that handles cart pricing with pluggable promotion rules and inventory reservation.

## Features

- Product management with stock tracking
- Pluggable promotion rules (percentage off category, buy X get Y free)
- Cart pricing with promotion application
- Inventory reservation with concurrency control
- Idempotent order confirmation
- H2 in-memory database with console access

## Requirements

- Java 17+
- Maven 3.6+

## Installation

1. Clone or download the project
2. Build with Maven: `mvn clean package`
3. Run the application: `mvn spring-boot:run`

## API Endpoints

### Products
- `POST /api/products` - Create a new product
- `GET /api/products` - Get all products

### Promotions
- `POST /api/promotions` - Create a new promotion
- `GET /api/promotions` - Get all promotions

### Cart
- `POST /api/cart/quote` - Calculate cart price with promotions
- `POST /api/cart/confirm` - Confirm order and reserve inventory

## Example Requests

Create a product:
```bash
curl -X POST -H "Content-Type: application/json" \
-d '{"name":"Headphones","category":"ELECTRONICS","price":79.99,"stock":25}' \
http://localhost:8080/api/products