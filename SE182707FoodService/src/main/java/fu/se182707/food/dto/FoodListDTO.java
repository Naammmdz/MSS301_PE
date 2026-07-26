package fu.se182707.food.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodListDTO {

    private int pageSize;
    private int pageNo;
    private int totalPages;
    private boolean first;
    private boolean last;
    private List<FoodResponseDTO> foods;
}
