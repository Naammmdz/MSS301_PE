package fu.se182707.food.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FoodDTO {

    public interface Create {
    }

    public interface Update {
    }

    private Long foodId;

    @NotBlank(message = "name is required", groups = Create.class)
    @Pattern(regexp = ".*\\S.*", message = "name must not be blank", groups = Update.class)
    @Size(max = 100, message = "name must not exceed 100 characters", groups = {Create.class, Update.class})
    private String name;

    @NotNull(message = "price is required", groups = Create.class)
    private Integer price;

    @NotBlank(message = "ingredients is required", groups = Create.class)
    @Pattern(regexp = ".*\\S.*", message = "ingredients must not be blank", groups = Update.class)
    @Size(max = 500, message = "ingredients must not exceed 500 characters", groups = {Create.class, Update.class})
    private String ingredients;

    @NotNull(message = "restaurantId is required", groups = Create.class)
    private Long restaurantId;

    @Pattern(regexp = "ACTIVE|INACTIVE", message = "status must be ACTIVE or INACTIVE", groups = {Create.class, Update.class})
    private String status;
}
