package fu.se182707.food.service;

import fu.se182707.food.dto.FoodDTO;
import fu.se182707.food.dto.FoodListDTO;
import fu.se182707.food.dto.FoodResponseDTO;

public interface FoodService {

    FoodDTO create(FoodDTO dto);

    FoodDTO update(Long foodId, FoodDTO dto);

    FoodResponseDTO getDetail(Long foodId);

    void deactivate(Long foodId);

    FoodListDTO getList(int page, int size, String name, String ingredients);
}
