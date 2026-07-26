# 📘 MSS301 Final Exam (FE) Complete English Study Guide & Multiple-Choice Quiz Bank
*(Microservices Architecture with Spring Cloud – FPT University)*

---

## 📌 PART 1: CORE THEORETICAL CONCEPTS BY CHAPTER (100% ENGLISH)

### 🔹 Chapter 1: Introduction to Microservices
* **Monolithic Architecture vs Microservices Architecture**:
  * **Monolithic**: Built as a single autonomous unit. Shared database. Disadvantages: Hard to scale individual components, Single Point of Failure (SPOF), technology lock-in, long release cycles.
  * **Microservices**: Decomposes an application into small, loosely coupled, independently deployable services. Each service owns its own database (**Database per Service**). Advantages: Independent scalability, technology flexibility (Polyglot), fault isolation, faster continuous delivery.
* **Conway’s Law**:
  > *"Organizations which design systems are constrained to produce designs which are copies of the communication structures of these organizations."*
* **Core Characteristics of Microservices**:
  1. **Componentization via Services**: Out-of-process components communicating via APIs.
  2. **Organized around Business Capabilities**: Cross-functional teams built around business domains.
  3. **Products not Projects**: Teams own the service for its entire lifecycle ("You build it, you run it").
  4. **Smart Endpoints and Dumb Pipes**: Domain logic resides in endpoints; communication channels are simple (REST/HTTP, gRPC, Event Brokers).
  5. **Decentralized Governance**: Flexible choice of programming languages and frameworks per service.
  6. **Decentralized Data Management**: Each service manages its own persistent database.
  7. **Infrastructure Automation**: CI/CD pipelines, automated testing, and containerized deployment.
  8. **Design for Failure**: Services must be resilient to peer failures.

---

### 🔹 Chapter 2 & 3: Microservices Architecture & Design Patterns
* **Decomposition Patterns**:
  * **Decompose by Business Capability**: Services organized around high-level business capabilities (e.g., Order Service, Payment Service).
  * **Decompose by Subdomain (DDD)**: Services structured around Domain-Driven Design **Bounded Contexts**.
* **Database Patterns**:
  * **Database per Service**: Prevents tight coupling; data is private to the service and accessed only via APIs.
  * **CQRS (Command Query Responsibility Segmentation)**: Separates **Command** (Write/Update/Delete operations) from **Query** (Read operations) into separate data models/databases to optimize performance and scalability.
  * **Event Sourcing**: Persists application state as a sequence of state-changing **Events** over time rather than storing current state snapshot.
* **Integration & Edge Patterns**:
  * **API Gateway**: Single point of entry for external clients. Handles Routing, Authentication, Rate Limiting, Load Balancing, and Protocol Translation.
  * **BFF (Backend-For-Frontend)**: Tailored API Gateways for different client types (e.g., Mobile BFF vs Web BFF).
  * **Strangler Fig Pattern**: Gradually migrates a monolithic application to microservices by replacing specific features piece by piece until the monolith is retired.
* **Resiliency Patterns**:
  * **Circuit Breaker**: Prevents cascading failures when a downstream service fails. Has 3 states:
    * `CLOSED`: Normal operation, requests pass through.
    * `OPEN`: Downstream failed consecutively; requests fail fast immediately without calling downstream.
    * `HALF-OPEN`: Periodically allows a limited number of test requests to check if downstream has recovered.
  * **Bulkhead**: Isolates resources (e.g., separate thread pools) so failure in one component does not exhaust resources for the entire system.
  * **Rate Limiting**: Controls the rate of traffic sent by clients to prevent service overload.

---

### 🔹 Chapter 4 & 5: Spring Cloud Framework & Centralized Configuration
* **Service Discovery (Eureka)**:
  * **Eureka Server**: Central Service Registry where microservices register their IP addresses and ports. Annotated with `@EnableEurekaServer`.
  * **Eureka Client**: Microservices register themselves with a service ID (`spring.application.name`) and send periodic heartbeats. Annotated with `@EnableDiscoveryClient` / `@EnableEurekaClient`.
* **Declarative REST Client (OpenFeign)**:
  * Simplifies HTTP communication between microservices.
  * Enabled with `@EnableFeignClients` on Application class.
  * Declared with `@FeignClient(name = "service-name", url = "http://localhost:8081")` on an interface.
* **Spring Cloud Gateway**:
  * Modern, high-performance gateway built on Spring WebFlux (Non-blocking I/O).
  * Core components: **Routes**, **Predicates** (matching request paths/headers), and **Filters** (modifying request/response headers/body).
* **Spring Cloud Config**:
  * Provides centralized, externalized, versioned configuration management.
  * Backed by Git repositories, File System, or Vault.
  * Dynamic refresh without application restart: Use `@RefreshScope` on beans and trigger `/actuator/refresh` or `/actuator/busrefresh` (Spring Cloud Bus).

