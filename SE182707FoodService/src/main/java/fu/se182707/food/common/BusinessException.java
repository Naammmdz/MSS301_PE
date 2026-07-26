package fu.se182707.food.common;

import org.springframework.http.HttpStatus;

/**
 * Thrown for expected business rule violations
 * (validation, duplicate, not found, ...).
 * Carries both the HTTP status and the ApiResponse "status" code.
 */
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

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public int getApiStatus() {
        return apiStatus;
    }
}
