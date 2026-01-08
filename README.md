# Trading SDK – Bajaj Broking (Campus Hiring Assignment)

## Overview

This project implements a **simplified Trading SDK** using **Java 17**, **Spring Boot**, and **Maven**.  
It simulates a stock trading backend with in-memory storage, allowing users to:

- View tradable instruments
- Place buy/sell orders (MARKET / LIMIT)
- Check order status
- View executed trades
- Fetch current portfolio holdings

No real market connectivity is required. All data is stored in-memory.

---

## Project Structure

trading/
├─ .mvn/ # Maven wrapper
├─ mvnw, mvnw.cmd # Maven wrapper scripts
├─ src/
│ ├─ main/
│ │ ├─ java/com/bajaj/trading/
│ │ │ ├─ TradingApplication.java
│ │ │ ├─ model/
│ │ │ │ ├─ Instrument.java
│ │ │ │ ├─ Order.java
│ │ │ │ ├─ Trade.java
│ │ │ │ └─ Portfolio.java
│ │ │ ├─ service/
│ │ │ │ ├─ InstrumentService.java
│ │ │ │ ├─ OrderService.java
│ │ │ │ ├─ TradeService.java
│ │ │ │ └─ PortfolioService.java
│ │ │ └─ controller/
│ │ │ ├─ InstrumentController.java
│ │ │ ├─ OrderController.java
│ │ │ ├─ TradeController.java
│ │ │ └─ PortfolioController.java
│ │ └─ resources/
│ │ ├─ application.properties
│ │ ├─ static/
│ │ └─ templates/
│ └─ test/java/com/bajaj/trading/
│ └─ TradingApplicationTests.java
├─ target/ # Compiled classes, build artifacts
├─ pom.xml # Maven project file
├─ README.md # This file
├─ .gitignore
├─ Help.md
└─ -UseBasicParsing # (PowerShell command snippet saved)

yaml
Copy code

---

## Setup and Run Instructions

1. **Clone or download** the project.  
2. **Open in VS Code** (or any IDE with Java 17 + Maven).  
3. **Build the project** using Maven:

```bash
./mvnw clean install
Run the Spring Boot application:

bash
Copy code
./mvnw spring-boot:run
The server runs at:

arduino
Copy code
http://localhost:8080
Use curl, Postman, or a browser to access the APIs.



API Details

1. Instruments
GET /api/v1/instruments

Returns all tradable instruments.

Sample Response:

json
Copy code
[
  { "symbol": "INFY", "exchange": "NSE", "instrumentType": "STOCK", "lastTradedPrice": 1500.0 },
  { "symbol": "TCS", "exchange": "NSE", "instrumentType": "STOCK", "lastTradedPrice": 3200.0 },
  { "symbol": "RELIANCE", "exchange": "BSE", "instrumentType": "STOCK", "lastTradedPrice": 2500.0 }
]

2. Orders
Place Order
POST /api/v1/orders

Request Body Example:

json
Copy code
{
  "symbol": "TCS",
  "orderType": "BUY",
  "orderStyle": "MARKET",
  "quantity": 10,
  "price": 1000
}
Response:

json
Copy code
{
  "orderId": "uuid-generated",
  "symbol": "TCS",
  "orderType": "BUY",
  "orderStyle": "MARKET",
  "quantity": 10,
  "price": 1000.0,
  "status": "EXECUTED"
}
Notes:

MARKET orders execute immediately at a simulated market price.

LIMIT orders execute only if the price matches market conditions.

Get Order Status
GET /api/v1/orders/{orderId}

Returns the status of a specific order (PLACED, EXECUTED, CANCELLED).

Get All Orders
GET /api/v1/orders

Returns all orders placed during the session.

3. Trades
GET /api/v1/trades

Returns all executed trades.

Sample Response:

json
Copy code
[
  {
    "tradeId": "uuid",
    "orderId": "uuid",
    "symbol": "TCS",
    "orderType": "BUY",
    "quantity": 10,
    "price": 1000.0
  }
]

4. Portfolio
GET /api/v1/portfolio

Returns current portfolio holdings (aggregated by symbol).

Sample Response:

json
Copy code
[
  { "symbol": "TCS", "quantity": 20, "averagePrice": 1000.0, "currentValue": 20000.0 },
  { "symbol": "INFY", "quantity": 10, "averagePrice": 1400.0, "currentValue": 14000.0 }
]


Assumptions
Single hardcoded user; authentication is not implemented.

Fixed market prices used for MARKET orders (DEFAULT_MARKET_PRICE = 1000.0).

All data is stored in-memory; restarting the server clears data.

Portfolio uses weighted average price for holdings.

Only simple validation and error handling (IllegalArgumentException) implemented.

LIMIT orders execute only if price conditions are satisfied.



Sample Commands (PowerShell)

Place MARKET order:

curl -Method POST http://localhost:8080/api/v1/orders `
-ContentType "application/json" `
-Body '{ "symbol": "TCS", "orderType": "BUY", "orderStyle": "MARKET", "quantity": 10, "price": 1000 }'


Place LIMIT order:

curl -Method POST http://localhost:8080/api/v1/orders `
-ContentType "application/json" `
-Body '{ "symbol": "INFY", "orderType": "BUY", "orderStyle": "LIMIT", "quantity": 5, "price": 1400 }'


Get All Trades:

curl http://localhost:8080/api/v1/trades -UseBasicParsing


Get Portfolio:

curl http://localhost:8080/api/v1/portfolio -UseBasicParsing

Notes

Tested using VS Code, PowerShell, and Postman.

All modules and services communicate via standard Spring Boot dependency injection.

Designed for educational purposes and assignment submission; no production readiness.


---
