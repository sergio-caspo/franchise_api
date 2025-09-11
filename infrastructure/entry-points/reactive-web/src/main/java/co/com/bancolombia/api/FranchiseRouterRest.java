package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.FranchiseRequestDTO;
import co.com.bancolombia.model.franchise.Franchise;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
@Tag(name = "Franchise", description = "Endpoints to create and update Franchise information.")
public class FranchiseRouterRest {

    @RouterOperations({
            @RouterOperation(
                    path = "/franchise",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.POST,
                    beanClass = FranchiseHandler.class,
                    beanMethod = "createFranchise",
                    operation = @Operation(
                            operationId = "createFranchise",
                            summary = "Create new Franchise",
                            requestBody = @RequestBody(
                                    content = @Content(schema = @Schema(implementation = FranchiseRequestDTO.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Franchise Created Succesfully",
                                            content = @Content(schema = @Schema(implementation = Franchise.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Some property is missing"
                                    )
                            }
                    )
            )
    })

    @Bean
    public RouterFunction<ServerResponse> franchiseRouterFunction(FranchiseHandler handler) {
        return route(
                POST("/franchise"), handler::handleCreateFranchise)
                .andRoute(GET("/franchise/{franchiseId}/most-stocked-products"), handler::getMostStockedProducts);
    }
}
