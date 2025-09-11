package co.com.bancolombia.usecase.branchoffice;

import co.com.bancolombia.model.branchoffice.BranchOffice;
import co.com.bancolombia.model.branchoffice.gateways.BranchOfficeRepository;
import co.com.bancolombia.model.franchise.Franchise;
import co.com.bancolombia.model.franchise.gateways.FranchiseRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class BranchOfficeUseCase {

    private final BranchOfficeRepository branchOfficeRepository;
    private final FranchiseRepository franchiseRepository;

    public Mono<BranchOffice> addBranchOffice(String franchiseId, BranchOffice branchOffice) {
        //branchOffice.setFranchiseId(franchiseId);

        return branchOfficeRepository.saveBranchOffice(branchOffice)
                .flatMap(createdBranchOffice -> {
                    return franchiseRepository.addBranchOffice(franchiseId, createdBranchOffice)
                            .thenReturn(branchOffice);
                });
    }

    public Mono<BranchOffice> removeProductFromBranchOffice(String branchOfficeId, String productId) {
        return branchOfficeRepository.removeProduct(branchOfficeId, productId);
    }
}