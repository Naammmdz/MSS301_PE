# 🚀 HƯỚNG DẪN CHIẾN THUẬT THI PE MSS301 (SPRING CLOUD MICROSERVICES - 85 PHÚT)

---

## ⏱️ TỔNG QUAN PHÂN BỔ THỜI GIAN
* **10 phút đầu (Internet)**: Tạo 3 Project + Cấu trúc Package 1-Liner + Cấu hình `application.properties`.
* **Phút 10 - 25**: Code tầng Common (`ApiStatus`, `BusinessException`, `ApiResponse`, `GlobalExceptionHandler`).
* **Phút 25 - 45**: Code **Service 1** (`RestaurantService` / `DepartmentService` / `StoreService`).
* **Phút 45 - 65**: Code **Service 2** (`FoodService` / `EmployeeService` / `ProductService` + OpenFeign).
* **Phút 65 - 75**: Code **Gateway** (RouteConfig + CorsConfig).
* **Phút 75 - 85**: Kiểm thử nhanh qua `curl`/Postman, chạy `mvn clean` và nộp bài EOS.

---

## 🛠️ BƯỚC 1: TẠO PROJECT & PACKAGE BẰNG 1 CÂU LỆNH (10 PHÚT ĐẦU)

### 1.1 Lệnh khởi tạo 3 Project (Dán trực tiếp vào Terminal)
```bash
# Thay SE182707 thành MSSV của bạn (chữ hoa ở tên Service, chữ thường ở Package)

# 1. Restaurant Service (Port 8081)
curl -s https://start.spring.io/starter.tgz -d bootVersion=3.5.11 -d dependencies=web,data-jpa,sqlserver,lombok,validation -d groupId=fu.se182707 -d artifactId=SE182707RestaurantService -d packageName=fu.se182707.restaurant -d javaVersion=21 | tar -xzvf -

# 2. Food Service (Port 8082 - Có thêm OpenFeign)
curl -s https://start.spring.io/starter.tgz -d bootVersion=3.5.11 -d dependencies=web,data-jpa,sqlserver,lombok,validation,cloud-feign -d groupId=fu.se182707 -d artifactId=SE182707FoodService -d packageName=fu.se182707.food -d javaVersion=21 | tar -xzvf -

# 3. Foody Gateway (Port 8080)
curl -s https://start.spring.io/starter.tgz -d bootVersion=3.5.11 -d dependencies=cloud-gateway,cloud-feign,data-jpa,sqlserver -d groupId=fu.se182707 -d artifactId=SE182707FoodyGateway -d packageName=fu.se182707.gateway -d javaVersion=21 | tar -xzvf -
```

> [!NOTE]
> **TẠI SAO LÚC INIT BẰNG CURL KHÔNG CÓ SWAGGER / OPENAPI?**  
> Vì **Springdoc OpenAPI** (`springdoc-openapi-starter-webmvc-ui`) là thư viện của bên thứ 3 (không thuộc dự án chính chủ Spring/VMware), nên trang `start.spring.io` không có keyword tạo sẵn.  
> Để có Swagger UI (`http://localhost:8081/swagger-ui.html`), bạn chỉ cần dán 5 dòng này (phiên bản chuẩn `2.8.17` của bài mẫu) vào thẻ `<dependencies>` trong file `pom.xml`:
> ```xml
> <dependency>
>     <groupId>org.springdoc</groupId>
>     <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
>     <version>2.8.17</version>
> </dependency>
> ```

> [!NOTE]
> **VỀ DEPENDENCY CỦA GATEWAY IN ĐỀ THI:**  
> Trong file `pom.xml` của Gateway hiện tại có chứa cả `data-jpa` và `sqlserver` (đúng như bảng mô tả đề thi) và vẫn chạy bình thường 100% nhờ dùng `spring-cloud-starter-gateway-server-webmvc`.  
> Do đó, khi tạo Gateway bạn có thể gõ `dependencies=gateway` hoặc gõ đủ `dependencies=gateway,data-jpa,sqlserver` đều chạy tốt!

---

### 1.2 Lệnh 1-Dòng tạo sạch sẽ tất cả Package (`common`, `config`, `controller`, `dto`, `entity`, `repository`, `service/impl`)

Dán lệnh `mkdir -p` này vào Terminal để tạo toàn bộ package cho 3 project cùng lúc trong 1 giây:

