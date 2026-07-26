package fu.se182707.food.service.impl;

import fu.se182707.food.client.RestaurantClient;
import fu.se182707.food.common.BusinessException;
import fu.se182707.food.dto.*;
import fu.se182707.food.entity.Food;
import fu.se182707.food.repository.FoodRepository;
import fu.se182707.food.service.FoodService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import feign.FeignException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FoodServiceImpl implements FoodService {

    private final FoodRepository foodRepository;
    private final RestaurantClient restaurantClient;

    @Override
    public FoodDTO create(FoodDTO dto) {
        ensureRestaurantExists(dto.getRestaurantId());

        Food entity = new Food();
        entity.setName(dto.getName());
        entity.setPrice(dto.getPrice());
        entity.setIngredients(dto.getIngredients());
        entity.setRestaurantId(dto.getRestaurantId());
        entity.setStatus(StringUtils.hasText(dto.getStatus()) ? dto.getStatus() : "ACTIVE");

        Food saved = foodRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public FoodDTO update(Long foodId, FoodDTO dto) {
        Food entity = foodRepository.findById(foodId)
                .orElseThrow(() -> BusinessException.notFound("Food Id is not found"));

        if (dto.getName() != null) {
            entity.setName(dto.getName());
        }
        if (dto.getPrice() != null) {
            entity.setPrice(dto.getPrice());
        }
        if (dto.getIngredients() != null) {
            entity.setIngredients(dto.getIngredients());
        }
        if (dto.getRestaurantId() != null) {
            ensureRestaurantExists(dto.getRestaurantId());
            entity.setRestaurantId(dto.getRestaurantId());
        }
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }

        Food saved = foodRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public FoodResponseDTO getDetail(Long foodId) {
        Food entity = foodRepository.findById(foodId)
                .orElseThrow(() -> BusinessException.notFound("Food is not found"));
        return toResponseDTO(entity);
    }

    @Override
    public void deactivate(Long foodId) {
        Food entity = foodRepository.findById(foodId)
                .orElseThrow(() -> BusinessException.notFound("Food is not found"));
        entity.setStatus("INACTIVE");
        foodRepository.save(entity);
    }

    @Override
    public FoodListDTO getList(int page, int size, String name, String ingredients) {
        if (page < 0 || size <= 0 || size > 100) {
            throw BusinessException.validationFailed("Invalid paging parameters");
        }

        Specification<Food> spec = buildSpecification(name, ingredients);
        Page<Food> result = foodRepository.findAll(spec, PageRequest.of(page, size));

        List<FoodResponseDTO> foods = result.getContent().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());

        return new FoodListDTO(
                size,
                page,
                result.getTotalPages(),
                result.isFirst(),
                result.isLast(),
                foods
        );
    }

    private Specification<Food> buildSpecification(String name, String ingredients) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (StringUtils.hasText(name)) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }
            if (StringUtils.hasText(ingredients)) {
                predicates.add(cb.like(cb.lower(root.get("ingredients")), "%" + ingredients.toLowerCase() + "%"));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }


    /** Calls the Restaurant Service (via OpenFeign) to make sure the restaurant exists. */
    private void ensureRestaurantExists(Long restaurantId) {
        try {
            ApiResponse<RestaurantDTO> response = restaurantClient.getRestaurantDetail(restaurantId);
            if (response == null || response.getData() == null) {
                throw BusinessException.notFound("Restaurant Id is not found");
            }
        } catch (FeignException.BadRequest | FeignException.NotFound e) {
            throw BusinessException.notFound("Restaurant Id is not found");
        } catch (FeignException e) {
            throw new RuntimeException("Failed to call Restaurant Service: " + e.getMessage(), e);
        }
    }

    private FoodDTO toDTO(Food entity) {
        FoodDTO dto = new FoodDTO();
        dto.setFoodId(entity.getFoodId());
        dto.setName(entity.getName());
        dto.setPrice(entity.getPrice());
        dto.setIngredients(entity.getIngredients());
        dto.setRestaurantId(entity.getRestaurantId());
        dto.setStatus(entity.getStatus());
        return dto;
    }

    private FoodResponseDTO toResponseDTO(Food entity) {
        FoodResponseDTO dto = new FoodResponseDTO();
        dto.setFoodId(entity.getFoodId());
        dto.setName(entity.getName());
        dto.setPrice(entity.getPrice());
        dto.setIngredients(entity.getIngredients());
        ApiResponse<RestaurantDTO> response = restaurantClient.getRestaurantDetail(entity.getRestaurantId());
        if (response == null || response.getData() == null) {
            throw new IllegalStateException("Restaurant Service returned no restaurant data");
        }
        dto.setRestaurant(response.getData());
        return dto;
    }
}
