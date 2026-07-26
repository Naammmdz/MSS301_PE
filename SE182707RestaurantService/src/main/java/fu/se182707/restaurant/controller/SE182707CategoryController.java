package fu.se182707.restaurant.controller;

import fu.se182707.restaurant.dto.ApiResponse;
import fu.se182707.restaurant.dto.CategoryDTO;
import fu.se182707.restaurant.dto.PageDTO;
import fu.se182707.restaurant.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/categories", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class SE182707CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageDTO<CategoryDTO>>> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageDTO<CategoryDTO> result = categoryService.getList(page, size);
        return ResponseEntity.ok(ApiResponse.success("Successful", result));
    }
}
