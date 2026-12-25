# bank-service-multi-connector
[![Java CI with Maven](https://github.com/BilalElakry/bank-service-multi-connecteur-jwt/actions/workflows/ci.yml/badge.svg)](https://github.com/BilalElakry/bank-service-multi-connecteur-jwt/actions/workflows/ci.yml)

Implement a Micro-service with Spring Boot with the 03 layers:
- Data Access Layer: with Spring Data JPA.
- Business Layer.
- Web Layer with the following APIs:
  
    1- REST API.
  
    2- SOAP API.
  
    3- GraphQL API.
  
    4- gRPC API.

We will take the same model that we implemented in workshop https://github.com/abbouformations/bank-service-graphql.git  in which we used GraphQL. As a reminder, the web service offers the following services:
- Consult the list of bank customers.
- Consult a customer by their identity number.
- Consult the list of bank accounts.
- Consult a bank account by its RIB.
- Make transfers from one account to another account.

  ![image](https://github.com/abbouformations/bank-service-graphql/assets/135717843/d65afbd0-4b65-4445-b01e-1e8fde02e123)

# Bank Service Multi-Connector JWT

An educational banking backend implementing stateless JWT authentication and Role-Based Access Control (RBAC) using Spring Boot 4 and Spring Security 7.

## Features

- JWT authentication using the HS512 signing algorithm.
- Password hashing with BCrypt.
- Role-based and permission-based authorization.
- Customer and bank account management.
- Bank transfers and transaction history.
- REST, SOAP, GraphQL and gRPC connectors.
- H2 in-memory database.
- Centralized exception handling.
- Stateless HTTP authentication.

## Technology Stack

| Technology | Version / Purpose |
|---|---|
| Java | 21 |
| Spring Boot | 4.0.0 |
| Spring Security | 7 |
| Spring Data JPA | Persistence |
| Hibernate | ORM |
| JJWT | 0.9.1 |
| H2 | In-memory database |
| ModelMapper | DTO mapping |
| Lombok | Boilerplate reduction |
| Maven | Build and dependency management |
| Bruno | API testing |

## Security Architecture

The REST authentication process follows these steps:

1. The user submits credentials to `/auth/signin`.
2. Spring Security authenticates the user.
3. The server generates a signed JWT.
4. The client sends the JWT in the Authorization header.
5. The JWT filter validates the token and loads user authorities.
6. Method-level security checks the required permissions.

## Roles

| User | Assigned roles |
|---|---|
| Agent | ROLE_AGENT_GUICHET |
| Read-only agent | ROLE_AGENT_GUICHET_GET |
| Customer | ROLE_CLIENT |
| Administrator | ROLE_AGENT_GUICHET + ROLE_CLIENT |

## Getting Started

### Prerequisites

- Java 21
- Maven
- OpenSSL
- Git

### Clone the repository

```bash
git clone https://github.com/BilalElakry/bank-service-multi-connecteur-jwt.git
cd bank-service-multi-connecteur-jwt
```

### Configure the JWT secret

```bash
export JWT_SECRET="$(openssl rand -base64 64 | tr -d '\n')"
```

Never commit a real JWT secret to the repository.

### Build and run

```bash
mvn clean test
mvn spring-boot:run
```

The application is available at `http://localhost:8080`.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /auth/signin | User authentication |
| POST | /auth/signup | User registration |
| GET | /api/rest/customer/agent_guichet/all | List customers |
| GET | /api/rest/bank/all | List bank accounts |
| GET | /api/rest/bank?rib=RIB_1 | Retrieve a bank account |
| POST | /api/rest/bank/create | Create a bank account |
| POST | /api/rest/transaction/create | Create a bank transfer |
| GET | /api/rest/transaction | Retrieve transaction history |

Protected endpoints require a valid Bearer token and the appropriate permissions.

## Testing

The project has been validated using:

- 20 successful functional API scenarios with Bruno.
- One successful Maven test covering bank account mapping.
- Authentication and authorization checks.
- Invalid credentials and malformed JWT rejection.
- Role and permission separation.

## Known Limitations

This project is intended for educational purposes and is not production-ready.

- Legacy JJWT version retained for compatibility with the practical assignment.
- gRPC security is not implemented.
- SOAP and GraphQL security have not been fully validated.
- Account ownership authorization requires additional implementation.
- Demo credentials and the H2 console are intended for local development only.

## Academic Context

TP16 — Spring Security and JWT

Module: Frameworks JEE et Architecture Micro-service

Implemented by Bilal Elakry.

## Acknowledgements

Based on the original banking application provided by the instructor:

https://github.com/abbouformations/bank-service-multi-connecteur

Extended with JWT authentication, RBAC, Spring Boot 4 compatibility fixes and functional security testing.
