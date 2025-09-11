package co.com.bancolombia.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class ProductRouterRest {

    @Bean
    public RouterFunction<ServerResponse> productRouterFunction(ProductHandler productHandler) {
        return route(
                POST("/product/{officeId}"), productHandler::handleCreateProduct)
                .andRoute(PATCH("/product"), productHandler::handleUpdateProductName);
    }
}
