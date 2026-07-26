package fu.se182707.restaurant.service;

import fu.se182707.restaurant.dto.PageDTO;
import fu.se182707.restaurant.dto.RestaurantDTO;

public interface RestaurantService {

    RestaurantDTO create(RestaurantDTO dto);

    RestaurantDTO update(Long restaurantId, RestaurantDTO dto);

    RestaurantDTO getDetail(Long restaurantId);

    void deactivate(Long restaurantId);

    PageDTO<RestaurantDTO> getList(int page, int size, String name, String ownerName);
}
