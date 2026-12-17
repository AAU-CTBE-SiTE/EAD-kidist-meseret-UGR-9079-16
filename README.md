# Spring Microservices with Actuator and Spring Boot Admin

## Project Overview

This project demonstrates a Spring Boot microservices architecture with application monitoring using Spring Boot Actuator and Spring Boot Admin.

It contains two microservices and one Admin Server that monitors their health and status.

## Project Structure

```text
spring-microservices-lab/
│
├── customer-service/
│   └── Customer Service (Port 8080)
│
├── order-service/
│   └── Order Service (Port 8081)
│
├── admin-server/
│   └── Spring Boot Admin (Port 8888)
│
└── README.md
```

## Technologies Used

- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- Spring Boot Actuator
- Spring Boot Admin 3.5.5
- H2 Database
- MySQL
- Maven

## Services

### 1. Customer Service

- Runs on port `8080`.
- Uses an H2 in-memory database.
- Provides customer-related functionality.
- Exposes monitoring information through Spring Boot Actuator.

### 2. Order Service

- Runs on port `8081`.
- Uses MySQL.
- Provides order-related functionality.
- Exposes monitoring information through Spring Boot Actuator.

### 3. Admin Server

- Runs on port `8888`.
- Uses Spring Boot Admin Server.
- Monitors Customer Service and Order Service.
- Displays application status, health information, metrics, and other monitoring details.

## Monitoring

Open the Spring Boot Admin dashboard:

http://localhost:8888

The following Actuator endpoints are exposed by the microservices:

- `/actuator/health`
- `/actuator/info`
- `/actuator/metrics`
- `/actuator/beans`
- `/actuator/loggers`

## Configuration

The Order Service uses MySQL.

Set your database password using the `DB_PASSWORD` environment variable.

Do not commit database passwords or other sensitive information to GitHub.

## How to Run the Project

Start the applications in this order:

1. Start `AdminServerApplication` on port `8888`.
2. Start `CustomerServiceApplication` on port `8080`.
3. Start `OrderServiceApplication` on port `8081`.

Make sure MySQL is running before starting Order Service.

## Verify the Dashboard

After all three applications have started, visit:

http://localhost:8888

The dashboard should display:

- Customer Service — UP
- Order Service — UP

## Learning Objectives

- Build Spring Boot microservices.
- Configure Spring Boot Actuator.
- Expose application monitoring endpoints.
- Integrate Spring Boot Admin Client.
- Monitor multiple microservices from a central dashboard.
- Configure and work with different databases.
