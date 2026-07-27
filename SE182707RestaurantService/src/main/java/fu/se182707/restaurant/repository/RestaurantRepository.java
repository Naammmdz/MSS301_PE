package fu.se182707.restaurant.repository;

import fu.se182707.restaurant.entity.Restaurant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    Optional<Restaurant> findByNameIgnoreCase(String name);

    @Query("SELECT r FROM Restaurant r WHERE " +
           "(:name IS NULL OR LOWER(r.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:ownerName IS NULL OR LOWER(r.ownerName) LIKE LOWER(CONCAT('%', :ownerName, '%')))")
    Page<Restaurant> searchRestaurants(@Param("name") String name,
                                       @Param("ownerName") String ownerName,
                                       Pageable pageable);
}
