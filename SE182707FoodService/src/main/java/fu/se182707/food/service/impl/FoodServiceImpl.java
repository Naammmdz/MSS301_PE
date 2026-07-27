package fu.se182707.food.service.impl;

import fu.se182707.food.client.RestaurantClient;
import fu.se182707.food.common.BusinessException;
import fu.se182707.food.dto.*;
import fu.se182707.food.entity.Food;
import fu.se182707.food.repository.FoodRepository;
import fu.se182707.food.service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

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
        BeanUtils.copyProperties(dto, entity);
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

        Page<Food> result = foodRepository.searchFoods(name, ingredients, PageRequest.of(page, size));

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

    private void ensureRestaurantExists(Long restaurantId) {
        if (restaurantId == null) {
            throw BusinessException.notFound("Restaurant Id is not found");
        }
        try {
            ApiResponse<RestaurantDTO> response = restaurantClient.getRestaurantDetail(restaurantId);
            if (response == null || response.getData() == null) {
                throw BusinessException.notFound("Restaurant Id is not found");
            }
        } catch (BusinessException ex) {
            throw ex;
        } catch (Exception e) {
            throw BusinessException.notFound("Restaurant Id is not found");
        }
    }

    private FoodDTO toDTO(Food entity) {
        FoodDTO dto = new FoodDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    private FoodResponseDTO toResponseDTO(Food entity) {
        FoodResponseDTO dto = new FoodResponseDTO();
        BeanUtils.copyProperties(entity, dto);
        ApiResponse<RestaurantDTO> response = restaurantClient.getRestaurantDetail(entity.getRestaurantId());
        if (response != null && response.getData() != null) {
            dto.setRestaurant(response.getData());
        }
        return dto;
    }
}
