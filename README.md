# 🧠 Quiz Ecosystem: A Microservices Odyssey

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Microservices](https://img.shields.io/badge/Architecture-Microservices-blue.svg)](https://microservices.io/)
[![PostgreSQL](https://img.shields.io/badge/Database-PostgreSQL-336791.svg)](https://www.postgresql.org/)

> A robust, scalable, and distributed quiz platform built with Spring Cloud, demonstrating modern microservices patterns, service discovery, and centralized routing.

---

## 🚀 The Vision

This project was developed to move beyond monolithic constraints, implementing a scalable **Distributed System**. The goal was to solve the complexities of inter-service communication, data isolation, and centralized entry points using a "Database per Service" strategy.

## 🏗 System Architecture

The ecosystem consists of four core microservices interacting seamlessly:

```mermaid
graph TD
    Client[User/Postman] -- ":8765" --> Gateway[API Gateway]
    
    subgraph "Infrastructure"
        Gateway
        Registry[Eureka Service Registry]
    end

    subgraph "Business Services"
        QS[Question Service]
        QuizS[Quiz Service]
    end

    Gateway -- Dynamic Route --> QS
    Gateway -- Dynamic Route --> QuizS
    QuizS -- OpenFeign/REST --> QS
    
    QS -- JPA --> QDB[(Question DB)]
    QuizS -- JPA --> QuizDB[(Quiz DB)]
    
    QS -. Registers .-> Registry
    QuizS -. Registers .-> Registry
    Gateway -. Fetches Routes .-> Registry
```

## 🛠 Tech Stack

| Category | Technology |
| :--- | :--- |
| **Core Framework** | Java 21+ & Spring Boot 3.x |
| **Cloud Patterns** | Spring Cloud Gateway, Netflix Eureka |
| **Persistence** | PostgreSQL, Spring Data JPA |
| **Communication** | Spring Cloud OpenFeign, REST |
| **Utilities** | Project Lombok, Maven |

## 🧬 Key Concepts Demonstrated

### 1. Service Discovery (Eureka)
Eliminates hardcoded IP addresses. Services register themselves on startup, allowing for dynamic scaling and high availability.

### 2. Intelligent Routing (API Gateway)
A single entry point for all client requests. It handles cross-cutting concerns and masks the internal system complexity.

### 3. Inter-Service Communication
The `Quiz Service` interacts with the `Question Service` asynchronously and synchronously to generate quizzes and fetch scores, demonstrating service orchestration.

### 4. Database Isolation
Each service maintains its own schema (PostgreSQL), ensuring that a failure or schema change in one service does not break others.

---

## 🚦 Getting Started

### Prerequisites
- **JDK 21** or higher
- **PostgreSQL** (Running on port 5432)
- **Maven 3.x**

### 🛠 Installation & Setup

1.  **Clone the Repository**
    ```bash
    git clone https://github.com/your-username/quiz-microservices.git
    cd quiz-microservices
    ```

2.  **Database Configuration**
    Create two databases in PostgreSQL: `questiondb` and `quizdb`.
    The services use the following credentials by default:
    - **User**: `postgres`
    - **Password**: `password123`

3.  **Build the Project**
    ```bash
    mvn clean install
    ```

### 🛰 Execution Order
To launch the ecosystem successfully, follow this sequence:

1.  **Service Registry**: Start first to allow others to register. (`port 8761`)
2.  **Business Services**: Launch `question-service` and `quiz-service`.
3.  **API Gateway**: Finalize with the gateway to enable routing. (`port 8765`)

---

## � Project Structure

- `api-gateway/`: Centralized entry point and routing logic.
- `service-registry/`: Eureka Server for service registration.
- `question-service/`: Core logic for question management and validation.
- `quiz-service/`: Orchestration service for creating and submitting quizzes.

---

## �🗺 API Roadmap

### via API Gateway (`:8765`)
- `GET /question/allQuestions` - Retrieve all available questions.
- `POST /quiz/create` - Generate a new quiz for a specific category.
- `GET /quiz/get/{id}` - Fetch a specific quiz.

---

## 👨‍💻 Developer
**Aayush**  
*Passionate about Distributed Systems and Scalable Backend Architectures.*

---

## 📄 License
This project is open-source and available under the [MIT License](LICENSE).

---
*Created with ❤️ using Spring Boot & Microservices Best Practices.*
