package fu.se182707.restaurant.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
public class RestaurantDTO {

    private Long restaurantId;

    @NotBlank(message = "name is required")
    @Size(max = 50, message = "name must not exceed 50 characters")
    private String name;

    @Size(max = 100, message = "owner must not exceed 100 characters")
    private String owner;

    private Integer priceFrom;
    private Integer priceTo;

    @Size(max = 11, message = "phone must not exceed 11 characters")
    private String phone;

    @Size(max = 100, message = "address must not exceed 100 characters")
    private String address;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date openDate;

    private String status;

    @NotNull(message = "categoryId is required")
    private Long categoryId;
}