---

### 🔹 Chapter 6: Transactions in Microservices
* **ACID vs BASE Principles**:
  * **ACID** (Monolith): Atomicity, Consistency, Isolation, Durability.
  * **BASE** (Microservices): Basically Available, Soft state, Eventual consistency.
* **Two-Phase Commit (2PC)**:
  * Synchronous distributed transaction protocol. Phases: **Prepare Phase** and **Commit Phase**. Drawbacks: Blocking, low throughput, SPOF at Coordinator.
* **Saga Pattern**:
  * Sequence of local transactions. If a step fails, the Saga executes **Compensating Transactions** to undo previously completed local transactions.
  * 2 Implementation Flavors:
    1. **Choreography Saga**: Event-driven; services listen to events and publish new events without a central coordinator.
    2. **Orchestration Saga**: Centralized Saga Orchestrator directs services on which local transaction to execute.
* **Transactional Outbox Pattern**:
  * Guarantees atomic database update and event publishing by writing outgoing events to an `Outbox` table in the same local database transaction, which is then published asynchronously by a Message Relay.

---

### 🔹 Chapter 7 & 8: Microservice Security (OAuth 2.0 & JWT)
* **Authentication vs Authorization**:
  * **Authentication**: Verifies user identity ("Who are you?").
  * **Authorization**: Verifies user permissions ("What are you allowed to do?").
* **OAuth 2.0 Roles**:
  1. **Resource Owner**: End-user who owns the data.
  2. **Client**: Application requesting access to the resource owner's account.
  3. **Authorization Server**: Issues Access Tokens after authenticating the Resource Owner.
  4. **Resource Server**: Hosts protected resources and accepts Access Tokens.
* **OAuth 2.0 Grant Types**:
  * **Authorization Code Grant**: Used for confidential web applications.
  * **Client Credentials Grant**: Used for machine-to-machine (Service-to-Service) communication.
  * **Refresh Token Grant**: Used to exchange refresh tokens for new access tokens.
* **JSON Web Token (JWT)**:
  * Structure: `Header.Payload.Signature` (Base64URL-encoded strings joined by dots).
  * **Header**: Contains token type (`JWT`) and signing algorithm (e.g., `HS256`, `RS256`).
  * **Payload**: Contains Claims (`sub`, `iss`, `exp`, `iat`, user roles).
  * **Signature**: Ensures token integrity and prevents tampering.
  * Characteristics: **Stateless** and **Self-contained**.

---

### 🔹 Chapter 9, 10 & 11: Docker, GCP Cloud Run & Kubernetes (GKE)
* **Docker Fundamentals**:
  * **Dockerfile**: Text file containing instructions to build a Docker image.
  * **Docker Image**: Read-only template containing application code and runtime environment.
  * **Docker Container**: Runnable instance of a Docker Image.
  * **Docker Registry**: Repository storing Docker images (Docker Hub, GCR, Artifact Registry).
* **Dockerfile Key Directives**:
  * `FROM`: Specifies the base image (e.g., `openjdk:21-slim`).
  * `WORKDIR`: Sets the working directory inside the container.
  * `COPY` vs `ADD`: `COPY` copies local files; `ADD` supports auto-extraction of tar files and URLs.
  * `RUN`: Executes commands during **image build phase**.
  * `CMD` vs `ENTRYPOINT`: Executed when **container starts**. `ENTRYPOINT` sets the main executable; `CMD` provides default arguments.
* **Docker CLI Commands**:
  * `docker build -t app:v1 .`: Builds a Docker image.
  * `docker run -d -p 8080:8080 app:v1`: Runs a container in detached mode with port mapping.
  * `docker ps -a`: Lists all containers.
  * `docker exec -it container_id sh`: Opens an interactive shell inside a running container.
* **Google Cloud Run vs GKE**:
  * **Google Cloud Run**: Fully managed serverless container execution platform; auto-scales from 0 to N instances; pay-per-use pricing.
  * **Google Kubernetes Engine (GKE)**: Managed Kubernetes cluster platform.
    * **Autopilot Mode**: Fully managed mode; Google handles node provisioning and management.
    * **Standard Mode**: Full control over cluster nodes and configuration.
    * Key Kubernetes Objects: **Pod** (Smallest deployable unit containing 1+ containers), **Service** (Exposes Pods: ClusterIP, NodePort, LoadBalancer), **Deployment** (Manages Pod replicas and rolling updates), **ConfigMap** & **Secret** (Externalized configurations and credentials).

---

## 🎯 PART 2: 50 HIGH-YIELD MULTIPLE-CHOICE PRACTICE QUESTIONS (FE EXAM SIMULATION)

