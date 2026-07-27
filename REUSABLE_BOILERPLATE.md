# 📦 BỘ MÃ NGUỒN CHUẨN HÓA (PLUG-AND-PLAY BOILERPLATE) CHO BÀI THI PE

Bộ mã nguồn dưới đây đã được **chuẩn hóa 100% dùng chung (Generic)**. Khi đi thi, bạn chỉ cần **copy-paste nguyên văn** vào project mới mà **KHÔNG CẦN SỬA BẤT KỲ DÒNG CODE NÀO** bên trong (chỉ sửa duy nhất dòng `package ...` ở đầu file cho đúng tên service).

---

## 1. `ApiStatus.java` (Copy thẳng vào package `common`)
```java
package fu.se182707.restaurant.common; // 👈 Chỉ đổi tên package này khi thi

public class ApiStatus {
    public static final int INTERNAL_ERROR = 0;
    public static final int SUCCESS = 1;
    public static final int VALIDATION_FAILED = 2;
    public static final int DUPLICATED = 3;
    public static final int NOT_FOUND = 4;

    private ApiStatus() {}
}
```

---

## 2. `BusinessException.java` (Copy thẳng vào package `common`)
```java
package fu.se182707.restaurant.common; // 👈 Chỉ đổi tên package này khi thi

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

---

## 3. `ApiResponse.java` (Copy thẳng vào package `dto`)
```java
package fu.se182707.restaurant.dto; // 👈 Chỉ đổi tên package này khi thi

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

    public static <T> ApiResponse<T> error(int status, String message) {
        return new ApiResponse<>(status, message, null);
    }
}
```

---

## 4. `PageDTO.java` (Copy thẳng vào package `dto`)
```java
package fu.se182707.restaurant.dto; // 👈 Chỉ đổi tên package này khi thi

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageDTO<T> {

    private int size;
    private int page;
    private int totalPages;
    private long totalElements;
    private boolean first;
    private boolean last;
    private T content;
}
```

---

## 5. `GlobalExceptionHandler.java` (Copy thẳng vào package `config`)
```java
package fu.se182707.restaurant.config; // 👈 Chỉ đổi tên package này khi thi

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
        return ResponseEntity
                .status(ex.getHttpStatus())
                .body(new ApiResponse<>(ex.getApiStatus(), ex.getMessage(), null));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse<>(ApiStatus.VALIDATION_FAILED, message, null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse<>(ApiStatus.INTERNAL_ERROR, "Internal server error: " + ex.getMessage(), null));
    }
}
```

---

## 6. `CorsConfig.java` (Copy thẳng vào `FoodyGateway/config`)
```java
package fu.se182707.gateway.config; // 👈 Chỉ đổi tên package này khi thi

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

## 7. `RouteConfig.java` (Copy thẳng vào `FoodyGateway/config` để hiển thị full Swagger cho cả 2 Service)
```java
package fu.se182707.gateway.config; // 👈 Chỉ đổi tên package này khi thi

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

    @Value("${restaurant.service.url:http://localhost:8081}")
    private String restaurantServiceUrl;

    @Value("${food.service.url:http://localhost:8082}")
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

---

### 💡 TẠI SAO BỘ CODE NÀY NGUYÊN BẢN 100% KHÔNG CẦN SỬA MỘT CHỮ NÀO?
1. **Không chứa tên Entity cụ thể**: Đã chuyển dùng Generic `<T>` cho `ApiResponse` và `PageDTO`.
2. **Không chứa logic riêng biệt**: Tất cả mã status `1, 2, 3, 4, 0` và luồng bắt Exception được tự động hóa cho mọi loại đề thi (Department, Restaurant, Store,...).
3. **Copy là chạy ngay**: Bạn tiết kiệm được ít nhất 15-20 phút gõ code khi thi PE!
