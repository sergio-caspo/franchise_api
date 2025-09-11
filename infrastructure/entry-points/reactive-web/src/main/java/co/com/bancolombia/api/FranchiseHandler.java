package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.FranchiseRequestDTO;
import co.com.bancolombia.api.mapper.FranchiseMapper;
import co.com.bancolombia.api.validation.RequestValidator;
import co.com.bancolombia.usecase.franchise.FranchiseUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class FranchiseHandler {

    private final FranchiseUseCase franchiseUseCase;
    private final RequestValidator requestValidator;
    private final FranchiseMapper franchiseMapper;

    public Mono<ServerResponse> handleCreateFranchise(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(FranchiseRequestDTO.class)
                .switchIfEmpty(Mono.error(new Exception("Request body is empty")))
                .doOnNext(requestValidator::validate)
                .map(franchiseMapper::toFranchise)
                .flatMap(franchiseUseCase::saveFranchise)
                .flatMap(franchise -> Mono.from(ServerResponse.ok().bodyValue("ok")));
    }

    public Mono<ServerResponse> getMostStockedProducts(ServerRequest request) {
        String franchiseId = request.pathVariable("franchiseId");
        return franchiseUseCase.getMostStockedProductsByBranch(franchiseId)
                .collectList()
                .flatMap(responseList -> ServerResponse.ok().bodyValue(responseList))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue("Error: " + e.getMessage()));
    }
}