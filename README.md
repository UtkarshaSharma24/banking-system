# Banking Management System

A secure backend banking application developed using Java and Spring Boot. It provides customer registration, JWT-based authentication, bank account management, deposits, withdrawals, fund transfers, and transaction history.

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot
- **Database:** MySQL
- **ORM:** Spring Data JPA, Hibernate
- **Security:** Spring Security, JWT Authentication
- **Build Tool:** Maven
- **API Testing:** Postman
- **Validation:** Jakarta Bean Validation

## Features

- Customer registration and login
- JWT-based authentication and authorization
- Create and manage bank accounts
- View customer-owned accounts
- Deposit money
- Withdraw money with balance validation
- Transfer funds between accounts
- View transaction history
- Prevent unauthorized account access
- Validate transaction amounts
- Centralized exception handling
- Duplicate customer registration protection

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── Banking/
│   │       └── and/
│   │           └── Transaction/
│   │               └── Management/
│   │                   └── System/
│   │                       ├── controller/
│   │                       ├── dto/
│   │                       ├── entity/
│   │                       ├── exception/
│   │                       ├── repository/
│   │                       ├── security/
│   │                       ├── service/
│   │                       └── BankingSystemApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── Banking/
            └── and/
                └── Transaction/
                    └── Management/
                        └── System/
                            └── BankingSystemApplicationTests.java
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers/register` | Register customer |
| POST | `/api/auth/login` | Customer login |
| POST | `/api/accounts/create` | Create bank account |
| GET | `/api/accounts/my-accounts` | View my accounts |
| POST | `/api/accounts/deposit` | Deposit money |
| POST | `/api/accounts/withdraw` | Withdraw money |
| POST | `/api/accounts/transfer` | Transfer funds |
| GET | `/api/transactions/history/{accountNumber}` | View transaction history |

Protected endpoints require a JWT Bearer Token.

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE banking_system;
```

Configure database credentials and JWT secret using environment variables:

- `DB_USERNAME`
- `DB_PASSWORD`
- `APP_JWT_SECRET`

Never commit database passwords or JWT secrets to GitHub.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/UtkarshaSharma24/banking-system.git
```

2. Open the project directory:

```bash
cd banking-system
```

3. Configure MySQL and the required environment variables.

4. Run the application on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

5. The application starts at:

```text
http://localhost:8080
```

## Testing

APIs were tested using Postman, including:

- Customer registration and login
- JWT authentication
- Account creation and retrieval
- Deposit, withdrawal and fund transfer
- Transaction history
- Invalid and negative transaction amounts
- Duplicate customer registration
- Missing account handling

## Exception Handling

Centralized exception handling provides structured API responses for:

- Resource not found (404)
- Unauthorized account access (403)
- Invalid requests and business validation errors (400)

## Author

**Utkarsh Sharma**

GitHub: [UtkarshaSharma24](https://github.com/UtkarshaSharma24)

Project Repository: [Banking Management System](https://github.com/UtkarshaSharma24/banking-system)
