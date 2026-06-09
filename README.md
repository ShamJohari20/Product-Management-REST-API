# Product Management REST API

## Project Overview

Product Management REST API is a Spring Boot application developed to perform CRUD (Create, Read, Update, Delete) operations on Product data.

The project follows industry-standard Layered Architecture and demonstrates the implementation of RESTful web services using Spring Boot, Spring Data JPA, MySQL, Lombok, Bean Validation, and Global Exception Handling.

This project was developed as part of the Week 3 Spring Boot Core Assignment.

---

## Features

* Create Product
* Get Product By ID
* Get All Products
* Update Product
* Delete Product
* Bean Validation
* Global Exception Handling
* Layered Architecture
* Spring Data JPA Integration
* MySQL Database Connectivity
* Constructor-Based Dependency Injection
* Proper HTTP Status Codes
* Clean Code Practices
* RESTful API Design

---

## Technologies Used

| Technology      | Version     |
| --------------- | ----------- |
| Java            | 17+         |
| Spring Boot     | 3.x         |
| Spring Data JPA | Latest      |
| MySQL           | 8.x         |
| Maven           | Latest      |
| Lombok          | Latest      |
| Hibernate       | Latest      |
| Postman         | API Testing |

---

## Project Architecture

The project follows Layered Architecture.

Controller Layer
↓
Service Layer
↓
Repository Layer
↓
Database Layer

### Layers Description

#### Controller Layer

Handles incoming HTTP requests and returns responses.

#### Service Layer

Contains business logic and application processing.

#### Repository Layer

Communicates with the database using Spring Data JPA.

#### Entity Layer

Represents database tables as Java classes.

#### DTO Layer

Transfers data between layers and avoids exposing entities directly.

#### Exception Layer

Handles application-wide exceptions using Global Exception Handling.

---

## Project Structure

src/main/java/com/example/productmanagement

├── controller

│ └── ProductController.java

├── service

│ ├── ProductService.java

│ └── ProductServiceImpl.java

├── repository

│ └── ProductRepository.java

├── entity

│ └── Product.java

├── dto

│ ├── ProductRequestDTO.java

│ └── ProductResponseDTO.java

├── exception

│ ├── ProductNotFoundException.java

│ ├── InvalidProductException.java

│ └── GlobalExceptionHandler.java

└── ProductManagementApplication.java

src/main/resources

├── application.properties


---

## Product Entity

The Product entity contains the following fields:

| Field Name         | Data Type |
| ------------------ | --------- |
| productId          | Long      |
| productName        | String    |
| productDescription | String    |
| productPrice       | Double    |
| productQuantity    | Integer   |

---

## Database Configuration

### Create Database

```sql
CREATE DATABASE product_db;
```

### application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/product_db
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

### Property Explanation

| Property            | Description                          |
| ------------------- | ------------------------------------ |
| datasource.url      | Database URL                         |
| datasource.username | Database Username                    |
| datasource.password | Database Password                    |
| ddl-auto=update     | Automatically creates/updates tables |
| show-sql=true       | Displays generated SQL               |
| format_sql=true     | Formats SQL queries                  |

---

## API Endpoints

### 1. Create Product

URL

```http
POST /api/products/add
```

Request Body

```json
{
  "productName": "Laptop",
  "productDescription": "Dell Inspiron",
  "productPrice": 65000,
  "productQuantity": 10
}
```

Response

```json
{
  "productId": 1,
  "productName": "Laptop",
  "productDescription": "Dell Inspiron",
  "productPrice": 65000,
  "productQuantity": 10
}
```

Status Code

```text
201 CREATED
```

---

### 2. Get Product By ID

URL

```http
GET /api/products/get/{id}
```

Example

```http
GET /api/products/get/1
```

Status Code

```text
200 OK
```

---

### 3. Get All Products

URL

```http
GET /api/products/getall/
```

Status Code

```text
200 OK
```

---

### 4. Update Product

URL

```http
PUT /api/products/update/{id}
```

Request Body

```json
{
  "productName": "Updated Laptop",
  "productDescription": "Updated Description",
  "productPrice": 70000,
  "productQuantity": 5
}
```

Status Code

```text
200 OK
```

---

### 5. Delete Product

URL

```http
DELETE /api/products/delete/{id}
```

Example

```http
DELETE /api/products/delete/1
```

Status Code

```text
200 OK
```

---

## Exception Handling

The application uses Global Exception Handling through @RestControllerAdvice.

### Product Not Found

```json
{
  "message": "Product not found"
}
```

Status Code

```text
404 NOT FOUND
```

### Validation Error

```json
{
  "message": "Validation Failed"
}
```

Status Code

```text
400 BAD REQUEST
```

### Internal Server Error

```json
{
  "message": "Internal Server Error"
}
```

Status Code

```text
500 INTERNAL SERVER ERROR
```

---

## Bean Validation

Validation annotations used:

```java
@NotBlank
@Positive
@Min
```

Example:

```java
@NotBlank(message = "Product Name is required")
private String productName;

@Positive(message = "Price must be positive")
private Double productPrice;
```

Benefits:

* Prevents invalid data entry
* Improves API reliability
* Reduces database errors

---

## Dependency Injection

The project uses Constructor Injection.

Example:

```java
@RequiredArgsConstructor
@Service
public class ProductServiceImpl {

    private final ProductRepository repository;

}
```

Why Constructor Injection?

* Recommended by Spring
* Supports immutability
* Easier unit testing
* Avoids NullPointerException
* Follows SOLID principles

---

## Postman Testing

### Create Product

Method: POST

Expected Result:

```text
201 CREATED
```

Verify:

* Product saved in database
* Product ID generated

---

### Get Product

Method: GET

Expected Result:

```text
200 OK
```

Verify:

* Correct product returned

---

### Invalid Product ID

Method: GET

Example:

```http
GET /api/products/get/999
```

Expected Result:

```text
404 NOT FOUND
```

---

### Delete Product

Method: DELETE

Expected Result:

```text
200 OK
```

Verify:

* Product removed from database

---

## Running the Application

### Clone Repository

```bash
git clone https://github.com/ShamJohari20/Product-Management-REST-API
```

### Navigate to Project

```bash
cd product-management-api
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

Application URL

```text
http://localhost:2026
```

---

## Git Commit Standards

Examples:

```text
feat: add create product api

feat: implement update product functionality

fix: resolve product not found exception

refactor: improve service layer logic

docs: update project readme
```

---

## Best Practices Implemented

* Layered Architecture
* Constructor Injection
* DTO Pattern
* Bean Validation
* Global Exception Handling
* Proper HTTP Status Codes
* ResponseEntity Usage
* Clean Code Principles
* SOLID Principles
* Logging Support
* Reusable Business Logic

---

## Future Enhancements

* Swagger/OpenAPI Documentation
* Pagination and Sorting
* Search Products
* Product Category Management
* JWT Authentication
* Role-Based Authorization
* Unit Testing using JUnit and Mockito
* Docker Containerization
* CI/CD Pipeline Integration

---

## Learning Outcomes

Through this project, the following concepts were implemented:

* Spring Boot Fundamentals
* REST API Development
* CRUD Operations
* Spring Data JPA
* MySQL Integration
* Exception Handling
* Bean Validation
* Dependency Injection
* Layered Architecture
* Clean Code Practices
* Maven Project Management

---

## Author

Sham Johari

Java Full Stack Developer

Technologies:
Java | Spring Boot | Spring Data JPA | MySQL | SQL | ReactJS | REST APIs
