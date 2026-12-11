# 🛒 Supermarket Microservices

<p align="left">
  <img src="https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 25" />
  <img src="https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot 4.2.0" />
  <img src="https://img.shields.io/badge/Spring_Cloud-2026.0.0-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Cloud 2026.0.0" />
  <img src="https://img.shields.io/badge/Maven-Monorepo-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven Monorepo" />
  <img src="https://img.shields.io/badge/Resilience4j-Circuit_Breaker-FF6F00?style=for-the-badge" alt="Resilience4j" />
</p>

A Spring Boot & Spring Cloud microservices monorepo built for **IJSE — Advanced API & Microservices Development (HDSE 75 / 76)** under [`ijse-ad2-hdse-75-76`](https://github.com/ijse-ad2-hdse-75-76).

---

## 🏗️ Architecture Overview

This system implements a **Compound (Hybrid) Architecture** across two levels of granularity:

- 🌐 **Macro Level (System-Wide) — Microservice Architecture:** Decomposes the platform into 5 independently deployable infrastructure and domain services communicating over HTTP with centralized YAML configuration, Netflix Eureka service discovery, and a reactive API Gateway perimeter.
- 🧱 **Micro Level (Per Service) — Layered Architecture:** Structures domain services internally into distinct technical packages (`controller` → `service` → `client` / `dto`).

### 🔄 Request & Service Interaction Flow

```mermaid
flowchart LR
    Client([🌐 Client]) -->|HTTP :8080| GW[🚪 API Gateway :8080]
    GW -->|lb://order-service| OS[📦 Order Service :8081]
    GW -->|lb://inventory-service| IS[📊 Inventory Service :8082]
    OS -->|OpenFeign InventoryClient + Resilience4j| IS
    GW -.->|Service Lookup| EU[🧭 Discovery Server :8761]
    OS -.->|Register / Lookup| EU
    IS -.->|Register / Lookup| EU
    CS[⚙️ Config Server :8888] -.->|Pull Native YAML Configs| GW & EU & OS & IS
```

---

## 🛠️ Tech Stack

| Category | Technology | Version / Details |
| :--- | :--- | :--- |
| ☕ **Language** | Java | `JDK 25` |
| 🌱 **Core Framework** | Spring Boot | `4.2.0` (`spring-boot-starter-webmvc` & `webflux`) |
| ☁️ **Cloud Suite** | Spring Cloud | `2026.0.0` |
| ⚙️ **Configuration** | Spring Cloud Config Server | Centralized `native` profile (`classpath:/configurations`) |
| 🧭 **Service Discovery** | Netflix Eureka | Server & Client (`prefer-ip-address: true`) |
| 🚪 **API Gateway** | Spring Cloud Gateway Server | Reactive WebFlux Routing (`lb://`) |
| 🔗 **Inter-Service HTTP** | Spring Cloud OpenFeign | Declarative REST client (`InventoryClient`) |
| 🛡️ **Fault Tolerance** | Resilience4j | Circuit Breaker integration on `order-service` |
| 📦 **Build Tool** | Apache Maven | Multi-module monorepo (`./mvnw` wrapper included) |

---

## 🧩 Services & Modules Breakdown

| Icon | Module | Package | Port | Role & Key Components |
| :---: | :--- | :--- | :---: | :--- |
| ⚙️ | **`config-server`** | `lk.ijse.configserver` | `8888` | Serves centralized configs (`application.yaml`, `api-gateway.yaml`, `discovery-server.yaml`, `order-service.yaml`, `inventory-service.yaml`). |
| 🧭 | **`discovery-server`** | `lk.ijse.discoveryserver` | `8761` | Netflix Eureka service registry and live health dashboard. |
| 🚪 | **`api-gateway`** | `lk.ijse.apigateway` | `8080` | Reactive edge router forwarding external traffic to internal services. |
| 📦 | **`order-service`** | `lk.ijse.orderservice` | `8081` | Contains `OrderController`, `OrderService`, `InventoryClient` (OpenFeign), and `StockResponse` DTO. |
| 📊 | **`inventory-service`** | `lk.ijse.inventoryservice` | `8082` | Contains `InventoryController` and `StockResponse` DTO for stock lookup endpoints. |

---

## 📂 Actual Project Structure

```text
supermarket-microservices/
├── ⚙️ config-server/                          # Centralized Config Server (:8888)
│   └── src/main/
│       ├── java/lk/ijse/configserver/
│       │   └── ConfigServerApplication.java
│       └── resources/
│           ├── application.yaml
│           └── configurations/
│               ├── application.yaml           # Shared properties across all services
│               ├── api-gateway.yaml           # Gateway routes & filters
│               ├── discovery-server.yaml      # Eureka server properties
│               ├── inventory-service.yaml     # Inventory service properties
│               └── order-service.yaml         # Order service properties
│
├── 🧭 discovery-server/                       # Eureka Discovery Server (:8761)
│   └── src/main/
│       ├── java/lk/ijse/discoveryserver/
│       │   └── DiscoveryServerApplication.java
│       └── resources/application.yaml
│
├── 🚪 api-gateway/                            # Spring Cloud Gateway (:8080)
│   └── src/main/
│       ├── java/lk/ijse/apigateway/
│       │   └── ApiGatewayApplication.java
│       └── resources/application.yaml
│
├── 📦 order-service/                          # Order Microservice (:8081)
│   └── src/main/
│       ├── java/lk/ijse/orderservice/
│       │   ├── OrderServiceApplication.java
│       │   ├── client/InventoryClient.java    # OpenFeign client calling inventory-service
│       │   ├── controller/OrderController.java
│       │   ├── dto/StockResponse.java
│       │   └── service/OrderService.java
│       └── resources/application.yaml
│
└── 📊 inventory-service/                      # Inventory Microservice (:8082)
    └── src/main/
        ├── java/lk/ijse/inventoryservice/
        │   ├── InventoryServiceApplication.java
        │   ├── controller/InventoryController.java
        │   ├── dto/StockResponse.java
        │   └── service/                       # (Optional) Business logic layer
        └── resources/application.yaml
```

---

## 🚀 Getting Started

### 📋 Prerequisites

- ☕ **JDK 25** installed and configured on `PATH`
- 📦 **Maven 3.9+** (or use the included `./mvnw` / `mvnw.cmd` wrapper inside each module)

### ▶️ Recommended Startup Order

Start the services in sequence so configuration and Eureka registration are ready before routing traffic:

1. **1️⃣ Config Server** (`http://localhost:8888`) — Must start first so downstream services can fetch their YAML configurations.
2. **2️⃣ Discovery Server** (`http://localhost:8761`) — Starts the Netflix Eureka registry dashboard.
3. **3️⃣ Inventory Service** (`http://localhost:8082`) & **Order Service** (`http://localhost:8081`) — Register with Eureka and enable Feign + Resilience4j communication.
4. **4️⃣ API Gateway** (`http://localhost:8080`) — Starts the public entry point and resolves `lb://` routes.

---

## 🌐 API Endpoints

| Method | Gateway URL | Downstream Flow | Description |
| :---: | :--- | :--- | :--- |
| `GET` | `http://localhost:8080/api/orders` | `Gateway` → `order-service` | Order service base endpoint |
| `GET` | `http://localhost:8080/api/orders/stock` | `Gateway` → `order-service` → `InventoryClient` → `inventory-service` | Checks stock via OpenFeign (`StockResponse`) |
| `GET` | `http://localhost:8080/api/inventory` | `Gateway` → `inventory-service` | Inventory service base endpoint |
| `GET` | `http://localhost:8080/api/inventory/stock` | `Gateway` → `inventory-service` | Direct stock check through API Gateway |

---

## 🧹 Monorepo Git Hygiene Notes

Before pushing this monorepo to GitHub, ensure:
- Nested `.git` folders inside individual service directories are removed so Git tracks them as standard folders instead of unclickable submodules.
- Build outputs (`*/target/`) and IDE metadata (`*/.idea/`) are excluded via a root `.gitignore` file.