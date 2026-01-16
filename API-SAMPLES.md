# Postman API Calling Samples

## Quick Start

### Import into Postman
1. Open Postman
2. Click **Import** button
3. Select the **postman-collection.json** file from this project
4. All endpoints will be pre-configured and ready to use

---

## cURL Command Examples

### Health & Status

#### Health Check
```bash
curl -X GET http://localhost:8080/health
```

---

## Accounts API

### 1. Get All Accounts
```bash
curl -X GET http://localhost:8080/api/accounts \
  -H "Content-Type: application/json"
```

**Response:**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440001",
    "accountNumber": "ACC001",
    "accountHolder": "John Doe",
    "balance": 50000.00,
    "status": "ACTIVE",
    "createdAt": "2026-01-16T11:54:00",
    "updatedAt": "2026-01-16T11:54:00"
  },
  {
    "id": "550e8400-e29b-41d4-a716-446655440002",
    "accountNumber": "ACC002",
    "accountHolder": "Jane Smith",
    "balance": 75000.00,
    "status": "ACTIVE",
    "createdAt": "2026-01-16T11:54:00",
    "updatedAt": "2026-01-16T11:54:00"
  }
]
```

---

### 2. Get Account by ID
```bash
curl -X GET http://localhost:8080/api/accounts/550e8400-e29b-41d4-a716-446655440001 \
  -H "Content-Type: application/json"
```

**Response:**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440001",
  "accountNumber": "ACC001",
  "accountHolder": "John Doe",
  "balance": 50000.00,
  "status": "ACTIVE",
  "createdAt": "2026-01-16T11:54:00",
  "updatedAt": "2026-01-16T11:54:00"
}
```

---

### 3. Create Account
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountNumber": "ACC006",
    "accountHolder": "David Miller",
    "initialBalance": 50000.00
  }'
```

**Response (201 Created):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440006",
  "accountNumber": "ACC006",
  "accountHolder": "David Miller",
  "balance": 50000.00,
  "status": "ACTIVE",
  "createdAt": "2026-01-16T11:55:00",
  "updatedAt": "2026-01-16T11:55:00"
}
```

---

### 4. Update Account
```bash
curl -X PUT http://localhost:8080/api/accounts/550e8400-e29b-41d4-a716-446655440001 \
  -H "Content-Type: application/json" \
  -d '{
    "accountHolder": "John Doe Updated",
    "status": "ACTIVE"
  }'
```

**Response (200 OK):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440001",
  "accountNumber": "ACC001",
  "accountHolder": "John Doe Updated",
  "balance": 50000.00,
  "status": "ACTIVE",
  "createdAt": "2026-01-16T11:54:00",
  "updatedAt": "2026-01-16T11:55:00"
}
```

---

### 5. Delete Account
```bash
curl -X DELETE http://localhost:8080/api/accounts/550e8400-e29b-41d4-a716-446655440004 \
  -H "Content-Type: application/json"
```

**Response (204 No Content):**
```
(Empty response body)
```

---

## Transactions API

### 1. Get Account Transactions
```bash
curl -X GET "http://localhost:8080/api/accounts/550e8400-e29b-41d4-a716-446655440001/transactions?limit=10&offset=0" \
  -H "Content-Type: application/json"
```

**Response:**
```json
[
  {
    "id": "660f9501-f3ac-52e5-b827-557766551112",
    "fromAccountId": "550e8400-e29b-41d4-a716-446655440001",
    "toAccountId": "550e8400-e29b-41d4-a716-446655440002",
    "amount": 5000.00,
    "type": "TRANSFER",
    "status": "COMPLETED",
    "description": "Payment for invoice #123",
    "createdAt": "2026-01-16T11:54:00"
  },
  {
    "id": "660f9501-f3ac-52e5-b827-557766551116",
    "fromAccountId": "550e8400-e29b-41d4-a716-446655440001",
    "toAccountId": "550e8400-e29b-41d4-a716-446655440003",
    "amount": 1000.00,
    "type": "TRANSFER",
    "status": "COMPLETED",
    "description": "Utility payment",
    "createdAt": "2026-01-16T11:54:00"
  }
]
```

**Query Parameters:**
- `limit` (optional, default=10): Number of transactions to return
- `offset` (optional, default=0): Number of transactions to skip for pagination

---

### 2. Create Transaction
```bash
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "fromAccountId": "550e8400-e29b-41d4-a716-446655440001",
    "toAccountId": "550e8400-e29b-41d4-a716-446655440002",
    "amount": 2500.00,
    "type": "TRANSFER",
    "description": "Payment for services"
  }'
