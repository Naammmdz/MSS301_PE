package fu.se182707.food.controller;

import fu.se182707.food.dto.ApiResponse;
import fu.se182707.food.dto.FoodDTO;
import fu.se182707.food.dto.FoodListDTO;
import fu.se182707.food.dto.FoodResponseDTO;
import fu.se182707.food.service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/foods", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class SE182707FoodController {

    private final FoodService foodService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<FoodDTO>> create(
            @Validated(FoodDTO.Create.class) @RequestBody FoodDTO dto) {
        FoodDTO created = foodService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Food created successfully", created));
    }

    @PutMapping(value = "/{foodId}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<FoodDTO>> update(
            @PathVariable Long foodId,
            @Validated(FoodDTO.Update.class) @RequestBody FoodDTO dto) {
        FoodDTO updated = foodService.update(foodId, dto);
        return ResponseEntity.ok(ApiResponse.success("Food updated successfully", updated));
    }

    @GetMapping("/{foodId}")
    public ResponseEntity<ApiResponse<FoodResponseDTO>> getDetail(@PathVariable Long foodId) {
        FoodResponseDTO dto = foodService.getDetail(foodId);
        return ResponseEntity.ok(ApiResponse.success("Successful", dto));
    }

    @DeleteMapping("/{foodId}")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long foodId) {
        foodService.deactivate(foodId);
        return ResponseEntity.ok(ApiResponse.success("Food is deactivated successfully", null));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<FoodListDTO>> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String ingredients) {
        FoodListDTO result = foodService.getList(page, size, name, ingredients);
        return ResponseEntity.ok(ApiResponse.success("Successful", result));
    }
}
