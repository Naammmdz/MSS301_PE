package fu.se182707.food.common;

/**
 * Status codes used inside ApiResponse.status field,
 * as defined by the Grading / Spec document.
 */
public class ApiStatus {
    public static final int INTERNAL_ERROR = 0;
    public static final int SUCCESS = 1;
    public static final int VALIDATION_FAILED = 2;
    public static final int DUPLICATED = 3;
    public static final int NOT_FOUND = 4;

    private ApiStatus() {
    }
}