```

**Response (201 Created):**
```json
{
  "id": "660f9501-f3ac-52e5-b827-557766551120",
  "fromAccountId": "550e8400-e29b-41d4-a716-446655440001",
  "toAccountId": "550e8400-e29b-41d4-a716-446655440002",
  "amount": 2500.00,
  "type": "TRANSFER",
  "status": "COMPLETED",
  "description": "Payment for services",
  "createdAt": "2026-01-16T11:56:00"
}
```

---

## Sample Account IDs (Pre-loaded Data)

| ID | Account # | Holder | Balance | Status |
|---|---|---|---|---|
| `550e8400-e29b-41d4-a716-446655440001` | ACC001 | John Doe | 50,000.00 | ACTIVE |
| `550e8400-e29b-41d4-a716-446655440002` | ACC002 | Jane Smith | 75,000.00 | ACTIVE |
| `550e8400-e29b-41d4-a716-446655440003` | ACC003 | Michael Johnson | 100,000.00 | ACTIVE |
| `550e8400-e29b-41d4-a716-446655440004` | ACC004 | Sarah Williams | 25,000.00 | INACTIVE |
| `550e8400-e29b-41d4-a716-446655440005` | ACC005 | Robert Brown | 150,000.00 | ACTIVE |

---

## PowerShell Examples

### Get All Accounts
```powershell
$uri = "http://localhost:8080/api/accounts"
$response = Invoke-RestMethod -Uri $uri -Method Get
$response | ConvertTo-Json -Depth 3
```

### Create Account
```powershell
$uri = "http://localhost:8080/api/accounts"
$body = @{
    accountNumber = "ACC007"
    accountHolder = "Emma Wilson"
    initialBalance = 60000.00
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri $uri -Method Post -Body $body -ContentType "application/json"
$response | ConvertTo-Json
```

### Create Transaction
```powershell
$uri = "http://localhost:8080/api/transactions"
$body = @{
    fromAccountId = "550e8400-e29b-41d4-a716-446655440001"
    toAccountId = "550e8400-e29b-41d4-a716-446655440002"
    amount = 1500.00
    type = "TRANSFER"
    description = "Monthly payment"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri $uri -Method Post -Body $body -ContentType "application/json"
$response | ConvertTo-Json
```

---

## HTTP Status Codes

| Code | Meaning | Example |
|---|---|---|
| **200** | OK | Successful GET, PUT |
| **201** | Created | Successful POST |
| **204** | No Content | Successful DELETE |
| **400** | Bad Request | Invalid request body, missing fields |
| **404** | Not Found | Account doesn't exist |
| **500** | Server Error | Insufficient balance, database error |

---

## Common Error Responses

### Missing Required Field
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"accountNumber": "ACC008"}'
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2026-01-16T11:57:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Account holder name is required"
}
```

### Account Not Found
```bash
curl -X GET http://localhost:8080/api/accounts/invalid-id
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2026-01-16T11:57:00",
  "status": 404,
  "error": "Not Found",
  "message": "Account not found with ID: invalid-id"
}
```

### Insufficient Balance
```bash
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "fromAccountId": "550e8400-e29b-41d4-a716-446655440004",
    "toAccountId": "550e8400-e29b-41d4-a716-446655440001",
    "amount": 50000.00,
    "type": "TRANSFER"
  }'
```

**Response (500 Internal Server Error):**
```json
{
  "timestamp": "2026-01-16T11:57:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Insufficient balance in account: 550e8400-e29b-41d4-a716-446655440004"
}
```

---

## Transaction Types

| Type | Description |
|---|---|
| **TRANSFER** | Transfer between accounts |
| **DEPOSIT** | Deposit into account |
| **WITHDRAWAL** | Withdrawal from account |

---

## Account Status Values

| Status | Description |
|---|---|
| **ACTIVE** | Account is active and operational |
| **INACTIVE** | Account is inactive |
| **SUSPENDED** | Account is suspended |
| **CLOSED** | Account is closed |

---

## Tips

1. **Always include** `Content-Type: application/json` header for POST/PUT requests
2. **Use Swagger UI** for interactive testing: http://localhost:8080/swagger-ui.html
3. **Check H2 Console** for database state: http://localhost:8080/h2-console
4. **Copy account IDs** from "Get All Accounts" response to use in other requests
5. **Test error scenarios** to understand API behavior
6. **Enable verbose logging** for debugging:
   - In `application.yml` set `show-sql: true`
   - View logs in terminal where app is running
