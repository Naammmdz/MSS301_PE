package fu.se182707.restaurant.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "Restaurants")
@Getter
@Setter
@NoArgsConstructor
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "restaurant_id", columnDefinition = "int")
    private Long restaurantId;

    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @Column(name = "address", length = 100)
    private String address;

    @Temporal(TemporalType.DATE)
    @Column(name = "open_date")
    private Date openDate;

    @Column(name = "category_id", nullable = false, columnDefinition = "int")
    private Long categoryId;

    @Column(name = "price_from")
    private Integer priceFrom;

    @Column(name = "price_to")
    private Integer priceTo;

    @Column(name = "phone", length = 11)
    private String phone;

    @Column(name = "owner_name", length = 100)
    private String ownerName;

    @Column(name = "status", length = 10, nullable = false)
    private String status;
}
