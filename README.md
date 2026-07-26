# MSS301 – Practical Exam Solution (SE182707)

Bài làm gồm 3 project Spring Boot / Spring Cloud độc lập, đúng theo cấu trúc yêu cầu
trong đề `MSS301_PE_2026_Spring_Sample.docx`:

| Project | Port | Mô tả |
|---|---|---|
| `SE182707RestaurantService` | 8081 | CRUD Restaurant + list Category |
| `SE182707FoodService` | 8082 | CRUD Food, gọi sang Restaurant Service qua OpenFeign |
| `SE182707FoodyGateway` | 8080 | Spring Cloud Gateway Server Web MVC, route + CORS |

## Cách chạy

1. Cài Java 21 + MS SQL Server (2016+), tạo login `sa` với password `sa` (đúng theo
   config trong đề). Import IntelliJ dạng Maven project, mỗi thư mục là 1 module riêng
   (mở lần lượt hoặc mở như 3 project độc lập).
2. Tạo database `MSS301_2026_PE` trước khi chạy ứng dụng. Có thể chạy
   `SE182707RestaurantService/schema.sql` trước, sau đó chạy
   `SE182707FoodService/schema.sql`. Hibernate cũng có thể tạo/cập nhật bảng do
   `spring.jpa.hibernate.ddl-auto=update`, nhưng không tự tạo database nếu database chưa tồn tại.
3. Chạy **RestaurantService** trước (port 8081), sau đó **FoodService** (port 8082, vì
   Food Service gọi Feign sang Restaurant Service), cuối cùng **FoodyGateway** (port 8080).
4. Gọi qua Gateway: ví dụ `GET http://localhost:8080/api/restaurants`,
   `POST http://localhost:8080/api/foods`, ...
5. Mở Swagger UI tại `http://localhost:8080/swagger-ui.html`. Chọn **Restaurant Service**
   hoặc **Food Service** ở danh sách phía trên; mọi lệnh **Try it out** đều dùng server
   `http://localhost:8080` nên request đi qua Gateway.

## Lưu ý quan trọng — các điểm đề chưa nói rõ, mình đã tự quyết định (assumptions)

Đề bài mẫu có vài chỗ chưa khớp 100% (thường các đề PE thật sẽ đầy đủ hơn), mình đã xử
lý hợp lý và ghi chú lại để bạn review/chỉnh nếu đề thi thật khác:

1. **`RestaurantDTO` thiếu `categoryId`** dù bảng `Restaurants` bắt buộc `category_id`.
   → Mình thêm field `categoryId` vào `RestaurantDTO` để Create/Update hoạt động được.
2. **`FoodResponseDTO` vs `FoodDTO` cho "Get Food Detail"**: đề ghi response là
   "FoodDTO" nhưng cũng định nghĩa riêng `FoodResponseDTO` (có nested `RestaurantDTO`).
   Vì mục tiêu môn học (MSS301) là microservices giao tiếp với nhau, mình cho **Get Food
   Detail trả về `FoodResponseDTO`** (có gọi Feign sang Restaurant Service lấy thông tin
   nhà hàng), còn Create/Update trả `FoodDTO` thuần.
3. **`FoodListDTO` cho GET /api/foods**: đề mô tả cả `FoodListDTO` (pageSize, pageNo,
   foods: List\<FoodResponseDTO\>) và câu text "trả PageDTO chứa FoodDTO". Mình dùng
   `FoodListDTO` (đã định nghĩa sẵn trong đề, hợp lý hơn cho danh sách) với từng phần tử
   là `FoodResponseDTO` (có nested restaurant, thể hiện rõ việc gọi liên service).
4. **Category không có DTO fields cụ thể** trong đề → mình tạo `CategoryDTO` đơn giản
   gồm `categoryId`, `name`.
5. **Cấu hình route Gateway**: đề chỉ yêu cầu "Gateway phải là 1 điểm vào duy nhất cho
   Restaurant Service và Food Service" chứ không cho path cụ thể → mình route theo prefix
   `/api/restaurants/**`, `/api/categories/**` → Restaurant Service; `/api/foods/**` →
   Food Service.
6. **Status code nghiệp vụ** (field `status` trong `ApiResponse`, KHÔNG phải HTTP code):
   `0` = internal error, `1` = success, `2` = validation failed, `3` = duplicated,
   `4` = not found — lấy đúng theo bảng mô tả HTTP Code/Status/Description trong đề.
7. **OpenFeign trong Restaurant Service**: đề (mục 2.1) liệt kê `OpenFeign` là dependency
   bắt buộc của Restaurant Service, dù trong luồng nghiệp vụ hiện tại Restaurant Service
   không cần gọi sang service nào khác. Mình đã thêm dependency
   `spring-cloud-starter-openfeign` + `@EnableFeignClients` vào project để khớp đúng yêu
   cầu của đề (không có Feign client interface nào được dùng thực tế, chỉ bật sẵn hạ tầng).
8. **Gateway MVC**: project dùng `spring-cloud-starter-gateway-server-webmvc`, chạy trên
   Servlet/Tomcat và cấu hình route bằng WebMvc.fn. Gateway vẫn khai báo OpenFeign, JPA và
   MS SQL Driver theo danh sách công nghệ trong đề; auto-configuration database được tắt vì
   Gateway không sở hữu entity/repository hay truy cập database.
9. **Validation**: Create kiểm tra field bắt buộc; Create và Update đều kiểm tra max length
   và miền status `ACTIVE`/`INACTIVE`. Update vẫn là partial update: field `null` được giữ
   nguyên, còn field được gửi nhưng rỗng/sai constraint trả HTTP 400, business status 2.
10. **Lombok**: DTO dùng `@Data`, entity dùng `@Getter/@Setter`, còn controller/service dùng
    `@RequiredArgsConstructor`. Cấu trúc JSON và constructor injection không thay đổi.
11. **Swagger/OpenAPI**: Restaurant/Food chỉ phát OpenAPI JSON; Gateway chứa Swagger UI và
    proxy hai tài liệu qua `/restaurant-service/v3/api-docs` và
    `/food-service/v3/api-docs` để tránh trùng path.

## Package structure (theo đúng yêu cầu mục 3 trong đề)

```
fu.<studentId>.<servicename>.entity
fu.<studentId>.<servicename>.repository
fu.<studentId>.<servicename>.service
fu.<studentId>.<servicename>.service.impl
fu.<studentId>.<servicename>.controller
fu.<studentId>.<servicename>.dto
fu.<studentId>.<servicename>.config
fu.<studentId>.<servicename>.common
```

(`servicename` = `restaurant` / `food` / `gateway`; Food Service có thêm package
`client` chứa OpenFeign client gọi Restaurant Service.)

## Kiểm tra đã thực hiện

- Restaurant Service: 7 unit/controller tests, bao gồm đủ 4 response behavior của
  `POST /api/restaurants` (201/1, 400/2, 400/3, 500/0).
- Food Service: 6 unit/controller tests cho create response, validation và partial update.
- Cả ba project build/test bằng Maven trên JDK 21.
- Gateway được đóng gói và khởi động độc lập để kiểm tra Spring context, route và CORS.

Các test dùng mock nên không cần SQL Server. Trước khi demo, vẫn cần chạy thử end-to-end
với SQL Server tại `localhost:1433`, login/password `sa`/`sa` đúng như đề.
