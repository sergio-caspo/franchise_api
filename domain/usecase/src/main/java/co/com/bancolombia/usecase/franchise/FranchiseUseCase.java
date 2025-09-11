package co.com.bancolombia.usecase.franchise;

import co.com.bancolombia.model.branchoffice.gateways.BranchOfficeRepository;
import co.com.bancolombia.model.franchise.Franchise;
import co.com.bancolombia.model.franchise.MostStockedProductResponseDTO;
import co.com.bancolombia.model.franchise.gateways.FranchiseRepository;
import co.com.bancolombia.model.product.Product;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@AllArgsConstructor
public class FranchiseUseCase {

    private FranchiseRepository franchiseRepository;
    private BranchOfficeRepository branchOfficeRepository;

    public Mono<Franchise> saveFranchise(Franchise franchise) {
        return franchiseRepository.saveFranchise(franchise);
    }

    public Flux<MostStockedProductResponseDTO> getMostStockedProductsByBranch(String franchiseId) {
        return franchiseRepository.findById(franchiseId)
                .flatMapIterable(franchise -> Optional.ofNullable(franchise.getBranchOffices()).orElse(List.of()))
                .flatMap(branchOffice -> branchOfficeRepository.findById(branchOffice.getId()))
                .flatMap(branchOffice -> {
                    Optional<Product> mostStockedProduct = Optional.ofNullable(branchOffice.getProducts())
                            .orElse(List.of())
                            .stream()
                            .max(Comparator.comparing(Product::getStock));

                    return mostStockedProduct.map(product -> Mono.just(new MostStockedProductResponseDTO(
                            branchOffice.getId(),
                            branchOffice.getName(),
                            product
                    ))).orElse(Mono.empty());
                });
    }
}
