package co.com.bancolombia.api.mapper;

import co.com.bancolombia.api.dto.ProductRequestDTO;
import co.com.bancolombia.api.dto.ProductUpdateRequestDTO;
import co.com.bancolombia.model.product.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequestDTO productRequestDTO) {
        Product product = new Product();
        product.setName(productRequestDTO.getName());
        product.setStock(productRequestDTO.getStock());
        return product;
    }

    public Product toProduct(ProductUpdateRequestDTO productRequestDTO) {
        Product product = new Product();
        product.setId(productRequestDTO.getId());
        product.setName(productRequestDTO.getName());
        product.setStock(productRequestDTO.getStock());
        return product;
    }
}
