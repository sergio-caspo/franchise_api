package co.com.bancolombia.model.franchise.gateways;

import co.com.bancolombia.model.branchoffice.BranchOffice;
import co.com.bancolombia.model.franchise.Franchise;
import reactor.core.publisher.Mono;

import java.util.List;

public interface FranchiseRepository {
    Mono<Franchise> saveFranchise(Franchise franchise);
    Mono<Franchise> addBranchOffice(String franchiseId, BranchOffice branchOffice);
    Mono<Franchise> findById(String id);
}
