package fu.se182707.restaurant.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI restaurantOpenApi(@Value("${gateway.public-url}") String gatewayUrl) {
        return new OpenAPI()
                .info(new Info()
                        .title("SE182707 Restaurant Service API")
                        .version("1.0.0"))
                .servers(List.of(new Server()
                        .url(gatewayUrl)
                        .description("Foody Gateway")));
    }
}
