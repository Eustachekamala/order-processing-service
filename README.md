# Order Processing Service
This is a simple order processing service built with Springboot. It allows you to create, retrieve.

## Features
- Create a new order
- List all orders
- Schedule order processing

## Technologies Used
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- Java
- Lombok
- Spring Scheduler
- Spring Web

## API Endpoints

| Method | Endpoint         | Description           |
|--------|------------------|----------------------|
| POST   | `/orders`        | Create a new order   |
| GET    | `/orders`        | List all orders      |

## Usage

- Access the H2 console at `http://localhost:8080/h2-console` (default credentials).
- Use tools like Postman or Insomnia to interact with the API.

## Scheduling

Order processing is scheduled automatically using Spring Scheduler. You can configure the schedule in `application.yml`.

#### Made with ❤️ by Eustache Kamala
