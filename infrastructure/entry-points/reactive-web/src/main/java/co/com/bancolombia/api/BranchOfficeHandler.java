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
}
