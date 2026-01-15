# Spring Boot Microservices Architecture

A comprehensive microservices architecture built with Spring Boot 4.0.0, demonstrating modern cloud-native patterns including service discovery, API gateway, event-driven communication, observability, and OAuth2 security.

## 📋 Table of Contents

- [Architecture Overview](#architecture-overview)
- [Microservices](#microservices)
- [Technology Stack](#technology-stack)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Deployment](#deployment)
- [API Documentation](#api-documentation)
- [Observability](#observability)
- [Testing](#testing)

## 🏗️ Architecture Overview

This project implements a fully-featured e-commerce microservices system with the following components:

```
┌──────────────┐
│   Client     │
└──────┬───────┘
       │
       ▼
┌─────────────────────────────────────────┐
│         API Gateway (8089)              │
│    OAuth2/JWT + Circuit Breaker         │
└──────────┬──────────────────────────────┘
           │
    ┌──────┴──────┬──────────┬─────────────┐
    ▼             ▼          ▼             ▼
┌─────────┐  ┌─────────┐  ┌──────────┐  ┌─────────┐
│Product  │  │ Order   │  │Inventory │  │ Other   │
│Service  │  │Service  │  │Service   │  │Services │
│(8085)   │  │(8083)   │  │(8086)    │  │         │
└────┬────┘  └────┬────┘  └────┬─────┘  └─────────┘
     │            │             │
     ▼            ▼             ▼
┌─────────┐  ┌─────────┐  ┌─────────┐
│MongoDB  │  │ MySQL   │  │ MySQL   │
└─────────┘  └────┬────┘  └─────────┘
                  │
                  ▼
             ┌─────────┐
             │ Kafka   │
             └────┬────┘
                  │
                  ▼
          ┌──────────────┐
          │Notification  │
          │Service (8087)│
          └──────────────┘
```

### Order Creation Flow

```
Client → API Gateway → Order Service
                          ↓
                    Check Inventory (Feign Client with Circuit Breaker)
                          ↓
                    Save Order to MySQL
                          ↓
                    Publish Event to Kafka
                          ↓
                    Notification Service (Kafka Consumer)
                          ↓
                    Send Email Notification
```

## 🔧 Microservices

### 1. API Gateway (Port: 8089)
- **Purpose**: Single entry point for all client requests
- **Features**:
  - OAuth2/JWT authentication with Keycloak
  - Request routing to downstream services
  - Circuit breaker pattern implementation
  - Aggregated Swagger documentation
  - Rate limiting and retry logic

### 2. Product Service (Port: 8085)
- **Purpose**: Manage product catalog
- **Database**: MongoDB
- **Features**:
  - Create and retrieve products
  - Product data persistence
  - RESTful API endpoints

### 3. Order Service (Port: 8083)
- **Purpose**: Handle order processing
- **Database**: MySQL
- **Features**:
  - Create orders with inventory validation
  - Feign client integration with Inventory Service
  - Circuit breaker and retry patterns
  - Kafka event publishing
  - Order retrieval endpoints

### 4. Inventory Service (Port: 8086)
- **Purpose**: Track product inventory
- **Database**: MySQL
- **Features**:
  - Inventory stock management
  - Stock availability checking
  - CRUD operations for inventory
  - Pagination support

### 5. Notification Service (Port: 8087)
- **Purpose**: Send email notifications
- **Integration**: Kafka consumer
- **Features**:
  - Consumes order-placed events
  - Email notifications via JavaMailSender
  - Async event-driven architecture

## 🛠️ Technology Stack

### Core Framework
- **Spring Boot**: 4.0.0
- **Java**: 21
- **Maven**: Multi-module project

### Data Stores
- **MongoDB**: 7.0.5 (Product Service)
- **MySQL**: 8.0 (Order & Inventory Services)

### Message Broker
- **Apache Kafka**: 7.5.0
- **Zookeeper**: 7.5.0
- **Schema Registry**: 7.5.0
- **Kafka UI**: Latest

### Security
- **Keycloak**: 24.0.1 (OAuth2/OpenID Connect)
- **Spring Security**: OAuth2 Resource Server
- **JWT**: Token-based authentication

### Observability Stack
- **Prometheus**: Metrics collection
- **Grafana**: Visualization and dashboards
- **Loki**: Log aggregation
- **Tempo**: Distributed tracing
- **Micrometer**: Application metrics

### Resilience
- **Resilience4j**: Circuit Breaker, Retry, Time Limiter

### API Documentation
- **SpringDoc OpenAPI**: Swagger UI integration

### Deployment
- **Docker**: Containerization
- **Docker Compose**: Local orchestration
- **Kubernetes**: Production deployment
- **Kind**: Local Kubernetes cluster

## ✨ Features

### Microservices Patterns
- ✅ API Gateway pattern
- ✅ Service discovery
- ✅ Circuit breaker pattern
- ✅ Retry mechanism
- ✅ Event-driven architecture
- ✅ Database per service

### Security
- ✅ OAuth2/JWT authentication
- ✅ Centralized authorization with Keycloak
- ✅ Secure inter-service communication

### Observability
- ✅ Distributed tracing (Tempo)
- ✅ Centralized logging (Loki)
- ✅ Metrics monitoring (Prometheus + Grafana)
- ✅ Health checks and actuator endpoints

### Reliability
- ✅ Circuit breaker for fault tolerance
- ✅ Automatic retry logic
- ✅ Timeout configuration
- ✅ Graceful degradation

## 📦 Prerequisites

Before running this project, ensure you have:

- **Java 21** or higher
- **Maven 3.8+**
- **Docker** and **Docker Compose**
- **kubectl** (for Kubernetes deployment)
- **Go** (for Kind cluster creation)
- **Git**
- Docker Hub account (for pushing images)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd springboot_microservices
```

### 2. Start Infrastructure Services

Start all required infrastructure components using Docker Compose:

```bash
docker-compose up -d
```

This will start:
- MongoDB (Port: 27017)
- MySQL (Ports: 3306, 3307)
- Kafka + Zookeeper (Ports: 9092, 2181)
- Keycloak (Port: 8181)
- Prometheus (Port: 9090)
- Grafana (Port: 3000)
- Loki (Port: 3100)
- Tempo (Port: 9411)
- Kafka UI (Port: 8088)

### 3. Build the Project

Build all microservices:

```bash
mvn clean install -DskipTests
```

### 4. Run Services Locally

Start each service in separate terminals:

```bash
# Terminal 1 - Product Service
cd product-service
mvn spring-boot:run

# Terminal 2 - Inventory Service
cd inventory-service
mvn spring-boot:run

# Terminal 3 - Order Service
cd order-service
mvn spring-boot:run

# Terminal 4 - Notification Service
cd notification-service
mvn spring-boot:run

# Terminal 5 - API Gateway
cd api-gateway
mvn spring-boot:run
```

### 5. Verify Services

Check that all services are running:

- API Gateway: http://localhost:8089
- Product Service: http://localhost:8085
- Order Service: http://localhost:8083
- Inventory Service: http://localhost:8086
- Notification Service: http://localhost:8087

## 🐳 Deployment

### Docker Deployment

#### 1. Login to Docker Hub

```bash
docker login -u <your-docker-hub-username>
```

#### 2. Build and Push Images

```bash
mvn spring-boot:build-image \
  -DskipTests \
  -DdockerPassword=<your-docker-hub-token> \
  -Dspring-boot.build-image.publish=true
```

### Kubernetes Deployment

#### 1. Create Kind Cluster

```bash
cd kbs/kind
chmod +x create-kind-cluster.sh
./create-kind-cluster.sh
```

#### 2. Deploy Infrastructure

```bash
cd kbs/manifests
kubectl apply -f infrastructure/
```

Wait for all infrastructure pods to be ready:

```bash
kubectl get pods -w
```

#### 3. Deploy Applications

```bash
kubectl apply -f applications/
```

#### 4. Verify Deployment

```bash
# Check pods status
kubectl get pods

# Check services
kubectl get services

# Check logs
kubectl logs -f <pod-name>
```

## 📚 API Documentation

### Access Swagger UI

The API Gateway provides aggregated Swagger documentation for all services:

**Local Development:**
```
http://localhost:8089/swagger-ui.html
```

**Kubernetes:**
```bash
kubectl port-forward svc/api-gateway 8089:8089
```
Then visit: http://localhost:8089/swagger-ui.html

### Individual Service Documentation

- Product Service: http://localhost:8085/swagger-ui.html
- Order Service: http://localhost:8083/swagger-ui.html
- Inventory Service: http://localhost:8086/swagger-ui.html

## 🧪 Testing

### Sample API Requests

#### 1. Create Product

```bash
POST http://localhost:8089/api/product
Content-Type: application/json
Authorization: Bearer <token>

{
    "sku": "iphone_15",
    "name": "iPhone 15",
    "desc": "Latest iPhone model",
    "price": "1299.99"
}
```

#### 2. Get All Products

```bash
GET http://localhost:8089/api/product
Authorization: Bearer <token>
```

#### 3. Create Inventory

```bash
POST http://localhost:8089/api/inventory
Content-Type: application/json
Authorization: Bearer <token>

{
    "sku": "iphone_15",
    "quantity": 1000
}
```

#### 4. Get Inventory

```bash
GET http://localhost:8089/api/inventory/all?page=0&size=20&sort=id&sort=asc
Authorization: Bearer <token>
```

#### 5. Create Order

```bash
POST http://localhost:8089/api/orders
Content-Type: application/json
Authorization: Bearer <token>

{
    "sku": "iphone_15",
    "quantity": 2,
    "price": "1299.99",
    "userDetail": {
        "email": "customer@example.com",
        "firstName": "John",
        "lastName": "Doe"
    }
}
```

### Authentication

To authenticate with Keycloak:

1. **Access Keycloak Admin Console**:
   ```bash
   # Local
   http://localhost:8181
   
   # Kubernetes
   kubectl port-forward svc/keycloak 8181:8081
   http://localhost:8181
   ```
   
   Credentials: `admin / admin`

2. **Get Access Token**:
   Use OAuth2 client credentials or password grant flow to obtain JWT token

3. **Use Token**: Include the token in the Authorization header:
   ```
   Authorization: Bearer <your-jwt-token>
   ```

## 📊 Observability

### Grafana Dashboards

**Local:**
```bash
http://localhost:3000/?orgId=1
```

**Kubernetes:**
```bash
kubectl port-forward svc/grafana 3000:3000
```

Access at: http://localhost:3000

- **Credentials**: Anonymous access enabled (Admin role)
- **Dashboards**: Pre-configured for all microservices

### Prometheus Metrics

**Local:**
```bash
http://localhost:9090
```

**Kubernetes:**
```bash
kubectl port-forward svc/prometheus 9090:9090
```

### Kafka UI

**Local:**
```bash
http://localhost:8088
```

**Kubernetes:**
```bash
kubectl port-forward svc/kafka-ui 8088:8080
```

Monitor Kafka topics, messages, and consumer groups.

### Keycloak Admin

**Local:**
```bash
http://localhost:8181
```

**Kubernetes:**
```bash
kubectl port-forward svc/keycloak 8081:8081
```

## 🏗️ Project Structure

```
springboot_microservices/
├── api-gateway/                 # API Gateway service
├── product-service/             # Product catalog service
├── order-service/               # Order management service
├── inventory-service/           # Inventory tracking service
├── notification-service/        # Email notification service
├── docker/                      # Docker configuration files
│   ├── grafana/                # Grafana dashboards & datasources
│   ├── keycloak/               # Keycloak realm configuration
│   ├── mysql/                  # MySQL initialization scripts
│   ├── prometheus/             # Prometheus configuration
│   └── tempo/                  # Tempo configuration
├── kbs/                         # Kubernetes manifests
│   ├── kind/                   # Kind cluster configuration
│   └── manifests/
│       ├── infrastructure/     # Infrastructure deployments
│       └── applications/       # Application deployments
├── docker-compose.yml           # Docker Compose configuration
├── pom.xml                      # Parent POM
└── README.md                    # This file
```

## 🔧 Configuration

### Environment Variables

Key configuration properties can be overridden using environment variables:

- `SPRING_PROFILES_ACTIVE`: Active Spring profile (default: dev)
- `MONGODB_URI`: MongoDB connection string
- `MYSQL_URL`: MySQL connection URL
- `KAFKA_BOOTSTRAP_SERVERS`: Kafka broker addresses
- `KEYCLOAK_ISSUER_URI`: Keycloak token issuer URI
- `LOKI_URL`: Loki push endpoint

### Application Ports

| Service | Port |
|---------|------|
| API Gateway | 8089 |
| Product Service | 8085 |
| Order Service | 8083 |
| Inventory Service | 8086 |
| Notification Service | 8087 |
| Keycloak | 8181 |
| Grafana | 3000 |
| Prometheus | 9090 |
| Kafka UI | 8088 |

## 🐛 Troubleshooting

### Common Issues

1. **Services can't connect to infrastructure**
   - Ensure Docker containers are running: `docker-compose ps`
   - Check logs: `docker-compose logs <service-name>`

2. **Authentication failures**
   - Verify Keycloak is running: `curl http://localhost:8181`
   - Check realm configuration in Keycloak admin console

3. **Kafka connection issues**
   - Verify Kafka and Zookeeper are healthy
   - Check Kafka UI: http://localhost:8088

4. **Database connection failures**
   - Ensure MySQL/MongoDB containers are running
   - Verify credentials in application.properties

5. **Kubernetes pods not starting**
   - Check pod logs: `kubectl logs <pod-name>`
   - Verify resource availability: `kubectl describe pod <pod-name>`

## 📈 Future Enhancements

- [ ] Implement inventory update functionality
- [ ] Add GraphQL API support
- [ ] Implement CQRS pattern
- [ ] Add Redis caching layer
- [ ] Implement Saga pattern for distributed transactions
- [ ] Add integration tests with Testcontainers
- [ ] Implement rate limiting
- [ ] Add API versioning
- [ ] Implement blue-green deployment
- [ ] Add service mesh (Istio/Linkerd)

## 📝 License

This project is licensed under the MIT License.

## 👥 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📧 Contact

For questions or support, please open an issue in the repository.

---

**Built with ❤️ using Spring Boot and Cloud Native Technologies**
