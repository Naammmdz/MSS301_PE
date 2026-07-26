package fu.se182707.food.client;

import fu.se182707.food.dto.ApiResponse;
import fu.se182707.food.dto.RestaurantDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service", url = "${restaurant.service.url}")
public interface RestaurantClient {

    @GetMapping("/api/restaurants/{restaurantId}")
    ApiResponse<RestaurantDTO> getRestaurantDetail(@PathVariable("restaurantId") Long restaurantId);
}