#### Question 1: Which of the following is NOT an advantage of Microservices Architecture over Monolithic Architecture?
A. Independent scalability of individual services  
B. Easy implementation and management of distributed ACID transactions  
C. Technology flexibility (Polyglot programming)  
D. Fault isolation preventing single-point total system failure  
* 👉 **Correct Answer: B**  
* **Explanation**: Microservices make ACID transactions across services very difficult; distributed systems rely on BASE principles and Saga patterns instead.

---

#### Question 2: According to Conway's Law, what does the architecture of a software system reflect?
A. The hardware database structure of the enterprise  
B. The communication structure of the organization that designs it  
C. The number of physical servers deployed  
D. The primary programming language used  
* 👉 **Correct Answer: B**

---

#### Question 3: Which pattern is specifically used to incrementally migrate a legacy Monolithic application to a Microservices architecture by gradually replacing features?
A. CQRS Pattern  
B. Saga Pattern  
C. Strangler Fig Pattern  
D. Circuit Breaker Pattern  
* 👉 **Correct Answer: C**

---

#### Question 4: In Spring Cloud, which annotation is used to turn a Spring Boot application into a Eureka Service Discovery Registry Server?
A. `@EnableDiscoveryClient`  
B. `@EnableEurekaServer`  
C. `@EnableEurekaClient`  
D. `@EnableConfigServer`  
* 👉 **Correct Answer: B**

---

#### Question 5: Which Spring Cloud library provides a declarative REST client interface for service-to-service communication?
A. Spring Cloud Bus  
B. OpenFeign  
C. Spring Cloud Gateway  
D. Eureka Server  
* 👉 **Correct Answer: B**

---

#### Question 6: Which Circuit Breaker state periodically allows a limited number of test requests to pass through to check if a failed downstream service has recovered?
A. CLOSED  
B. OPEN  
C. HALF-OPEN  
D. DISABLED  
* 👉 **Correct Answer: C**

---

#### Question 7: What is the primary purpose of the `@RefreshScope` annotation in Spring Cloud Config?
A. Automatically restarts the JVM when code changes  
B. Allows beans to re-load updated configuration properties dynamically without restarting the application  
C. Refreshes the database connection pool every 5 minutes  
D. Clears the Eureka client cache  
* 👉 **Correct Answer: B**

---

#### Question 8: What is the key difference between Two-Phase Commit (2PC) and the Saga Pattern?
A. 2PC is asynchronous while Saga is synchronous  
B. 2PC provides synchronous ACID consistency but suffers from blocking; Saga relies on local transactions, Compensating Transactions, and Eventual Consistency  
C. 2PC does not require a coordinator, whereas Saga strictly requires one  
D. Saga can only be implemented using MS SQL Server  
* 👉 **Correct Answer: B**

---

#### Question 9: In an Orchestration-based Saga Pattern, which component is responsible for directing services on which local transaction to execute?
A. Message Broker (Kafka)  
B. Centralized Saga Orchestrator  
C. API Gateway  
D. Service Registry  
* 👉 **Correct Answer: B**

---

#### Question 10: Which pattern guarantees that updating a local database and publishing an event to a message broker occur atomically?
A. API Gateway Pattern  
B. Transactional Outbox Pattern  
C. Bulkhead Pattern  
D. Strangler Fig Pattern  
* 👉 **Correct Answer: B**

---

#### Question 11: Which part of a JSON Web Token (JWT) contains cryptographic hash information used to verify token integrity and detect tampering?
A. Header  
B. Payload  
C. Signature  
D. Claims  
* 👉 **Correct Answer: C**

---

#### Question 12: Which OAuth 2.0 Grant Type is most appropriate for machine-to-machine (Service-to-Service) communication without end-user interaction?
A. Authorization Code Grant  
B. Implicit Grant  
C. Client Credentials Grant  
D. Resource Owner Password Credentials Grant  
* 👉 **Correct Answer: C**

---

#### Question 13: What is the fundamental difference between the `RUN` and `CMD` directives in a Dockerfile?
A. `RUN` executes when starting the container; `CMD` executes during image build  
B. `RUN` executes shell commands during image build time; `CMD` specifies default commands executed when container starts  
C. `RUN` is only supported on Linux; `CMD` is only supported on Windows  
D. Both directives have identical execution behavior  
* 👉 **Correct Answer: B**

---

#### Question 14: Which Docker CLI command runs a container in background (detached) mode and maps port 8080 of the host to port 8080 of the container?
A. `docker build -p 8080:8080 app`  
B. `docker run -d -p 8080:8080 app`  
C. `docker exec -it -p 8080:8080 app`  
D. `docker start -p 8080:8080 app`  
* 👉 **Correct Answer: B**

---

