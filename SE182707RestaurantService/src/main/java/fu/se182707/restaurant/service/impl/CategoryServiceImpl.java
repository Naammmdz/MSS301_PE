package fu.se182707.restaurant.service.impl;

import fu.se182707.restaurant.common.BusinessException;
import fu.se182707.restaurant.dto.CategoryDTO;
import fu.se182707.restaurant.dto.PageDTO;
import fu.se182707.restaurant.entity.Category;
import fu.se182707.restaurant.repository.CategoryRepository;
import fu.se182707.restaurant.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public PageDTO<CategoryDTO> getList(int page, int size) {
        if (page < 0 || size <= 0 || size > 100) {
            throw BusinessException.validationFailed("Invalid paging parameters");
        }

        Page<Category> result = categoryRepository.findAll(PageRequest.of(page, size));
        List<CategoryDTO> content = result.getContent().stream()
                .map(c -> new CategoryDTO(c.getCategoryId(), c.getName()))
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
}
