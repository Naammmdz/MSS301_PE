package fu.se182707.food.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Foods")
@Getter
@Setter
@NoArgsConstructor
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "food_id", columnDefinition = "int")
    private Long foodId;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "price", nullable = false)
    private Integer price;

    @Column(name = "ingredients", length = 500, nullable = false)
    private String ingredients;

    @Column(name = "restaurant_id", nullable = false, columnDefinition = "int")
    private Long restaurantId;

    @Column(name = "status", length = 10, nullable = false)
    private String status;
}
