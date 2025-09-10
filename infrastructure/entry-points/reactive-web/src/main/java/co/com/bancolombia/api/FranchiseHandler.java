package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.FranchiseRequestDTO;
import co.com.bancolombia.api.mapper.FranchiseMapper;
import co.com.bancolombia.api.validation.RequestValidator;
import co.com.bancolombia.model.franchise.Franchise;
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

    public Mono<ServerResponse> handleFranchiseDetail(ServerRequest serverRequest) {
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> handleCreateFranchise(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(FranchiseRequestDTO.class)
                .switchIfEmpty(Mono.error(new Exception("Request body is empty")))
                .doOnNext(requestValidator::validate)
                .map(franchiseMapper::toFranchise)
                .flatMap(franchiseUseCase::saveFranchise)
                .flatMap(franchise -> Mono.from(ServerResponse.ok().bodyValue("ok")));
    }
}