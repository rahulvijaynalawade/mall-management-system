# Mall Product Service

## Overview
Mall Product Service is an independent Spring Boot microservice responsible for managing products in the Mall Management System.

## Technology Stack
- Java 21
- Spring Boot 4.0.x
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- JUnit 5
- Mockito
- Swagger / OpenAPI

## Features
- Create products
- Retrieve all products
- Retrieve products by ID
- Update products
- Delete products
- Search products by category
- Request validation
- Global exception handling
- Health monitoring

## API Base URL
`http://localhost:8081/api/v1/products`

## Database
Database name: `mall_product_db`

## Running the Application
1. Configure MySQL credentials using environment variables.
2. Create the `mall_product_db` database.
3. Run the application using IntelliJ or:

   `./mvnw spring-boot:run`

## API Documentation
`http://localhost:8081/swagger-ui/index.html`

## Project Status
Part 2 – First Microservice Development.