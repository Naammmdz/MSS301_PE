package fu.se182707.restaurant.service.impl;

import fu.se182707.restaurant.common.BusinessException;
import fu.se182707.restaurant.dto.PageDTO;
import fu.se182707.restaurant.dto.RestaurantDTO;
import fu.se182707.restaurant.entity.Restaurant;
import fu.se182707.restaurant.repository.CategoryRepository;
import fu.se182707.restaurant.repository.RestaurantRepository;
import fu.se182707.restaurant.service.RestaurantService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public RestaurantDTO create(RestaurantDTO dto) {
        validateCategory(dto.getCategoryId());

        restaurantRepository.findByNameIgnoreCase(dto.getName())
                .ifPresent(r -> {
                    throw BusinessException.duplicated("Name is duplicated");
                });

        Restaurant entity = new Restaurant();
        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());
        entity.setOpenDate(dto.getOpenDate());
        entity.setCategoryId(dto.getCategoryId());
        entity.setPriceFrom(dto.getPriceFrom());
        entity.setPriceTo(dto.getPriceTo());
        entity.setPhone(dto.getPhone());
        entity.setOwnerName(dto.getOwner());
        entity.setStatus(StringUtils.hasText(dto.getStatus()) ? dto.getStatus() : "ACTIVE");

        Restaurant saved = restaurantRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public RestaurantDTO update(Long restaurantId, RestaurantDTO dto) {
        Restaurant entity = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> BusinessException.notFound("Restaurant Id is not found"));

        if (dto.getName() != null) {
            restaurantRepository.findByNameIgnoreCase(dto.getName())
                    .filter(r -> !r.getRestaurantId().equals(restaurantId))
                    .ifPresent(r -> {
                        throw BusinessException.validationFailed("Name is duplicated");
                    });
            entity.setName(dto.getName());
        }
        if (dto.getAddress() != null) {
            entity.setAddress(dto.getAddress());
        }
        if (dto.getOpenDate() != null) {
            entity.setOpenDate(dto.getOpenDate());
        }
        if (dto.getCategoryId() != null) {
            validateCategory(dto.getCategoryId());
            entity.setCategoryId(dto.getCategoryId());
        }
        if (dto.getPriceFrom() != null) {
            entity.setPriceFrom(dto.getPriceFrom());
        }
        if (dto.getPriceTo() != null) {
            entity.setPriceTo(dto.getPriceTo());
        }
        if (dto.getPhone() != null) {
            entity.setPhone(dto.getPhone());
        }
        if (dto.getOwner() != null) {
            entity.setOwnerName(dto.getOwner());
        }
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }

        Restaurant saved = restaurantRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public RestaurantDTO getDetail(Long restaurantId) {
        Restaurant entity = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> BusinessException.notFound("Restaurant is not found"));
        return toDTO(entity);
    }

    @Override
    public void deactivate(Long restaurantId) {
        Restaurant entity = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> BusinessException.notFound("Restaurant is not found"));
        entity.setStatus("INACTIVE");
        restaurantRepository.save(entity);
    }

    @Override
    public PageDTO<RestaurantDTO> getList(int page, int size, String name, String ownerName) {
        if (page < 0 || size <= 0 || size > 100) {
            throw BusinessException.validationFailed("Invalid paging parameters");
        }

        Specification<Restaurant> spec = buildSpecification(name, ownerName);
        Page<Restaurant> result = restaurantRepository.findAll(spec, PageRequest.of(page, size));

        List<RestaurantDTO> content = result.getContent().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

        return new PageDTO<>(
                size,
                page,
                result.getTotalPages(),
                result.getTotalElements(),
                result.isFirst(),
                result.isLast(),
                content
        );
    }

    private Specification<Restaurant> buildSpecification(String name, String ownerName) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (StringUtils.hasText(name)) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }
            if (StringUtils.hasText(ownerName)) {
                predicates.add(cb.like(cb.lower(root.get("ownerName")), "%" + ownerName.toLowerCase() + "%"));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }


    private void validateCategory(Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw BusinessException.validationFailed("categoryId is not found");
        }
    }

    private RestaurantDTO toDTO(Restaurant entity) {
        RestaurantDTO dto = new RestaurantDTO();
        dto.setRestaurantId(entity.getRestaurantId());
        dto.setName(entity.getName());
        dto.setOwner(entity.getOwnerName());
        dto.setPriceFrom(entity.getPriceFrom());
        dto.setPriceTo(entity.getPriceTo());
        dto.setPhone(entity.getPhone());
        dto.setAddress(entity.getAddress());
        dto.setOpenDate(entity.getOpenDate());
        dto.setStatus(entity.getStatus());
        dto.setCategoryId(entity.getCategoryId());
        return dto;
    }
}
