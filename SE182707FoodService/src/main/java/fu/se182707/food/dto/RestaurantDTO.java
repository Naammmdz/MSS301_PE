package fu.se182707.food.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/** Mirror of Restaurant Service's response DTO for OpenFeign deserialization. */
@Data
@NoArgsConstructor
public class RestaurantDTO {

    private Long restaurantId;
    private String name;
    private String owner;
    private Integer priceFrom;
    private Integer priceTo;
    private String phone;
    private String address;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date openDate;

    private String status;
    private Long categoryId;
}
