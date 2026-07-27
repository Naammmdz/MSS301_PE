package fu.se182707.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.stripPrefix;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

@Configuration
public class RouteConfig {

    @Value("${restaurant.service.url}")
    private String restaurantServiceUrl;

    @Value("${food.service.url}")
    private String foodServiceUrl;

    @Bean
    public RouterFunction<ServerResponse> restaurantRoutes() {
        return route("restaurant-service")
                .route(path("/api/restaurants/**", "/api/categories/**"), http())
                .before(uri(restaurantServiceUrl))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> foodRoutes() {
        return route("food-service")
                .route(path("/api/foods/**"), http())
                .before(uri(foodServiceUrl))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> restaurantOpenApiRoute() {
        return route("restaurant-openapi")
                .route(path("/restaurant-service/v3/api-docs/**"), http())
                .before(stripPrefix(1))
                .before(uri(restaurantServiceUrl))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> foodOpenApiRoute() {
        return route("food-openapi")
                .route(path("/food-service/v3/api-docs/**"), http())
                .before(stripPrefix(1))
                .before(uri(foodServiceUrl))
                .build();
    }
}