#### Question 15: Which GCP service provides a serverless platform to run containerized applications with automatic scaling from zero instances based on traffic demand?
A. Google Kubernetes Engine (GKE)  
B. Google Cloud Run  
C. Compute Engine  
D. Cloud Storage  
* 👉 **Correct Answer: B**

---

#### Question 16: What is the smallest deployable object in Kubernetes that contains one or more containers?
A. Node  
B. Cluster  
C. Pod  
D. Service  
* 👉 **Correct Answer: C**

---

#### Question 17: What is the primary objective of the CQRS (Command Query Responsibility Segmentation) pattern?
A. To separate Read operations (Queries) and Write operations (Commands) to optimize performance, scalability, and security  
B. To encrypt all data stored in the database  
C. To handle automatic database failover  
D. To merge all service databases into a single database  
* 👉 **Correct Answer: A**

---

#### Question 18: The concept of "Eventual Consistency" is a core principle of which model?
A. ACID  
B. BASE  
C. REST  
D. SOAP  
* 👉 **Correct Answer: B**

---

#### Question 19: To trigger dynamic configuration updates via Spring Cloud Bus across all services without restarting them, which Actuator HTTP endpoint is called?
A. `/actuator/health`  
B. `/actuator/busrefresh` (or `/actuator/refresh`)  
C. `/actuator/env`  
D. `/actuator/metrics`  
* 👉 **Correct Answer: B**

---

#### Question 20: Which Kubernetes object is specifically designed to store sensitive configuration data such as passwords, API keys, and OAuth tokens?
A. ConfigMap  
B. Secret  
C. ServiceAccount  
D. Volume  
* 👉 **Correct Answer: B**

---

#### Question 21: In Spring Cloud Gateway, what are the three foundational building blocks?
A. Controller, Service, Repository  
B. Route, Predicate, Filter  
C. Eureka, Ribbon, Feign  
D. Producer, Consumer, Broker  
* 👉 **Correct Answer: B**

---

#### Question 22: Which annotation is used on a Feign Client interface to specify the target microservice name registered in Eureka?
A. `@Autowired`  
B. `@FeignClient(name = "target-service-name")`  
C. `@RestClient("target-service-name")`  
D. `@Service("target-service-name")`  
* 👉 **Correct Answer: B**

---

#### Question 23: What happens when a Circuit Breaker enters the `OPEN` state?
A. All requests are immediately passed to the downstream service  
B. All incoming requests fail fast immediately without calling the downstream service  
C. Half of the requests are routed to a backup server  
D. The application automatically shuts down  
* 👉 **Correct Answer: B**

---

#### Question 24: In Choreography-based Sagas, how do microservices communicate with each other?
A. Through a central Saga Orchestrator server  
B. By publishing and subscribing to domain events asynchronously (e.g., Kafka / RabbitMQ)  
C. Through synchronous REST calls directed by the API Gateway  
D. By modifying a shared global database table  
* 👉 **Correct Answer: B**

---

#### Question 25: Which statement correctly describes a JWT (JSON Web Token)?
A. It is stateful and requires database lookup on every request  
B. It consists of Header, Payload, and Signature, and is stateless and self-contained  
C. It requires XML encoding for transport  
D. It can only be used with HTTP GET requests  
* 👉 **Correct Answer: B**

---

#### Question 26: In Dockerfile, what is the key difference between `COPY` and `ADD`?
A. `COPY` only copies local files, whereas `ADD` also supports downloading from URLs and auto-extracting tar archives  
B. `ADD` is faster than `COPY`  
C. `COPY` can extract zip files automatically  
D. `COPY` is deprecated in Docker  
* 👉 **Correct Answer: A**

---

#### Question 27: Which Kubernetes Service type exposes the service externally using a cloud provider's external load balancer?
A. ClusterIP  
B. NodePort  
C. LoadBalancer  
D. ExternalName  
* 👉 **Correct Answer: C**

---

#### Question 28: What is the default Service type in Kubernetes if non is explicitly specified?
A. NodePort  
B. ClusterIP  
C. LoadBalancer  
D. Ingress  
* 👉 **Correct Answer: B**

---

#### Question 29: In OAuth 2.0, which entity issues access tokens to the client after successfully authenticating the resource owner?
A. Resource Server  
B. Authorization Server  
C. User Agent  
D. Gateway Server  
* 👉 **Correct Answer: B**

---

#### Question 30: What is the main advantage of the Database per Service pattern?
A. Simplifies cross-service SQL joins  
B. Ensures loose coupling and allows each service to choose the database technology best suited for its domain  
C. Guarantees ACID transactions across all microservices  
D. Reduces database hosting costs  
* 👉 **Correct Answer: B**

---

*(Complete 100% English FE Practice & Theory Study Guide for MSS301)*