```bash
mkdir -p SE182707RestaurantService/src/main/java/fu/se182707/restaurant/{common,config,controller,dto,entity,repository,service/impl}

mkdir -p SE182707FoodService/src/main/java/fu/se182707/food/{client,common,config,controller,dto,entity,repository,service/impl}

mkdir -p SE182707FoodyGateway/src/main/java/fu/se182707/gateway/config
```

---

### 1.3 Thêm nhanh Cấu hình `application.properties`

#### File `SE182707RestaurantService/src/main/resources/application.properties`:
```properties
spring.application.name=SE182707RestaurantService
server.port=8081

spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=MSS301_2026_PE;encrypt=false;
spring.datasource.username=sa
spring.datasource.password=sa
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jackson.date-format=dd/MM/yyyy
spring.jackson.time-zone=Asia/Ho_Chi_Minh
```

#### File `SE182707FoodService/src/main/resources/application.properties`:
```properties
spring.application.name=SE182707FoodService
server.port=8082

spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=MSS301_2026_PE;encrypt=false;
spring.datasource.username=sa
spring.datasource.password=sa
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jackson.date-format=dd/MM/yyyy
spring.jackson.time-zone=Asia/Ho_Chi_Minh

restaurant.service.url=http://localhost:8081
```

#### File `SE182707FoodyGateway/src/main/resources/application.properties`:
```properties
spring.application.name=SE182707FoodyGateway
server.port=8080

restaurant.service.url=http://localhost:8081
food.service.url=http://localhost:8082

# Swagger UI Aggregation Dropdown (Gộp OpenAPI Swagger của 2 service về 1 trang Gateway)
springdoc.swagger-ui.urls[0].name=1. Restaurant Service
springdoc.swagger-ui.urls[0].url=/restaurant-service/v3/api-docs

springdoc.swagger-ui.urls[1].name=2. Food Service
springdoc.swagger-ui.urls[1].url=/food-service/v3/api-docs
```

---

## 🎯 BƯỚC 2: TẦNG COMMON THẦN THÁNH (CODE 1 LẦN - DÙNG CHO CẢ BÀI)

Tạo 4 file này ở `SE182707RestaurantService` trước, sau đó copy nguyên văn sang `SE182707FoodService`:

### 1. `ApiStatus.java` (`common/ApiStatus.java`)
```java
package fu.se182707.restaurant.common;

public class ApiStatus {
    public static final int INTERNAL_ERROR = 0;
    public static final int SUCCESS = 1;
    public static final int VALIDATION_FAILED = 2;
    public static final int DUPLICATED = 3;
    public static final int NOT_FOUND = 4;
}
```

### 2. `BusinessException.java` (`common/BusinessException.java`)
```java
package fu.se182707.restaurant.common;

import org.springframework.http.HttpStatus;

public class BusinessException extends RuntimeException {
    private final HttpStatus httpStatus;
    private final int apiStatus;

    public BusinessException(HttpStatus httpStatus, int apiStatus, String message) {
        super(message);
        this.httpStatus = httpStatus;
        this.apiStatus = apiStatus;
    }

    public static BusinessException validationFailed(String message) {
        return new BusinessException(HttpStatus.BAD_REQUEST, ApiStatus.VALIDATION_FAILED, message);
    }

    public static BusinessException duplicated(String message) {
        return new BusinessException(HttpStatus.BAD_REQUEST, ApiStatus.DUPLICATED, message);
    }

    public static BusinessException notFound(String message) {
        return new BusinessException(HttpStatus.BAD_REQUEST, ApiStatus.NOT_FOUND, message);
    }

    public HttpStatus getHttpStatus() { return httpStatus; }
    public int getApiStatus() { return apiStatus; }
}
```

### 3. `ApiResponse.java` (`dto/ApiResponse.java`)
```java
package fu.se182707.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private int status;
    private String message;
    private T data;

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(1, message, data);
    }
}
```

### 4. `GlobalExceptionHandler.java` (`config/GlobalExceptionHandler.java`)
```java
package fu.se182707.restaurant.config;

import fu.se182707.restaurant.common.ApiStatus;
import fu.se182707.restaurant.common.BusinessException;
import fu.se182707.restaurant.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Object>> handleBusinessException(BusinessException ex) {
        return ResponseEntity.status(ex.getHttpStatus())
                .body(new ApiResponse<>(ex.getApiStatus(), ex.getMessage(), null));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse<>(ApiStatus.VALIDATION_FAILED, msg, null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse<>(ApiStatus.INTERNAL_ERROR, "Internal server error: " + ex.getMessage(), null));
    }
}
```

