# E-Commerce Microservices System

A backend e-commerce application built using Java, Spring Boot and Microservices Architecture. The system provides product management and order processing through independently running services.

## Features

- Product creation and retrieval
- Order placement and retrieval
- Automatic total price calculation
- Inter-service communication using WebClient
- Service registration and discovery using Netflix Eureka
- Centralized API routing using Spring Cloud Gateway MVC
- Separate MySQL databases for each business service

## Technologies Used

- Java 17
- Spring Boot
- Spring Cloud Gateway MVC
- Netflix Eureka
- Spring WebClient
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Microservices

| Application | Port |
|---|---|
| Eureka Server | 8761 |
| Product Service | 8081 |
| Order Service | 8082 |
| API Gateway | 8080 |

## Architecture

Client → API Gateway → Product Service / Order Service

Order Service → WebClient → Product Service

Product Service → product_db_m

Order Service → order_db_m

All gateway and business service instances register with Eureka Server.

## Database Setup

Create the following MySQL databases:

```sql
CREATE DATABASE product_db_m;
CREATE DATABASE order_db_m;
```

Configure the DB_USERNAME and DB_PASSWORD environment variables before running the business services. Hibernate creates the required tables.

## Running the Application

Start the applications in the following order:

1. Eureka Server
2. Product Service
3. Order Service
4. API Gateway

Eureka Dashboard: http://localhost:8761

API Gateway: http://localhost:8080

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /products | Add a product |
| GET | /products | Retrieve all products |
| GET | /products/{id} | Retrieve a product |
| POST | /orders/placeOrder | Place an order |
| GET | /orders | Retrieve all orders |
| GET | /orders/{id} | Retrieve an order |

All endpoints can be accessed through the API Gateway on port 8080.

## Sample Order Request

```json
{
    "productId": 5,
    "quantity": 2
}
```

The Order Service retrieves product details, calculates the total price and saves the order in its database. Use an existing product ID when testing.

## Future Enhancements

- JWT authentication and authorization
- Global exception handling
- Request validation
- Circuit breaker and fault tolerance
- Service discovery-based WebClient communication
- Docker deployment
- Automated testing

## Project Purpose

This project demonstrates practical implementation of microservices architecture, REST API development, service discovery, API routing, database management and inter-service communication.
