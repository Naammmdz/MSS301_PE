package fu.se182707.restaurant.service;

import fu.se182707.restaurant.dto.CategoryDTO;
import fu.se182707.restaurant.dto.PageDTO;

public interface CategoryService {

    PageDTO<CategoryDTO> getList(int page, int size);
}
