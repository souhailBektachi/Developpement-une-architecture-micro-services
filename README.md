# E-Commerce Microservices Application

A microservices-based e-commerce application built with Spring Boot and Spring Cloud.

## Architecture

```
                                    ┌─────────────────┐
                                    │  Config Server  │
                                    │   (Port 9999)   │
                                    └────────┬────────┘
                                             │
                    ┌────────────────────────┼────────────────────────┐
                    │                        │                        │
                    ▼                        ▼                        ▼
         ┌──────────────────┐    ┌──────────────────┐    ┌──────────────────┐
         │ Customer Service │    │ Inventory Service│    │  Billing Service │
         │   (Port 8081)    │    │   (Port 8082)    │    │   (Port 8083)    │
         └────────┬─────────┘    └────────┬─────────┘    └────────┬─────────┘
                  │                       │                       │
                  └───────────────────────┼───────────────────────┘
                                          │
                                          ▼
                              ┌──────────────────────┐
                              │  Discovery Service   │
                              │  (Eureka - Port 8761)│
                              └──────────┬───────────┘
                                         │
                                         ▼
                              ┌──────────────────────┐
                              │   Gateway Service    │
                              │     (Port 8888)      │
                              └──────────────────────┘
```

## Services

| Service | Port | Description |
|---------|------|-------------|
| **Config Service** | 9999 | Centralized configuration management using Spring Cloud Config |
| **Discovery Service** | 8761 | Service registry and discovery using Netflix Eureka |
| **Gateway Service** | 8888 | API Gateway using Spring Cloud Gateway |
| **Customer Service** | 8081 | Manages customer data with REST API |
| **Inventory Service** | 8082 | Manages product inventory with REST API |
| **Billing Service** | 8083 | Handles billing operations using OpenFeign for inter-service communication |

## Tech Stack

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Cloud**
  - Spring Cloud Config
  - Spring Cloud Netflix Eureka
  - Spring Cloud Gateway
  - Spring Cloud OpenFeign
- **Spring Data JPA**
- **Spring Data REST**
- **H2 Database** (for development)
- **Maven**

## Prerequisites

- JDK 17 or higher
- Maven 3.8+
- Git

## Getting Started

### 1. Clone the repository

```bash
git clone <repository-url>
cd ecommerce_app
```

### 2. Start services in order

Start the services in the following order to ensure proper dependency resolution:

```bash
# 1. Config Service (must be first)
cd config-service
./mvnw spring-boot:run

# 2. Discovery Service
cd ../discovery-service
./mvnw spring-boot:run

# 3. Gateway Service
cd ../gateway-service
./mvnw spring-boot:run

# 4. Customer Service
cd ../customer-service
./mvnw spring-boot:run

# 5. Inventory Service
cd ../inventory-service
./mvnw spring-boot:run

# 6. Billing Service
cd ../billing-service
./mvnw spring-boot:run
```

## API Endpoints

### Gateway (Port 8888)

All services are accessible through the gateway:

- **Customers**: `http://localhost:8888/customer-service/customers`
- **Products**: `http://localhost:8888/inventory-service/products`
- **Bills**: `http://localhost:8888/billing-service/bills`

### Direct Service Access

- **Eureka Dashboard**: `http://localhost:8761`
- **Customer Service**: `http://localhost:8081/customers`
- **Inventory Service**: `http://localhost:8082/products`
- **Billing Service**: `http://localhost:8083/bills`

## Project Structure

```
ecommerce_app/
├── config-repo/              # Git repository for configurations
├── config-service/           # Spring Cloud Config Server
├── discovery-service/        # Eureka Service Discovery
├── gateway-service/          # Spring Cloud Gateway
├── customer-service/         # Customer microservice
├── inventory-service/        # Inventory microservice
├── billing-service/          # Billing microservice
└── pom.xml                   # Parent POM
```

## Configuration

The application uses Spring Cloud Config for centralized configuration. Configuration files are stored in the `config-repo` directory.

## Author

**Souhail Bektachi**

## License

This project is licensed under the MIT License.
