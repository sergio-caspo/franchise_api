package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.BranchOfficeRequestDTO;
import co.com.bancolombia.api.mapper.BranchOfficeMapper;
import co.com.bancolombia.api.validation.RequestValidator;
import co.com.bancolombia.model.branchoffice.BranchOffice;
import co.com.bancolombia.usecase.branchoffice.BranchOfficeUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class BranchOfficeHandler {

    private final BranchOfficeUseCase branchOfficeUseCase;
    private final RequestValidator requestValidator;
    private final BranchOfficeMapper branchOfficeMapper;

    public Mono<ServerResponse> handleCreateBranchOffice(ServerRequest serverRequest) {
        String franchiseId = serverRequest.pathVariable("franchiseId");
        return serverRequest.bodyToMono(BranchOfficeRequestDTO.class)
                .flatMap(dto -> {
                    BranchOffice branchOffice = branchOfficeMapper.toBranchOffice(dto);
                    return branchOfficeUseCase.addBranchOffice(franchiseId, branchOffice);
                })
                .flatMap(updatedFranchise -> ServerResponse.ok().bodyValue(updatedFranchise));
    }

    public Mono<ServerResponse> handleRemoveProduct(ServerRequest request) {
        String branchOfficeId = request.pathVariable("branchOfficeId");
        String productId = request.pathVariable("productId");

        return branchOfficeUseCase.removeProductFromBranchOffice(branchOfficeId, productId)
                .flatMap(updatedBranchOffice -> ServerResponse.ok().bodyValue(updatedBranchOffice))
                .onErrorResume(IllegalArgumentException.class, e -> ServerResponse.notFound().build())
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue("Error: " + e.getMessage()));
    }
}
