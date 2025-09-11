package co.com.bancolombia.model.branchoffice.gateways;

import co.com.bancolombia.model.branchoffice.BranchOffice;
import co.com.bancolombia.model.franchise.Franchise;
import co.com.bancolombia.model.product.Product;
import reactor.core.publisher.Mono;

public interface BranchOfficeRepository {
    Mono<BranchOffice> saveBranchOffice(BranchOffice branchOffice);
    Mono<BranchOffice> addProduct(String officeId, Product product);
    Mono<BranchOffice> removeProduct(String branchOfficeId, String productId);
    Mono<BranchOffice> findById(String id);
}
