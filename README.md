# AI-Powered Microservices Platform

A Spring Boot microservices project for managing customers and orders, with service discovery, centralized configuration, API Gateway routing, and AI-powered question answering.

## 1. Project Overview

This project demonstrates a distributed microservices architecture in which different services handle separate responsibilities.

The platform allows users to:
- Retrieve customer information.
- Retrieve orders and customer-specific order details.
- Route requests through a central API Gateway.
- Discover services dynamically using Netflix Eureka.
- Manage service configurations centrally using Spring Cloud Config Server.
- Ask natural-language questions about customer and order data using an AI-powered Q&A service.

The AI service uses database records and a CSV dataset to provide answers about customer and order information.

## 2. Architecture

The project contains six main services:

| Service | Port | Responsibility |
|---|---:|---|
| Config Server | 8888 | Provides centralized configuration |
| Eureka Server | 8761 | Service discovery and registration |
| API Gateway | 8085 | Routes incoming API requests |
| Customer Service | 8080 | Manages customer information |
| Order Service | 8081 | Manages order information |
| AI Q&A Service | 8084 | Answers natural-language questions |

### Architecture Flow

1. The Config Server provides configuration properties to the services.
2. Eureka Server maintains the registry of available services.
3. Customer, Order, and AI Q&A services register with Eureka.
4. The API Gateway discovers services through Eureka.
5. Clients send requests through the API Gateway.
6. The AI Q&A service uses MySQL data and the CSV dataset to build context for AI-generated answers.

## 3. Technologies Used

- Java
- Spring Boot
- Spring Cloud
- Spring Cloud Config Server
- Netflix Eureka
- Spring Cloud Gateway (WebFlux)
- Spring Data JPA
- Hibernate
- MySQL
- Spring AI
- Groq API
- Maven
- REST APIs
- CSV dataset

## 4. Project Structure

```text
Campus-Microservices/
│
├── ai-qa-service/
├── api-gateway/
├── config-server/
├── config-repo/
├── customer-service/
├── order-service/
├── eureka-server/
│
├── database/
│   └── sample-data.sql
│
├── dataset/
│   └── orders_dataset.csv
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
└── .gitignore
```

## 5. Configuration Management

The project uses Spring Cloud Config Server with `.properties` configuration files.

The configuration repository is:

```text
config-repo/
├── application.properties
├── customer-service.properties
├── order-service.properties
├── ai-qa-service.properties
└── api-gateway.properties
```

The Config Server runs on:

```text
http://localhost:8888
```

Example configuration endpoint:

```text
http://localhost:8888/customer-service/default
```

Sensitive values such as database passwords and API keys are supplied through environment variables instead of being stored directly in the configuration files.

## 6. Database and Dataset

The project uses MySQL for customer and order information.

Database name:

```text
orderdb
```

Sample database initialization script:

```text
database/sample-data.sql
```

The AI Q&A service also uses a CSV dataset:

```text
dataset/orders_dataset.csv
```

The database and dataset provide information that the AI service uses when answering questions.

The MySQL database is the authoritative source for current database records and order counts.

## 7. AI-Powered Question Answering

The AI Q&A service uses Spring AI and the Groq API to generate natural-language answers.

It combines information retrieved from:
- MySQL customer and order records.
- The CSV orders dataset.

Example questions:

```text
How many orders does customer 101 have?
```

```text
What products did customer 101 order?
```

The service prepares relevant data as context before sending the question to the AI model.

**Note:** This implementation uses Groq as the AI provider, not a locally hosted Ollama model.

## 8. API Endpoints

Requests are sent through the API Gateway at:

```text
http://localhost:8085
```

### Customer Service

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/customers` | Retrieve all customers |
| GET | `/api/customers/{id}/orders` | Retrieve orders for a customer |

Example:

```http
GET http://localhost:8085/api/customers
```

```http
GET http://localhost:8085/api/customers/101/orders
```

### Order Service

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/orders` | Retrieve all orders |

Example:

```http
GET http://localhost:8085/api/orders
```

### AI Q&A Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/ai/ask` | Ask a question about customer and order data |

Example request:

```http
POST http://localhost:8085/api/ai/ask
Content-Type: application/json
```

Request body:

```json
{
  "question": "How many orders does customer 101 have?"
}
```

## 9. Running the Project

### Prerequisites

Make sure the following are installed:

- Java
- Maven (or use the included Maven Wrapper)
- MySQL Server
- A Groq API key

### Step 1: Prepare the Database

1. Start MySQL Server.
2. Create the `orderdb` database or execute the provided SQL initialization script.
3. Configure your database username and password through environment variables.

### Step 2: Configure Environment Variables

Set the following variables before starting the relevant services:

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
GROQ_API_KEY=your_groq_api_key
```

Do not commit real passwords or API keys to GitHub.

The example environment files are provided as templates.

### Step 3: Start the Services

Start the services in this order:

1. Config Server
2. Eureka Server
3. Customer Service
4. Order Service
5. AI Q&A Service
6. API Gateway

Wait for each service to finish starting before proceeding to the next one.

### Step 4: Verify Service Registration

Open the Eureka dashboard:

```text
http://localhost:8761
```

The registered services should include:

- CUSTOMER-SERVICE
- ORDER-SERVICE
- AI-QA-SERVICE
- API-GATEWAY

### Step 5: Test the APIs

Use Postman or PowerShell to send requests through:

```text
http://localhost:8085
```

For example:

```http
GET http://localhost:8085/api/customers
```

```http
GET http://localhost:8085/api/orders
```

```http
POST http://localhost:8085/api/ai/ask
```

## 10. Key Features

- Independent microservices.
- Centralized configuration management.
- Dynamic service discovery with Eureka.
- API Gateway routing.
- MySQL database integration.
- CSV dataset integration.
- AI-powered natural-language question answering.
- Environment-based secret management.

---

**Project:** AI-Powered Microservices Platform  
**Architecture:** Spring Boot Microservices  
**AI Provider:** Groq API  
**Database:** MySQL