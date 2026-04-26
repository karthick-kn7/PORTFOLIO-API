# Portfolio API

A Spring Boot backend application to manage investment portfolios with support for BUY, SELL, and SIP (Systematic Investment Plan) operations.

---

## 🚀 Features

- Create Portfolio
- Buy Stocks (with weighted average price calculation)
- Sell Stocks (with validation for insufficient quantity)
- SIP (Systematic Investment Plan)
  - Scheduled execution every 1 minute
  - Automatically creates BUY transactions
- PostgreSQL database integration
- Flyway database migrations
- Global exception handling

---

## 🛠 Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL (Docker)
- Flyway
- Maven

---

## ⚙️ Setup Instructions

### 1. Clone Repository

```bash
git clone https://github.com/karthick-kn7/PORTFOLIO-API.git
cd PORTFOLIO-API

---

### 2. Start PostgreSQL using Docker

docker compose up -d

---

### 3. Run Application

mvn spring-boot:run

Or (Windows):

.\mvnw.cmd spring-boot:run

---

### 4. Application URL

http://localhost:8081

---

## 📌 API Endpoints

🔹 Create Portfolio  
POST /v1/portfolios  

Body:
{
  "clientName": "Karthick",
  "riskProfile": "HIGH"
}

---

🔹 Buy Stock  
POST /v1/portfolios/{id}/transactions/buy  

Body:
{
  "symbol": "AAPL",
  "quantity": 10,
  "price": 150
}

---

🔹 Sell Stock  
POST /v1/portfolios/{id}/transactions/sell  

Body:
{
  "symbol": "AAPL",
  "quantity": 5
}

---

🔹 Get Portfolio  
GET /v1/portfolios/{id}

---

🔹 Create SIP  
POST /v1/portfolios/{id}/sips  

Body:
{
  "symbol": "AAPL",
  "amount": 1000,
  "cadence": "MONTHLY",
  "startDate": "2026-04-25"
}

---

## ⏱ SIP Execution

- Runs every 1 minute using Spring Scheduler  
- Fetches SIP records from DB  
- Simulates BUY using a fixed price (100)  
- Updates holdings automatically  

---

## 🗄 Database

- PostgreSQL runs via Docker on port 5432  
- Database name: portfolio_db  
- Managed using Flyway migrations  

---

## ⚠️ Notes

- BigDecimal is used for financial calculations  
- Exception handling implemented using @RestControllerAdvice  
- SIP is persisted in database (supports restart)  
- Fixed price simulation used for SIP execution  

---

## 📦 Project Structure

src/
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── exception
 └── resources/db/migration

---

## 🧪 Testing

APIs tested using Postman / PowerShell  

Example:

Invoke-RestMethod -Method GET http://localhost:8081/v1/portfolios/{id}