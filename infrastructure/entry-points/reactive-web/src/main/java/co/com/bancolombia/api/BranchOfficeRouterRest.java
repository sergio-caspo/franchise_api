package co.com.bancolombia.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class BranchOfficeRouterRest {
    @Bean
    public RouterFunction<ServerResponse> branchOfficeRouterFunction(BranchOfficeHandler handler) {
        return route(
                POST("/branch-office/{franchiseId}"), handler::handleCreateBranchOffice)
                .andRoute(DELETE("/branch-office/{branchOfficeId}/products/{productId}"), handler::handleRemoveProduct);
    }
}
