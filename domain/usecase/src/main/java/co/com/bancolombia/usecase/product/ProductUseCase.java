package co.com.bancolombia.usecase.product;

import co.com.bancolombia.model.branchoffice.gateways.BranchOfficeRepository;
import co.com.bancolombia.model.product.Product;
import co.com.bancolombia.model.product.gateways.ProductRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ProductUseCase {

    private final ProductRepository productRepository;
    private final BranchOfficeRepository branchOfficeRepository;

    public Mono<Product> saveProduct(String officeId, Product product) {
        return productRepository.saveProduct(product)
                .flatMap(productCreated -> {
                    return branchOfficeRepository.addProduct(officeId, productCreated)
                            .thenReturn(product);
                });
    }

    public Mono<Product> updateProductName(Product product) {
        return productRepository.updateProductName(product);
    }
}
