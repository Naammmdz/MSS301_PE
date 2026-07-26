package fu.se182707.restaurant.controller;

import fu.se182707.restaurant.common.BusinessException;
import fu.se182707.restaurant.config.GlobalExceptionHandler;
import fu.se182707.restaurant.dto.RestaurantDTO;
import fu.se182707.restaurant.service.RestaurantService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.nullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

class SE182707RestaurantControllerTest {

    private RestaurantService restaurantService;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        restaurantService = mock(RestaurantService.class);
        mockMvc = standaloneSetup(new SE182707RestaurantController(restaurantService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void createReturns201AndStatus1() throws Exception {
        RestaurantDTO created = new RestaurantDTO();
        created.setRestaurantId(1L);
        created.setName("BBQ Hoa Lac");
        created.setCategoryId(1L);
        created.setStatus("ACTIVE");
        when(restaurantService.create(any(RestaurantDTO.class))).thenReturn(created);

        mockMvc.perform(post("/api/restaurants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"BBQ Hoa Lac\",\"categoryId\":1}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(1))
                .andExpect(jsonPath("$.data.restaurantId").value(1));
    }

    @Test
    void createValidationFailureReturns400AndStatus2() throws Exception {
        mockMvc.perform(post("/api/restaurants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(2))
                .andExpect(jsonPath("$.data").value(nullValue()));
    }

    @Test
    void createDuplicateReturns400AndStatus3() throws Exception {
        when(restaurantService.create(any(RestaurantDTO.class)))
                .thenThrow(BusinessException.duplicated("Name is duplicated"));

        mockMvc.perform(post("/api/restaurants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"BBQ Hoa Lac\",\"categoryId\":1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(3))
                .andExpect(jsonPath("$.data").value(nullValue()));
    }

    @Test
    void createInternalFailureReturns500AndStatus0() throws Exception {
        when(restaurantService.create(any(RestaurantDTO.class)))
                .thenThrow(new RuntimeException("database unavailable"));

        mockMvc.perform(post("/api/restaurants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"BBQ Hoa Lac\",\"categoryId\":1}"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(0))
                .andExpect(jsonPath("$.data").value(nullValue()));
    }
}
