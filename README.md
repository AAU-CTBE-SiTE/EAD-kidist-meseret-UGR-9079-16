# Campus Microservices — Enterprise Application Development

This project contains six Spring Boot services:

| Service | Port | Purpose |
|---|---:|---|
| Eureka Server | 8761 | Service registry |
| Config Server | 8888 | Reads `.properties` configuration from the separate Git repository in `config-repo/` |
| Customer Service | 8080 | Customer REST API and customer-order lookup |
| Order Service | 8081 | Order REST API |
| AI Q&A Service | 8084 | Answers order questions using real MySQL rows and local Ollama |
| API Gateway | 8085 | Single entry point; routes to services through Eureka |

## Technology versions

- Java 17 or newer
- Spring Boot 4.1.3
- Spring Cloud 2025.1.5 (compatible with Spring Boot 4.0.x)
- Spring AI 2.0.3
- MySQL 8.x
- Ollama (local model runtime)

The services use Spring Boot's managed dependency versions. Do not add individual versions for Spring Framework, Jackson, Logback, or Tomcat unless a verified compatibility reason requires it.

## 1. Prepare MySQL

1. Start the MySQL80 service.
2. Open MySQL Workbench.
3. Open `database/sample-data.sql` and execute it. This creates `orderdb` and inserts sample rows with customer IDs 101–103 and order IDs 1001–1005. `INSERT IGNORE` prevents duplicate IDs if you run the script again.
4. Set environment variables for each Spring Boot run configuration:
   - `DB_USERNAME=root` (or your MySQL username)
   - `DB_PASSWORD=your_actual_mysql_password`

Do not commit your real password. The old password file was intentionally removed from this project. Since it was included in the ZIP you shared, change that MySQL password before using this project.

## 2. Prepare Ollama

Install and start Ollama, then run this command in PowerShell:

```powershell
ollama pull llama3.2:3b
```

Keep Ollama running. The AI service uses `http://localhost:11434` by default. You can override `OLLAMA_BASE_URL` and `OLLAMA_MODEL` in its Run Configuration.

## 3. Import the project in IntelliJ

1. Extract the ZIP to a folder.
2. Open the extracted root folder (the folder containing this `pom.xml`) in IntelliJ IDEA.
3. If prompted, choose **Open as Project** and allow Maven to import all modules.
4. Set Project SDK to Java 17 or newer.
5. Wait for Maven indexing and dependency downloads to finish.

Import the root `pom.xml` as a Maven project and allow IntelliJ to resolve dependencies before running the applications. The Maven wrapper is included. A full package build could not be completed in the preparation environment because Maven Central could not be reached; verify the Maven import/build in IntelliJ on your computer. Running the complete system also requires your local MySQL and Ollama installations.

## 4. Start services in this order

Keep each application running in its own Run window. Start these one at a time:

1. `EurekaServerApplication` — open `http://localhost:8761`.
2. `ConfigServerApplication` — its working directory must be the `config-server` folder so `file:../config-repo` resolves correctly. Test `http://localhost:8888/customer-service/default` and confirm it returns customer-service properties.
3. `CustomerServiceApplication` — set `DB_USERNAME` and `DB_PASSWORD` in its Run Configuration.
4. `OrderServiceApplication` — set the same database environment variables.
5. `AiQaServiceApplication` — set database variables and ensure Ollama is running.
6. `ApiGatewayApplication`.

If you run Config Server from a different working directory, update `spring.cloud.config.server.git.uri` in `config-server/src/main/resources/application.properties` to the correct local path. The `config-repo` folder is a separate Git repository with its own initial commit.

After the services start, refresh the Eureka dashboard. You should see CUSTOMER-SERVICE, ORDER-SERVICE, AI-QA-SERVICE, and API-GATEWAY registered. Config Server is not a Eureka client in this setup.

## 5. Test the APIs

Use Postman or PowerShell. The gateway is the entry point for application APIs.

### Get customers

```http
GET http://localhost:8085/api/customers
```

### Get orders

```http
GET http://localhost:8085/api/orders
```

### Get orders for customer 101

```http
GET http://localhost:8085/api/orders/customer/101
```

### Get a customer's orders through Customer Service

```http
GET http://localhost:8085/api/customers/101/orders
```

Customer Service resolves `order-service` through Eureka; it does not use a hard-coded `localhost:8081` URL.

### Ask the AI a database question

```http
POST http://localhost:8085/api/ai/ask
Content-Type: application/json

{
  "question": "How many orders does customer 101 have, and what did they order?"
}
```

Other example questions:

- `Who orders what?`
- `What did customer 102 order?`
- `How many orders are in the database?`

The AI service first queries MySQL using fixed, read-only SQL. It then gives those actual rows to Ollama as context. The model is instructed not to invent missing records. Ollama is a local language model, not the source of order facts.

## 6. Centralized configuration and Git

The `config-repo/` directory is a separate Git repository. It contains:

- `application.properties` — shared Eureka settings
- `customer-service.properties`
- `order-service.properties`
- `api-gateway.properties`
- `ai-qa-service.properties`

These configuration files are committed on the repository's `main` branch so Config Server can read them.

Config Server reads those files through its Git backend. To connect this local config repository to GitHub, create an empty private repository and run these commands from `config-repo/`:

```powershell
git remote add origin https://github.com/YOUR-ACCOUNT/YOUR-CONFIG-REPO.git
git push -u origin main
```

Then update `spring.cloud.config.server.git.uri` to that HTTPS repository URL and restart Config Server. Never put Git passwords or tokens in configuration files.

## 7. Git commits

The main application repository is on the existing branch `lab10_ai_microservices_eureka`. After reviewing and testing the project, commit the completed work from the root folder:

```powershell
git add -A
git commit -m "Complete gateway config and AI microservices"
git push
```

The `config-repo` repository is separate and must be pushed separately if you create a remote for it.

## Notes and troubleshooting

- `DB_PASSWORD` must be present in the Run Configuration for Customer Service, Order Service, and AI Q&A Service.
- Start Config Server before any service that imports configuration from it.
- Start Eureka Server before registering services.
- Start Ollama and pull `llama3.2:3b` before testing `/api/ai/ask`.
- If a port is already in use, stop the older application instance before starting the new one.
- Security scanners can report transitive dependencies. This project uses Spring's compatible BOMs instead of manually forcing individual transitive library versions. Re-run the scanner after Maven has resolved the new dependency tree.
