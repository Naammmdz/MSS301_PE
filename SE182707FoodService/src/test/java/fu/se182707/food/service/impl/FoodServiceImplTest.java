package fu.se182707.food.service.impl;

import fu.se182707.food.client.RestaurantClient;
import fu.se182707.food.common.ApiStatus;
import fu.se182707.food.common.BusinessException;
import fu.se182707.food.dto.FoodDTO;
import fu.se182707.food.entity.Food;
import fu.se182707.food.repository.FoodRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FoodServiceImplTest {

    @Mock
    private FoodRepository foodRepository;

    @Mock
    private RestaurantClient restaurantClient;

    @InjectMocks
    private FoodServiceImpl foodService;

    @Test
    void createRejectsUnknownRestaurant() {
        FoodDTO dto = validCreateRequest();
        when(restaurantClient.getRestaurantDetail(1L)).thenReturn(null);

        BusinessException exception = assertThrows(BusinessException.class,
                () -> foodService.create(dto));

        assertEquals(ApiStatus.NOT_FOUND, exception.getApiStatus());
    }

    @Test
    void updateRejectsNotFoundFood() {
        when(foodRepository.findById(99L)).thenReturn(Optional.empty());
        FoodDTO dto = new FoodDTO();

        BusinessException exception = assertThrows(BusinessException.class,
                () -> foodService.update(99L, dto));

        assertEquals(ApiStatus.NOT_FOUND, exception.getApiStatus());
    }

    private FoodDTO validCreateRequest() {
        FoodDTO dto = new FoodDTO();
        dto.setName("Pho");
        dto.setPrice(50_000);
        dto.setIngredients("Beef and noodles");
        dto.setRestaurantId(1L);
        return dto;
    }
}
