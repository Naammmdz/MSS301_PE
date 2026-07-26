package fu.se182707.restaurant.controller;

import fu.se182707.restaurant.dto.ApiResponse;
import fu.se182707.restaurant.dto.PageDTO;
import fu.se182707.restaurant.dto.RestaurantDTO;
import fu.se182707.restaurant.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/restaurants", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class SE182707RestaurantController {

    private final RestaurantService restaurantService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<RestaurantDTO>> create(
            @Validated(RestaurantDTO.Create.class) @RequestBody RestaurantDTO dto) {
        RestaurantDTO created = restaurantService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Restaurant created successfully", created));
    }

    @PutMapping(value = "/{restaurantId}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<RestaurantDTO>> update(@PathVariable Long restaurantId,
                                                               @Validated(RestaurantDTO.Update.class)
                                                               @RequestBody RestaurantDTO dto) {
        RestaurantDTO updated = restaurantService.update(restaurantId, dto);
        return ResponseEntity.ok(ApiResponse.success("Restaurant updated successfully", updated));
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<ApiResponse<RestaurantDTO>> getDetail(@PathVariable Long restaurantId) {
        RestaurantDTO dto = restaurantService.getDetail(restaurantId);
        return ResponseEntity.ok(ApiResponse.success("Successful", dto));
    }

    @DeleteMapping("/{restaurantId}")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long restaurantId) {
        restaurantService.deactivate(restaurantId);
        return ResponseEntity.ok(ApiResponse.success("Restaurant is deactivated successfully", null));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageDTO<RestaurantDTO>>> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String ownerName) {
        PageDTO<RestaurantDTO> result = restaurantService.getList(page, size, name, ownerName);
        return ResponseEntity.ok(ApiResponse.success("Successful", result));
    }
}
