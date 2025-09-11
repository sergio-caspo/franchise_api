package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.ProductRequestDTO;
import co.com.bancolombia.api.dto.ProductUpdateRequestDTO;
import co.com.bancolombia.api.mapper.ProductMapper;
import co.com.bancolombia.api.validation.RequestValidator;
import co.com.bancolombia.usecase.product.ProductUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ProductHandler {

    private final ProductUseCase productUseCase;
    private final RequestValidator requestValidator;
    private final ProductMapper productMapper;

    public Mono<ServerResponse> handleCreateProduct(ServerRequest request){
        String officeId = request.pathVariable("officeId");
        return request.bodyToMono(ProductRequestDTO.class)
                .doOnNext(requestValidator::validate)
                .map(productMapper::toProduct)
                .flatMap(product -> productUseCase.saveProduct(officeId, product))
                .flatMap(product -> Mono.from(ServerResponse.ok().bodyValue(product)));
    }

    public Mono<ServerResponse> handleUpdateProductName(ServerRequest serverRequest){
        return serverRequest.bodyToMono(ProductUpdateRequestDTO.class)
                .map(productMapper::toProduct)
                .flatMap(productUseCase::updateProductName)
                .flatMap(updatedProduct -> ServerResponse.ok().bodyValue(updatedProduct))
                .doOnError(e -> System.err.println("Error en el Handler: " + e.getMessage())) // Registra el error completo en consola
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue("Error: " + e.getMessage()));
    }
}
