# Expense Tracker REST API
 
A simple Expense Tracker REST API built using Spring Boot.
 
This project demonstrates CRUD operations, Spring Data JPA, REST APIs, Exception Handling, and Java Streams.
 
---
 
## Features
 
- Add Expense

- Get All Expenses

- Get Expense By ID

- Delete Expense By ID

- Get Expenses By Category

- Get Total Expenses

- Custom Exception Handling using @ControllerAdvice
 
---
 
## Tech Stack
 
- Java 17

- Spring Boot

- Spring Data JPA

- H2 Database

- Maven

- Lombok
 
---
 
## Project Structure
 
src/main/java/com/manish/expensetracker
 
├── controller
 
│ └── ExpenseController.java
 
├── entity
 
│ └── Expense.java
 
├── repository
 
│ └── ExpenseRepository.java
 
├── service
 
│ └── ExpenseService.java
 
├── exception
 
│ ├── ExpenseNotFoundException.java
 
│ └── GlobalExceptionHandler.java
 
└── ExpensetrackerApplication.java
 
---
 
## API Endpoints
 
### Add Expense
 
**POST**
 
```http

/api/expenses

```
 
Request Body
 
```json

{

    "amount": 500,

    "category": "Food",

    "description": "Burger"

}

```
 
Response
 
```json

{

    "id": 1,

    "amount": 500,

    "category": "Food",

    "description": "Burger"

}

```
 
---
 
### Get All Expenses
 
**GET**
 
```http

/api/expenses

```
 
Response
 
```json

[

  {

    "id":1,

    "amount":500,

    "category":"Food",

    "description":"Burger"

  }

]

```
 
---
 
### Get Expense By ID
 
**GET**
 
```http

/api/expenses/{id}

```
 
Example
 
```http

/api/expenses/1

```
 
---
 
### Delete Expense By ID
 
**DELETE**
 
```http

/api/expenses/{id}

```
 
Example
 
```http

/api/expenses/1

```
 
Response
 
```text

Deleted Successfully

```
 
---
 
### Get Expenses By Category
 
**GET**
 
```http

/api/expenses/category/{category}

```
 
Example
 
```http

/api/expenses/category/Food

```
 
---
 
### Get Total Expenses
 
**GET**
 
```http

/api/expenses/total

```
 
Response
 
```json

1500.0

```
 
---
 
## Exception Handling
 
This project uses:
 
- Custom Exception (`ExpenseNotFoundException`)

- Global Exception Handler (`@ControllerAdvice`)
 
Example:
 
```text

GET /api/expenses/999

```
 
Response:
 
```json

{

    "status":404,

    "message":"Expense not found"

}

```
 
---
 
## Running the Project
 
Clone the repository
 
```bash

git clone <repository-url>

```
 
Navigate to project
 
```bash

cd expense-tracker

```
 
Run the application
 
```bash

mvn spring-boot:run

```
 
Application will start at:
 
```text
http://localhost:8080

```
 
---
 
## Future Improvements
 
- Validation using @Valid

- MySQL integration

- Swagger/OpenAPI Documentation

- Docker Support

- Unit Testing with JUnit

- Pagination and Sorting
 
---
 
## Author
 
Manish Prakash

 
