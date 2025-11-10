# Bank Account Management Microservice

## Technologies Used
- **Framework**: Quarkus 
- **Language**: Java 17
- **Database**: PostgreSQL
- **Containerization**: Docker

## Features
1. Account Creation & Update
2. Cash Deposit
3. Cash Withdrawal
4. Fund Transfer between accounts

## API Endpoints

### Create Account
```
POST http://localhost:8080/api/accounts?number=ACC001&holder=John&balance=5000
```

### Update Account
```
PUT http://localhost:8080/api/accounts/ACC001?holder=JohnDoe
```

### Deposit
```
POST http://localhost:8080/api/accounts/ACC001/deposit?amount=1000
```

### Withdraw
```
POST http://localhost:8080/api/accounts/ACC001/withdraw?amount=500
```

### Transfer
```
POST http://localhost:8080/api/accounts/transfer?from=ACC001&to=ACC002&amount=2000
```

### List All Accounts
```
GET http://localhost:8080/api/accounts
```

### List All Transactions
```
GET http://localhost:8080/api/accounts/transactions
```

## Running Locally

### Steps
1. Start PostgreSQL:
```bash
docker run -d --name pg-bank \
  -e POSTGRES_DB=bankdb \
  -e POSTGRES_USER=bankuser \
  -e POSTGRES_PASSWORD=bankpass \
  -p 5432:5432 \
  postgres:14-alpine
```

2. Run application:
```bash
mvn quarkus:dev
```

## Running with Docker

### Build
```bash
mvn clean package
docker build -f src/main/docker/Dockerfile.jvm -t bank-service:1.0 .
```

### Run with Docker Compose
```bash
docker-compose up
```