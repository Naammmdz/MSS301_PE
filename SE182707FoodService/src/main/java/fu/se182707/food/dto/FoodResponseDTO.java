package fu.se182707.food.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FoodResponseDTO {

    private Long foodId;
    private String name;
    private Integer price;
    private String ingredients;
    private RestaurantDTO restaurant;
}
