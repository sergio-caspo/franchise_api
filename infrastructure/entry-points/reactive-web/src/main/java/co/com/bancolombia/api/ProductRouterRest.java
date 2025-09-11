package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.ProductRequestDTO;
import co.com.bancolombia.api.dto.ProductUpdateRequestDTO;
import co.com.bancolombia.model.product.Product;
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

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
@Tag(name = "Product", description = "Endpoints to manage Products")
public class ProductRouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/product/{officeId}",
                    method = RequestMethod.POST,
                    beanClass = ProductHandler.class,
                    beanMethod = "handleCreateProduct",
                    operation = @Operation(
                            operationId = "createProduct",
                            summary = "Create a Product in a Branch Office",
                            parameters = {
                                    @Parameter(
                                            name = "officeId",
                                            in = ParameterIn.PATH,
                                            required = true,
                                            description = "ID of the Branch Office"
                                    )
                            },
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = ProductRequestDTO.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Product created successfully",
                                            content = @Content(schema = @Schema(implementation = Product.class))
                                    ),
                                    @ApiResponse(responseCode = "400", description = "Invalid request")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/product",
                    method = RequestMethod.PATCH,
                    beanClass = ProductHandler.class,
                    beanMethod = "handleUpdateProductName",
                    operation = @Operation(
                            operationId = "updateProductName",
                            summary = "Update a Product name",
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = ProductUpdateRequestDTO.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Product updated successfully",
                                            content = @Content(schema = @Schema(implementation = Product.class))
                                    ),
                                    @ApiResponse(responseCode = "400", description = "Invalid request")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> productRouterFunction(ProductHandler productHandler) {
        return route(
                POST("/product/{officeId}"), productHandler::handleCreateProduct)
                .andRoute(PATCH("/product"), productHandler::handleUpdateProductName);
    }
}
