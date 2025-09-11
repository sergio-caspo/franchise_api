package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.BranchOfficeRequestDTO;
import co.com.bancolombia.model.branchoffice.BranchOffice;
import co.com.bancolombia.model.franchise.Franchise;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.DELETE;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
@Tag(name = "branch-office", description = "Endpoints to add a branchOffice to a Franchise, and remove a product from a branchOffice.")
public class BranchOfficeRouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/branch-office/{franchiseId}",
                    method = RequestMethod.POST,
                    beanClass = BranchOfficeHandler.class,
                    beanMethod = "handleCreateBranchOffice",
                    operation = @Operation(
                            operationId = "createBranchOffice",
                            summary = "Create a Branch Office for a Franchise",
                            parameters = {
                                    @Parameter(
                                            name = "franchiseId",
                                            in = ParameterIn.PATH,
                                            required = true,
                                            description = "ID of the Franchise"
                                    )
                            },
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(
                                            schema = @Schema(implementation = BranchOfficeRequestDTO.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Branch Office created successfully",
                                            content = @Content(schema = @Schema(implementation = Franchise.class))
                                    ),
                                    @ApiResponse(responseCode = "400", description = "Invalid request")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/branch-office/{branchOfficeId}/products/{productId}",
                    method = RequestMethod.DELETE,
                    beanClass = BranchOfficeHandler.class,
                    beanMethod = "handleRemoveProduct",
                    operation = @Operation(
                            operationId = "removeProductFromBranchOffice",
                            summary = "Remove a Product from a Branch Office",
                            parameters = {
                                    @Parameter(
                                            name = "branchOfficeId",
                                            in = ParameterIn.PATH,
                                            required = true,
                                            description = "ID of the Branch Office"
                                    ),
                                    @Parameter(
                                            name = "productId",
                                            in = ParameterIn.PATH,
                                            required = true,
                                            description = "ID of the Product to remove"
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Product removed successfully",
                                            content = @Content(schema = @Schema(implementation = BranchOffice.class))
                                    ),
                                    @ApiResponse(responseCode = "404", description = "Branch Office or Product not found"),
                                    @ApiResponse(responseCode = "400", description = "Invalid request")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> branchOfficeRouterFunction(BranchOfficeHandler handler) {
        return route(
                POST("/branch-office/{franchiseId}"), handler::handleCreateBranchOffice)
                .andRoute(DELETE("/branch-office/{branchOfficeId}/products/{productId}"), handler::handleRemoveProduct);
    }
}
