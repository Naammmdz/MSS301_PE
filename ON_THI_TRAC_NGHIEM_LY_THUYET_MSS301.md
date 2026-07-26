# 📚 TỔNG HỢP LÝ THUYẾT & BỘ CÂU HỎI TRẮC NGHIỆM THI FE/QUIZ MÔN MSS301
*(Microservices với Spring Cloud - FPT University)*

---

## 📌 PHẦN 1: TỔNG HỢP KIẾN THỨC TRỌNG TÂM THEO 11 CHƯƠNG

### 🔹 Chapter 1: Introduction to Microservices
* **Monolithic vs Microservices**:
  * *Monolithic*: Đóng gói toàn bộ ứng dụng thành 1 unit duy nhất (single deployment unit), dùng chung 1 CSDL (shared database). Nhược điểm: Khó scale độc lập, dễ sụp đổ toàn bộ hệ thống (Single Point of Failure), phụ thuộc công nghệ.
  * *Microservices*: Chia ứng dụng thành nhiều dịch vụ nhỏ, độc lập (independently deployable), mỗi dịch vụ có CSDL riêng (Database per Service). Ưu điểm: Scale linh hoạt (Scalability), công nghệ đa dạng (Polyglot), cô lập lỗi (Fault Isolation).
* **Định luật Conway (Conway's Law)**: "Tổ chức thiết kế hệ thống nào thì kiến trúc hệ thống sẽ mô phỏng lại cấu trúc truyền thông của tổ chức đó".
* **Đặc trưng chính của Microservices**:
  * Thành phần hóa qua Service (Componentization via Services).
  * Tổ chức theo năng lực kinh doanh (Organized around Business Capabilities).
  * Sản phẩm chứ không phải Dự án (Products, not Projects).
  * Endpoint thông minh và Đường ống thô sơ (Smart endpoints and dumb pipes).
  * Quản trị phân tán (Decentralized Governance) & Quản lý dữ liệu phân tán (Decentralized Data Management).
  * Thiết kế cho sự thất bại (Design for Failure).

---

### 🔹 Chapter 2 & 3: Microservices Architecture & Design Patterns
* **Phân rã (Decomposition Patterns)**:
  * *Decompose by Business Capability*: Phân rã theo chức năng nghiệp vụ (vd: Order, Payment, Inventory).
  * *Decompose by Subdomain (DDD)*: Phân rã theo Domain-Driven Design (Bounded Context).
* **Quản lý dữ liệu (Database Patterns)**:
  * *Database per Service*: Mỗi service sở hữu DB riêng, đảm bảo đống gói dữ liệu và Loose Coupling.
  * *CQRS (Command Query Responsibility Segmentation)*: Tách biệt thao tác Ghi (`Command`: Insert/Update/Delete) và Đọc (`Query`: Read/Select) ra 2 model/database riêng biệt để tối ưu hiệu năng.
  * *Event Sourcing*: Lưu lại trạng thái ứng dụng dưới dạng chuỗi các Sự kiện (Events) theo thứ tự thời gian, thay vì chỉ lưu trạng thái hiện tại.
* **Tích hợp & Cổng (Integration & Edge Patterns)**:
  * *API Gateway*: Điểm đầu vào duy nhất (Single Entry Point) cho tất cả client. Đảm nhận: Routing, Authentication, Rate Limiting, Load Balancing, Protocol Translation.
  * *BFF (Backend-for-Frontend)*: Tạo API Gateway riêng cho từng loại Client (Web BFF, Mobile BFF).
  * *Strangler Fig Pattern*: Chiến lược chuyển đổi từ Monolith sang Microservices dần dần bằng cách cắt từng tính năng nhỏ ra microservice cho đến khi thay thế hoàn toàn Monolith.
* **Khả năng chịu lỗi (Resiliency Patterns)**:
  * *Circuit Breaker*: Bán dẫn ngắt mạch khi service đích bị lỗi/down để tránh nghẽn dây chuyền (Cascading Failure). 3 trạng thái: `CLOSED` (bình thường), `OPEN` (ngắt mạch, ngắt request ngay), `HALF-OPEN` (thử nghiệm gửi vài request để kiểm tra hồi phục).
  * *Bulkhead Pattern*: Cô lập tài nguyên (như thread pool) để khi 1 service lỗi không làm kiệt sức tài nguyên của toàn hệ thống.
  * *Rate Limiting*: Giới hạn số lượng request client có thể gửi trong một khoảng thời gian.

---

### 🔹 Chapter 4 & 5: Spring Cloud & Centralized Configuration
* **Spring Cloud Eureka**:
  * *Eureka Server*: Service Registry trung tâm nơi các microservice đăng ký (Register) địa chỉ IP/Port. `@EnableEurekaServer`.
  * *Eureka Client*: Các microservices đăng ký tên (`spring.application.name`) và gửi nhịp tim (Heartbeat) định kỳ tới Server. `@EnableDiscoveryClient` hoặc `@EnableEurekaClient`.
* **OpenFeign**:
  * Thư viện REST Client khai báo (Declarative REST Client).
  * `@EnableFeignClients` trên class Application.
  * `@FeignClient(name = "service-name", url = "http://localhost:8081")` trên Interface.
* **Spring Cloud Gateway**:
  * Thay thế cho Zuul (đã deprecated). Hoạt động dựa trên Spring WebFlux (Non-blocking).
  * 3 khái niệm cốt lõi: **Route** (Đường đi), **Predicate** (Điều kiện khớp path/header), **Filter** (Xử lý request/response trước/sau khi routing).
* **Spring Cloud Config**:
  * Quản lý cấu hình tập trung (Centralized & Versioned Configuration).
  * Backend lưu trữ: Git Repository, Native File System, Vault.
  * Refresh cấu hình không cần restart service: Dùng annotation `@RefreshScope` trên Bean và trigger endpoint `/actuator/refresh` hoặc qua Spring Cloud Bus (`/actuator/busrefreshed`).

---

### 🔹 Chapter 6: Transactions in Microservices
* **ACID vs BASE**:
  * *ACID* (Monolith): Atomicity, Consistency, Isolation, Durability.
  * *BASE* (Microservices): Basically Available, Soft state, Eventual consistency (Tối ưu tính khả dụng và nhất quán cuối cùng).
* **2PC (Two-Phase Commit)**:
  * Giao dịch phân tán kiểu đồng bộ (Synchronous). Gồm 2 pha: Prepare Phase và Commit Phase. Nhược điểm: Blocking, hiệu năng thấp, Single Point of Failure tại Coordinator.
* **Saga Pattern**:
  * Chuỗi các giao dịch cục bộ (Local Transactions). Nếu một step thất bại, Saga sẽ thực thi các **Compensating Transactions** (Giao dịch bù trừ) để hoàn tác các bước trước đó.
  * 2 loại Saga:
    1. *Choreography Saga*: Các service trao đổi Event với nhau (Event-Driven) không có bộ điều phối trung tâm.
    2. *Orchestration Saga*: Có 1 bộ điều phối trung tâm (Saga Orchestrator) ra lệnh cho từng service thực thi transaction.
* **Transactional Outbox Pattern**:
  * Đảm bảo việc cập nhật Database và bắn Event vào Message Broker (Kafka/RabbitMQ) diễn ra nguyên tố (Atomic) bằng cách ghi Event vào bảng `Outbox` chung DB giao dịch, sau đó Message Relay sẽ đọc từ bảng Outbox gửi đi.

---

### 🔹 Chapter 7 & 8: Microservice Security (OAuth 2.0 & JWT)
* **Authentication vs Authorization**:
  * *Authentication (Xác thực)*: Xác minh Dấu hiệu danh tính ("Bạn là ai?").
  * *Authorization (Phân quyền)*: Xác minh Quyền hạn ("Bạn được phép làm gì?").
* **OAuth 2.0 Framework**:
  * 4 vai trò chính:
    1. *Resource Owner*: Người dùng (User).
    2. *Client*: Ứng dụng muốn truy cập dữ liệu người dùng.
    3. *Authorization Server*: Server phát hành Token sau khi xác thực User.
    4. *Resource Server*: Server chứa API/Tài nguyên được bảo vệ.
  * *Grant Types*: Authorization Code (cho Web app bảo mật), Client Credentials (cho giao tiếp Service-to-Service), Refresh Token. (Implicit và Password Grant đã bị Deprecated).
* **JWT (JSON Web Token)**:
  * Gồm 3 phần phân cách bởi dấu chấm `.`: `Header.Payload.Signature`.
  * *Header*: Chứa loại token (`JWT`) và thuật toán ký (vd: `HS256`, `RS256`).
  * *Payload*: Chứa các Claims (thông tin User và metadata như `sub`, `iss`, `exp`, `iat`).
  * *Signature*: Mã băm bảo mật giúp chống giả mạo Token.
  * *Đặc điểm*: Stateless, Self-contained (chứa sẵn thông tin không cần vấn tin CSDL mỗi lần request).

---

### 🔹 Chapter 9, 10 & 11: Docker, GCP Cloud Run & Kubernetes (GKE)
* **Docker Core Concepts**:
  * *Dockerfile*: File kịch bản chứa các câu lệnh để đóng gói ứng dụng.
  * *Docker Image*: Bản đóng gói tĩnh (Read-only template).
  * *Docker Container*: Thể hiện đang chạy (Running Instance) của Docker Image.
  * *Docker Registry*: Nơi lưu trữ và chia sẻ Image (Docker Hub, Google Container Registry - GCR, Artifact Registry).
* **Các lệnh Dockerfile quan trọng**:
  * `FROM`: Định nghĩa Image nền (Base Image, vd: `openjdk:21-slim`).
  * `WORKDIR`: Thiết lập thư mục làm việc bên trong Container.
  * `COPY` / `ADD`: Copy file từ máy host vào Container (`COPY` an toàn hơn, `ADD` hỗ trợ giải nén tar và URL).
  * `RUN`: Chạy lệnh trong quá trình **build image**.
  * `CMD` vs `ENTRYPOINT`: Lệnh chạy khi **container bắt đầu khởi chạy** (`ENTRYPOINT` định nghĩa lệnh cố định, `CMD` chứa tham số mặc định).
* **Các lệnh Docker CLI thường gặp**:
  * `docker build -t app-name:v1 .`: Build Docker Image.
  * `docker run -d -p 8080:8080 --name my-app app-name:v1`: Chạy Container (chế độ Detached, map port Host:Container).
  * `docker ps -a`: Liệt kê tất cả Container.
  * `docker exec -it container_id sh`: Truy cập vào bên trong Container đang chạy.
* **GCP Cloud Run vs GKE**:
  * *Google Cloud Run*: Nền tảng Serverless hoàn toàn tự động scale từ 0 đến N instance, tính tiền theo số lượng request sử dụng.
  * *Google Kubernetes Engine (GKE)*: Hệ thống quản lý và điều phối Container (Container Orchestration) chuyên nghiệp.
    * *Autopilot Mode*: Google tự quản lý Node, Scale và bảo trì.
    * *Standard Mode*: Tự cấu hình Node và Cluster.
    * Key Objects: **Pod** (Đơn vị nhỏ nhất chứa 1 hoặc nhiều container), **Service** (Expose Pods ra mạng: ClusterIP, NodePort, LoadBalancer), **Deployment** (Quản lý Pods & ReplicaSets), **ConfigMap** / **Secret** (Lưu cấu hình và thông tin bảo mật).

---

## 🎯 PHẦN 2: BỘ 50 CÂU HỎI TRẮC NGHIỆM ĐIỂN HÌNH (CÓ ĐÁP ÁN & GIẢI THÍCH)

#### Câu 1: Đặc điểm nào sau đây KHÔNG PHẢI là ưu điểm của kiến trúc Microservices so with Monolithic?
A. Scale độc lập từng dịch vụ  
B. Dễ dàng triển khai và quản lý giao dịch ACID phân tán  
C. Cho phép áp dụng đa dạng ngôn ngữ lập trình (Polyglot)  
D. Cô lập lỗi, tránh sự cố sụp đổ toàn bộ hệ thống  
* 👉 **Đáp án đúng: B**  
* **Giải thích**: Quản lý giao dịch ACID trong Microservices rất phức tạp (phải dùng BASE/Saga pattern chứ không dễ như Monolith).

---

#### Câu 2: Theo Conway's Law, cấu trúc kiến trúc của một hệ thống phần mềm sẽ phản ánh yếu tố nào?
A. Cấu trúc cơ sở dữ liệu của doanh nghiệp  
B. Cấu trúc kênh truyền thông/giao tiếp của tổ chức thiết kế hệ thống đó  
C. Số lượng máy chủ phần cứng  
D. Ngôn ngữ lập trình được sử dụng  
* 👉 **Đáp án đúng: B**

---

#### Câu 3: Pattern nào được sử dụng để chuyển đổi dần dần một hệ thống Monolith sang Microservices bằng cách thay thế từng tính năng một?
A. CQRS Pattern  
B. Saga Pattern  
C. Strangler Fig Pattern  
D. Circuit Breaker Pattern  
* 👉 **Đáp án đúng: C**

---

#### Câu 4: Trong Spring Cloud, annotation nào được dùng để biến một Spring Boot App thành Eureka Discovery Server?
A. `@EnableDiscoveryClient`  
B. `@EnableEurekaServer`  
C. `@EnableEurekaClient`  
D. `@EnableConfigServer`  
* 👉 **Đáp án đúng: B**

---

#### Câu 5: Khi một microservice cần gọi API sang một microservice khác một cách khai báo (Declarative REST Client), thư viện nào trong Spring Cloud thường được sử dụng?
A. Spring Cloud Bus  
B. OpenFeign  
C. Spring Cloud Gateway  
D. Eureka Server  
* 👉 **Đáp án đúng: B**

---

#### Câu 6: Trạng thái nào của Circuit Breaker cho phép gửi thử nghiệm một vài request để kiểm tra xem service bị lỗi đã phục hồi hay chưa?
A. CLOSED  
B. OPEN  
C. HALF-OPEN  
D. DISABLED  
* 👉 **Đáp án đúng: C**

---

#### Câu 7: Annotation `@RefreshScope` trong Spring Cloud Config có tác dụng gì?
A. Tự động khởi động lại Server khi có file thay đổi  
B. Cho phép reload các giá trị cấu hình mà không cần restart lại ứng dụng  
C. Làm mới kết nối Database sau mỗi 5 phút  
D. Xóa cache của Eureka Client  
* 👉 **Đáp án đúng: B**

---

#### Câu 8: Điểm khác biệt cốt lõi giữa 2-Phase Commit (2PC) và Saga Pattern là gì?
A. 2PC là bất đồng bộ, Saga là đồng bộ  
B. 2PC đảm bảo tính nhất quán ACID đồng bộ nhưng dễ gây blocking; Saga dựa trên giao dịch bù trừ (Compensating Transaction) và Eventual Consistency  
C. 2PC không cần Coordinator, Saga bắt buộc phải có Coordinator  
D. Saga chỉ áp dụng cho CSDL SQL Server  
* 👉 **Đáp án đúng: B**

---

#### Câu 9: Trong Saga Pattern loại Orchestration, thành phần nào chịu trách nhiệm điều phối và ra lệnh cho các service thực hiện transaction?
A. Event Broker (Kafka)  
B. Centralized Saga Orchestrator  
C. API Gateway  
D. Service Registry  
* 👉 **Đáp án đúng: B**

---

#### Câu 10: Pattern nào giải quyết vấn đề đảm bảo việc ghi dữ liệu vào CSDL và xuất bản Event vào Message Queue diễn ra nguyên tố (Atomic)?
A. API Gateway Pattern  
B. Transactional Outbox Pattern  
C. Bulkhead Pattern  
D. Strangler Fig Pattern  
* 👉 **Đáp án đúng: B**

---

#### Câu 11: Thành phần nào trong Token JWT chứa thông tin băm bảo mật để chống giả mạo token?
A. Header  
B. Payload  
C. Signature  
D. Claims  
* 👉 **Đáp án đúng: C**

---

#### Câu 12: OAuth 2.0 Grant Type nào phù hợp nhất và an toàn nhất cho tương tác Service-to-Service (Machine-to-Machine) không có sự tham gia của End-User?
A. Authorization Code Grant  
B. Implicit Grant  
C. Client Credentials Grant  
D. Resource Owner Password Credentials Grant  
* 👉 **Đáp án đúng: C**

---

#### Câu 13: Sự khác biệt chính giữa chỉ thị `RUN` và `CMD` trong Dockerfile là gì?
A. `RUN` chạy khi khởi động container; `CMD` chạy khi build image  
B. `RUN` chạy trong quá trình build image; `CMD` chạy khi container bắt đầu khởi động  
C. `RUN` chỉ dùng cho Linux; `CMD` dùng cho Windows  
D. Cả hai đều có chức năng hoàn toàn giống nhau  
* 👉 **Đáp án đúng: B**

---

#### Câu 14: Lệnh Docker CLI nào dùng để chạy một container ở chế độ ngầm (Detached mode) và map port 8080 của máy Host sang port 8080 của Container?
A. `docker build -p 8080:8080 app`  
B. `docker run -d -p 8080:8080 app`  
C. `docker exec -it -p 8080:8080 app`  
D. `docker start -p 8080:8080 app`  
* 👉 **Đáp án đúng: B**

---

#### Câu 15: Trong Google Cloud Platform, dịch vụ nào là Serverless cho phép chạy trực tiếp các Docker Container mà không cần quản lý máy chủ, tự động scale từ 0 instance?
A. Google Kubernetes Engine (GKE)  
B. Google Cloud Run  
C. Compute Engine  
D. Cloud Storage  
* 👉 **Đáp án đúng: B**

---

#### Câu 16: Đơn vị nhỏ nhất có thể triển khai và quản lý trong Kubernetes (chứa 1 hoặc nhiều Container) là gì?
A. Node  
B. Cluster  
C. Pod  
D. Service  
* 👉 **Đáp án đúng: C**

---

#### Câu 17: Pattern CQRS có mục đích chính là gì?
A. Tách biệt mô hình Ghi (Command) và Đọc (Query) để tối ưu hiệu năng và khả năng mở rộng  
B. Mã hóa toàn bộ dữ liệu lưu trữ  
C. Tự động khắc phục lỗi kết nối DB  
D. Gộp tất cả các CSDL vào 1 CSDL duy nhất  
* 👉 **Đáp án đúng: A**

---

#### Câu 18: Khái niệm "Eventual Consistency" thuộc mô hình nào?
A. ACID  
B. BASE  
C. REST  
D. SOAP  
* 👉 **Đáp án đúng: B**

---

#### Câu 19: Để cập nhật cấu hình động qua Spring Cloud Bus mà không cần restart service, ta gọi request POST tới endpoint Actuator nào?
A. `/actuator/health`  
B. `/actuator/busrefresh` (hoặc `/actuator/refresh`)  
C. `/actuator/env`  
D. `/actuator/metrics`  
* 👉 **Đáp án đúng: B**

---

#### Câu 20: Đối tượng nào trong Kubernetes được dùng để lưu trữ các thông tin cấu hình nhạy cảm như Password, API Key dưới dạng mã hóa Base64?
A. ConfigMap  
B. Secret  
C. ServiceAccount  
D. Volume  
* 👉 **Đáp án đúng: B**

---

*(Bản tài liệu lý thuyết đã được đóng gói hoàn chỉnh cho kỳ thi FE/Quiz môn MSS301)*
