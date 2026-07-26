package fu.se182707.restaurant.service.impl;

import fu.se182707.restaurant.common.ApiStatus;
import fu.se182707.restaurant.common.BusinessException;
import fu.se182707.restaurant.dto.RestaurantDTO;
import fu.se182707.restaurant.entity.Restaurant;
import fu.se182707.restaurant.repository.CategoryRepository;
import fu.se182707.restaurant.repository.RestaurantRepository;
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
class RestaurantServiceImplTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private RestaurantServiceImpl restaurantService;

    @Test
    void createRejectsDuplicateName() {
        RestaurantDTO dto = validCreateRequest();
        when(categoryRepository.existsById(1L)).thenReturn(true);
        when(restaurantRepository.findByNameIgnoreCase("BBQ Hoa Lac"))
                .thenReturn(Optional.of(new Restaurant()));

        BusinessException exception = assertThrows(BusinessException.class,
                () -> restaurantService.create(dto));

        assertEquals(ApiStatus.DUPLICATED, exception.getApiStatus());
    }

    @Test
    void createRejectsUnknownCategory() {
        RestaurantDTO dto = validCreateRequest();
        when(categoryRepository.existsById(1L)).thenReturn(false);

        BusinessException exception = assertThrows(BusinessException.class,
                () -> restaurantService.create(dto));

        assertEquals(ApiStatus.VALIDATION_FAILED, exception.getApiStatus());
    }

    @Test
    void updateRejectsNotFoundRestaurant() {
        when(restaurantRepository.findById(99L)).thenReturn(Optional.empty());
        RestaurantDTO dto = new RestaurantDTO();

        BusinessException exception = assertThrows(BusinessException.class,
                () -> restaurantService.update(99L, dto));

        assertEquals(ApiStatus.NOT_FOUND, exception.getApiStatus());
    }

    private RestaurantDTO validCreateRequest() {
        RestaurantDTO dto = new RestaurantDTO();
        dto.setName("BBQ Hoa Lac");
        dto.setCategoryId(1L);
        return dto;
    }
}
