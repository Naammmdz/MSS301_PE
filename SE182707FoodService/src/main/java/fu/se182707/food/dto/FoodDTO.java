package fu.se182707.food.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FoodDTO {

    private Long foodId;

    @NotBlank(message = "name is required")
    @Size(max = 100, message = "name must not exceed 100 characters")
    private String name;

    @NotNull(message = "price is required")
    private Integer price;

    @NotBlank(message = "ingredients is required")
    @Size(max = 500, message = "ingredients must not exceed 500 characters")
    private String ingredients;

    @NotNull(message = "restaurantId is required")
    private Long restaurantId;

    private String status;
}
