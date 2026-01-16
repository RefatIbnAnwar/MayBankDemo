# MayBank Demo

A comprehensive Spring Boot REST API for MayBank operations with integrated OpenAPI/Swagger documentation.

## Features

- **Account Management**: Create, read, update, and delete customer accounts
- **Transaction Management**: Handle financial transactions between accounts
- **OpenAPI/Swagger Documentation**: Interactive API documentation
- **Validation**: Request validation using Jakarta validation constraints
- **Database**: H2 in-memory database with JPA/Hibernate ORM
- **RESTful API**: Fully RESTful endpoints with proper HTTP status codes

## Project Structure

```
src/
├── main/
│   ├── java/com/maybank/demo/
│   │   ├── MayBankDemoApplication.java     # Spring Boot entry point
│   │   ├── config/
│   │   │   └── OpenApiConfig.java          # OpenAPI configuration
│   │   ├── controller/
│   │   │   ├── AccountController.java      # Account REST endpoints
│   │   │   ├── TransactionController.java  # Transaction REST endpoints
│   │   │   └── HealthController.java       # Health check endpoint
│   │   ├── service/
│   │   │   ├── AccountService.java
│   │   │   ├── TransactionService.java
│   │   │   └── impl/                       # Service implementations
│   │   ├── repository/
│   │   │   ├── AccountRepository.java
│   │   │   └── TransactionRepository.java
│   │   ├── entity/
│   │   │   ├── Account.java
│   │   │   └── Transaction.java
│   │   └── dto/                            # Data Transfer Objects
│   │       ├── AccountDTO.java
│   │       ├── CreateAccountRequestDTO.java
│   │       ├── UpdateAccountRequestDTO.java
│   │       ├── TransactionDTO.java
│   │       └── CreateTransactionRequestDTO.java
│   └── resources/
│       ├── application.yml                 # Spring Boot configuration
│       └── openapi.yaml                    # OpenAPI specification
└── test/                                   # Test files
```

## Technologies

- **Java 17**
- **Spring Boot 3.2.1**
- **Spring Data JPA**
- **H2 Database**
- **Springdoc OpenAPI 2.1.0** (Swagger UI)
- **Lombok**
- **Maven**

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Getting Started

### 1. Build the Project

```bash
mvn clean install
```

### 2. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Access Swagger UI

Open your browser and navigate to:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs (JSON)**: http://localhost:8080/v3/api-docs
- **H2 Console**: http://localhost:8080/h2-console

## API Endpoints

### Accounts

- `GET /api/accounts` - Get all accounts
- `POST /api/accounts` - Create a new account
- `GET /api/accounts/{accountId}` - Get account by ID
- `PUT /api/accounts/{accountId}` - Update account
- `DELETE /api/accounts/{accountId}` - Delete account

### Transactions

- `GET /api/accounts/{accountId}/transactions` - Get account transactions
- `POST /api/transactions` - Create a transaction

### Health

- `GET /health` - Health check

## Example Requests

### Create an Account

```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountNumber": "ACC001",
    "accountHolder": "John Doe",
    "initialBalance": 10000.00
  }'
```

### Get All Accounts

```bash
curl http://localhost:8080/api/accounts
```

### Create a Transaction

```bash
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "fromAccountId": "550e8400-e29b-41d4-a716-446655440001",
    "toAccountId": "550e8400-e29b-41d4-a716-446655440002",
    "amount": 500.00,
    "type": "TRANSFER",
    "description": "Payment for invoice #123"
  }'
```

## Configuration

The application is configured via `src/main/resources/application.yml`:

```yaml
spring:
  application:
    name: maybank-demo
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: false
  datasource:
    url: jdbc:h2:mem:testdb
    driverClassName: org.h2.Driver
    username: sa
    password:
  h2:
    console:
      enabled: true

server:
  port: 8080
```

## OpenAPI Specification

The complete OpenAPI specification is available in `src/main/resources/openapi.yaml`. It includes:

- API information and contact details
- All endpoints with detailed descriptions
- Request/response schemas
- Parameter definitions
- Status code definitions
- Error responses

## Database

The application uses an in-memory H2 database with automatic schema creation and sample data initialization.

### H2 Configuration Features

- **Mode**: MySQL-compatible mode for better compatibility
- **Connection Pooling**: HikariCP with optimized settings
  - Maximum pool size: 10 connections
  - Minimum idle: 2 connections
  - Connection timeout: 20 seconds
- **Auto Initialization**: `data.sql` loads sample data automatically on startup
- **Schema**: Automatically created from entity annotations

### Sample Data

The application comes with pre-loaded sample data:

**Accounts:**
- 5 sample accounts with different statuses and balances
- Account numbers range from ACC001 to ACC005
- Balance amounts from 25,000 to 150,000

**Transactions:**
- 5 sample transactions showing various transfer scenarios
- All transactions marked as COMPLETED
- Demonstrates payment, refund, salary, and utility scenarios

### Accessing H2 Console

1. Navigate to: http://localhost:8080/h2-console
2. **JDBC URL**: `jdbc:h2:mem:maybankdb`
3. **Username**: `sa`
4. **Password**: (leave empty)

**Available Tables:**
- `accounts` - Customer accounts
- `transactions` - Financial transactions

### Customizing Data

To modify sample data, edit [data.sql](src/main/resources/data.sql):

```sql
INSERT INTO accounts (id, account_number, account_holder, balance, status, created_at, updated_at) VALUES
('550e8400-e29b-41d4-a716-446655440001', 'ACC001', 'John Doe', 50000.00, 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
```

Data is loaded automatically on each application startup.

## Development

### Adding New Endpoints

1. Create a DTO class in `com.maybank.demo.dto`
2. Create a Service interface and implementation
3. Create a Controller with proper OpenAPI annotations
4. Update the OpenAPI specification in `openapi.yaml`

### Entity Relationships

- **Account**: Represents a customer account with balance tracking
- **Transaction**: Represents a financial transaction between accounts

## Testing

Run the test suite:

```bash
mvn test
```

## API Documentation

Full interactive API documentation is available through Swagger UI:
- Visit: http://localhost:8080/swagger-ui.html
- Try out endpoints directly from the UI
- View request/response schemas
- See example values

## License

Apache License 2.0 - See LICENSE file for details

## Support

For support, please contact: support@maybank.com

