package fu.se182707.food.controller;

import fu.se182707.food.common.BusinessException;
import fu.se182707.food.config.GlobalExceptionHandler;
import fu.se182707.food.dto.FoodDTO;
import fu.se182707.food.service.FoodService;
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

class SE182707FoodControllerTest {

    private FoodService foodService;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        foodService = mock(FoodService.class);
        mockMvc = standaloneSetup(new SE182707FoodController(foodService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void createReturns201AndStatus1() throws Exception {
        FoodDTO created = new FoodDTO();
        created.setFoodId(1L);
        created.setName("Pho");
        created.setPrice(50_000);
        created.setIngredients("Beef and noodles");
        created.setRestaurantId(1L);
        created.setStatus("ACTIVE");
        when(foodService.create(any(FoodDTO.class))).thenReturn(created);

        mockMvc.perform(post("/api/foods")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validRequest()))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(1))
                .andExpect(jsonPath("$.data.foodId").value(1));
    }

    @Test
    void createValidationFailureReturns400AndStatus2() throws Exception {
        mockMvc.perform(post("/api/foods")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(2))
                .andExpect(jsonPath("$.data").value(nullValue()));
    }

    @Test
    void createRestaurantNotFoundReturns400AndStatus4() throws Exception {
        when(foodService.create(any(FoodDTO.class)))
                .thenThrow(BusinessException.notFound("Restaurant Id is not found"));

        mockMvc.perform(post("/api/foods")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validRequest()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(4))
                .andExpect(jsonPath("$.data").value(nullValue()));
    }

    @Test
    void createInternalFailureReturns500AndStatus0() throws Exception {
        when(foodService.create(any(FoodDTO.class)))
                .thenThrow(new RuntimeException("database unavailable"));

        mockMvc.perform(post("/api/foods")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validRequest()))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(0))
                .andExpect(jsonPath("$.data").value(nullValue()));
    }

    private String validRequest() {
        return "{\"name\":\"Pho\",\"price\":50000,"
                + "\"ingredients\":\"Beef and noodles\",\"restaurantId\":1}";
    }
}
