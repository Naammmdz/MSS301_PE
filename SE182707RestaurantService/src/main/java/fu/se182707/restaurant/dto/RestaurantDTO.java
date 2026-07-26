package fu.se182707.restaurant.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * categoryId is included because Restaurants.category_id is mandatory,
 * although the sample RestaurantDTO table omits it.
 */
@Data
@NoArgsConstructor
public class RestaurantDTO {

    public interface Create {
    }

    public interface Update {
    }

    private Long restaurantId;

    @NotBlank(message = "name is required", groups = Create.class)
    @Pattern(regexp = ".*\\S.*", message = "name must not be blank", groups = Update.class)
    @Size(max = 50, message = "name must not exceed 50 characters", groups = {Create.class, Update.class})
    private String name;

    @Size(max = 100, message = "owner must not exceed 100 characters", groups = {Create.class, Update.class})
    private String owner;

    private Integer priceFrom;
    private Integer priceTo;

    @Size(max = 11, message = "phone must not exceed 11 characters", groups = {Create.class, Update.class})
    private String phone;

    @Size(max = 100, message = "address must not exceed 100 characters", groups = {Create.class, Update.class})
    private String address;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date openDate;

    @Pattern(regexp = "ACTIVE|INACTIVE", message = "status must be ACTIVE or INACTIVE", groups = {Create.class, Update.class})
    private String status;

    @NotNull(message = "categoryId is required", groups = Create.class)
    private Long categoryId;
}
