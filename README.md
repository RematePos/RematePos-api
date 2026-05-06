# RematePOS API Gateway

Spring Boot API Gateway for RematePOS. This service is the single HTTP entry point used by the React frontend and routes requests to the backend microservices.

## Current Status

- Runs on port `8080`.
- Routes requests to customer, product, cart, purchase, and invoice services.
- Supports local development through environment variables.
- Removes duplicated downstream CORS headers and applies a single allowed origin for the frontend.
- JWT validation at the gateway is planned for a later security user story.

## Routes

| Frontend path | Target service |
| --- | --- |
| `/api/v1/customers/**` | `customer-microservice` |
| `/api/v1/products/**` | `product-microservice` |
| `/api/v1/categories/**` | `product-microservice` |
| `/api/v1/carts/**` | `cart-microservice` |
| `/api/v1/purchases/**` | `purchase-microservice` |
| `/api/v1/invoices/**` | `invoice-microservice` |

## Local Environment

Copy `.env.example` values into your shell environment or pass them through Docker Compose.

Default local URLs:

```text
CUSTOMER_SERVICE_URL=http://localhost:8091
PRODUCT_SERVICE_URL=http://localhost:8092
CART_SERVICE_URL=http://localhost:8093
PURCHASE_SERVICE_URL=http://localhost:8094
INVOICE_SERVICE_URL=http://localhost:8095
```

For Docker networking, override those values with service DNS names such as `http://customer-microservice:8091`.

## Build

```bash
mvn clean package -DskipTests
```

If Maven is not installed locally, use any available Maven wrapper and point it to this project:

```powershell
..\RematePos-Backend-develop\microservices\customer-microservice\mvnw.cmd -f pom.xml clean package -DskipTests
```

## Run

```bash
java -jar target/rematepos-api-0.0.1-SNAPSHOT.jar
```

## Smoke Tests

With backend services running:

```bash
curl http://localhost:8080/api/v1/products
curl http://localhost:8080/api/v1/customers
curl "http://localhost:8080/api/v1/invoices/recent?limit=8"
```

CORS check:

```bash
curl -i -H "Origin: http://localhost:3000" "http://localhost:8080/api/v1/invoices/recent?limit=8"
```

The response must contain a single `Access-Control-Allow-Origin` header.

## Git Flow

This work belongs to:

```text
feature/HU-053-CAVY-api-gateway
```

Expected conventional commits:

```text
feat(HU-053): add API Gateway Spring Boot project
feat(HU-053): configure backend service routes
fix(HU-053): resolve duplicated CORS configuration
chore(HU-053): configure gateway environment variables
docs(HU-053): update API Gateway README
```