---

## 📑 BƯỚC 3: THỨ TỰ CODE CHIẾN THUẬT DÀNH CHO CÁC SERVICE

Áp dụng đúng thứ tự này cho cả **Service 1** (`RestaurantService`) và **Service 2** (`FoodService`):

### 1️⃣ `Entity` -> 2️⃣ `Repository` -> 3️⃣ `DTO` -> 4️⃣ `Service` -> 5️⃣ `ServiceImpl` -> 6️⃣ `Controller`

---

### Mẫu code tầng ServiceImpl chuẩn tốc độ:
```java
@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public RestaurantDTO create(RestaurantDTO dto) {
        // 1. Check DB FK
        if (!categoryRepository.existsById(dto.getCategoryId())) {
            throw BusinessException.validationFailed("categoryId is not found");
        }
        // 2. Check trùng tên DB
        restaurantRepository.findByNameIgnoreCase(dto.getName()).ifPresent(r -> {
            throw BusinessException.duplicated("Name is duplicated");
        });

        // 3. Map & Save
        Restaurant entity = new Restaurant();
        entity.setName(dto.getName());
        entity.setCategoryId(dto.getCategoryId());
        entity.setStatus(StringUtils.hasText(dto.getStatus()) ? dto.getStatus() : "ACTIVE");

        return toDTO(restaurantRepository.save(entity));
    }
}
```

---

## 🔗 BƯỚC 4: CODE OPENFEIGN CLIENT TRONG SERVICE 2 (`FoodService`)

1. **Bật OpenFeign**: Thêm `@EnableFeignClients` tại `FoodServiceApplication.java`.
2. **Tạo Interface Client** (`client/RestaurantClient.java`):
```java
package fu.se182707.food.client;

import fu.se182707.food.dto.ApiResponse;
import fu.se182707.food.dto.RestaurantDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service", url = "${restaurant.service.url}")
public interface RestaurantClient {
    @GetMapping("/api/restaurants/{restaurantId}")
    ApiResponse<RestaurantDTO> getRestaurantDetail(@PathVariable("restaurantId") Long restaurantId);
}
```

---

## 🌐 BƯỚC 5: CODE FOODY GATEWAY (PORT 8080)

### 1. `RouteConfig.java` (`config/RouteConfig.java`)
Cấu hình điều hướng API và Swagger OpenAPI Docs cho 2 microservices:
```java
package fu.se182707.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.stripPrefix;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

@Configuration
public class RouteConfig {

    @Value("${restaurant.service.url}")
    private String restaurantServiceUrl;

    @Value("${food.service.url}")
    private String foodServiceUrl;

    @Bean
    public RouterFunction<ServerResponse> restaurantRoutes() {
        return route("restaurant-service")
                .route(path("/api/restaurants/**", "/api/categories/**"), http())
                .before(uri(restaurantServiceUrl))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> foodRoutes() {
        return route("food-service")
                .route(path("/api/foods/**"), http())
                .before(uri(foodServiceUrl))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> restaurantOpenApiRoute() {
        return route("restaurant-openapi")
                .route(path("/restaurant-service/v3/api-docs/**"), http())
                .before(stripPrefix(1))
                .before(uri(restaurantServiceUrl))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> foodOpenApiRoute() {
        return route("food-openapi")
                .route(path("/food-service/v3/api-docs/**"), http())
                .before(stripPrefix(1))
                .before(uri(foodServiceUrl))
                .build();
    }
}
```

### 2. `CorsConfig.java` (`config/CorsConfig.java`)
```java
package fu.se182707.gateway.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("*")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}
```

---

## 🏁 BƯỚC 6: CHECKLIST CUỐI GIỜ TRƯỚC KHI NỘP EOS (10 PHÚT CUỐI)

1. **Check Password DB**: Mở cả 2 file `application.properties` của 2 service đảm bảo:
   `spring.datasource.password=sa`
2. **Clean file target rác**: Mở Terminal chạy:
   ```bash
   mvn clean
   ```
3. **Nén file .zip**: Zip thư mục bài làm và nộp lên EOS.
