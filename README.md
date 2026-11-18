# SpendWise – Corporate Financial Expense Analytics & Budget Reconciliation System

## 📌 Project Overview

**SpendWise** is a microservices-based financial expense management and analytics system designed to simplify expense tracking, category management, and financial reporting.

The application allows users to manage their expenses, organize transactions into categories, and generate expense reports. It uses a distributed microservices architecture to provide modularity, scalability, and easier maintenance.

The system uses Spring Boot microservices, Spring Cloud Netflix Eureka for service discovery, an API Gateway for request routing, and JWT-based authentication for securing APIs.

## 🎯 Objectives

- Simplify daily expense tracking and management.
- Organize expenses using categories.
- Provide CRUD operations for expense and category management.
- Secure API endpoints using JWT authentication.
- Enable communication between independent microservices.
- Use load balancing to distribute requests across multiple service instances.
- Generate expense reports for users.

## 🏗️ System Architecture

SpendWise consists of the following microservices:

| Service | Port | Responsibility |
|---|---:|---|
| Eureka Server | 8761 | Service registration and discovery |
| API Gateway | 8080 | Central entry point and request routing |
| Auth Service | 8081 | User registration, login, and JWT generation |
| Category Service | 8082 | Category management |
| Expense Service | 8083, 8085 | Expense management and load balancing |
| Report Service | 8084 | Expense report generation and retrieval |

### Architecture Flow

1. The client sends requests through the API Gateway.
2. The Gateway routes requests to the appropriate microservice.
3. Eureka helps services discover registered service instances.
4. The Auth Service handles user registration and authentication.
5. The Expense and Category Services manage financial records.
6. The Report Service generates and retrieves expense reports.
7. Multiple Expense Service instances support load balancing.

## ✨ Key Features

### 1. Microservices Architecture
- Independent services for different business functionalities.
- Service registration and discovery using Eureka.
- API Gateway-based request routing.

### 2. User Authentication
- User registration and login.
- JWT token generation.
- Token validation for protected API requests.
- Stateless authentication.

### 3. Expense Management
- Add new expenses.
- Retrieve all expenses.
- Retrieve individual expenses by ID.
- Update existing expenses.
- Delete expenses.

### 4. Category Management
- Create expense categories.
- View available categories.
- Update categories.
- Delete categories.

### 5. Expense Reporting
- Generate reports for users.
- Retrieve all generated reports.
- Retrieve reports based on username.

### 6. Load Balancing
- Multiple Expense Service instances.
- Service discovery through Eureka.
- Request distribution through the API Gateway.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Microservice development |
| Spring Cloud | Microservices infrastructure |
| Spring Cloud Netflix Eureka | Service discovery |
| Spring Cloud Gateway | API routing |
| Spring Security | API security |
| JWT | Token-based authentication |
| Spring Data JPA | Database interaction |
| PostgreSQL | Database |
| Maven | Dependency and build management |
| Swagger / OpenAPI | API documentation and testing |
| Postman | API testing |
| Eclipse / VS Code | Development environments |

## 📂 Project Structure

```text
SpendWise/
│
├── eureka-server/
│
├── api-gateway/
│
├── auth-service/
│
├── category-service/
│
├── expense-service/
│
└── report-service/
```

## 🚀 Getting Started

### Prerequisites

Make sure the following software is installed:

- Java 21
- Maven
- PostgreSQL
- Eclipse or IntelliJ IDEA
- Postman (optional, for API testing)

### Installation

**1. Clone the repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**2. Open the project**

Import the microservices into your preferred Java IDE as Maven projects.

**3. Configure the database**

Update the database connection details in the `application.properties` file of the relevant services.

Configure your PostgreSQL database URL, username, and password.

**4. Start the microservices**

Run the services in the following order:

1. Eureka Server
2. Auth Service
3. Category Service
4. Expense Service
5. Report Service
6. API Gateway

**5. Access Eureka Dashboard**

```text
http://localhost:8761
```

**6. Access API Gateway**

```text
http://localhost:8080
```

## 🔐 Authentication Flow

1. A user registers through the Auth Service.
2. The user logs in with valid credentials.
3. The Auth Service generates a JWT token.
4. The client includes the token in the Authorization header.
5. Protected services validate the token before processing requests.

Example Authorization header:

```text
Authorization: Bearer YOUR_JWT_TOKEN
```

## 📖 API Documentation

Swagger UI is used for API documentation and testing.

Individual service documentation URLs (when Swagger is configured):

| Service | Swagger URL |
|---|---|
| Auth | `http://localhost:8081/swagger-ui/index.html` |
| Category | `http://localhost:8082/swagger-ui/index.html` |
| Expense | `http://localhost:8083/swagger-ui/index.html` |
| Report | `http://localhost:8084/swagger-ui/index.html` |

The API Gateway can also be configured to provide a combined Swagger UI for the services.

## 🧪 Testing

The APIs can be tested using Postman or Swagger UI.

Testing includes:

- User registration and login.
- JWT authentication and token validation.
- Expense CRUD operations.
- Category CRUD operations.
- Expense report generation and retrieval.
- Load balancing across Expense Service instances.

## 🔮 Future Enhancements

- Interactive financial analytics dashboard.
- Automated expense categorization.
- Budget creation and tracking.
- Expense threshold notifications.
- Advanced financial reports and visualizations.
- Cloud deployment and CI/CD automation.

## 👨‍💻 Project Information

**Project Name:** SpendWise – Corporate Financial Expense Analytics & Budget Reconciliation System

**Project Type:** Microservices-Based Application

**Domain:** Financial Management and Analytics

**Primary Language:** Java

---

*SpendWise aims to make financial expense management more organized, secure, and efficient through a scalable microservices architecture.*
