package co.com.bancolombia.dynamodb.mapper;

import co.com.bancolombia.dynamodb.entity.ProductEntity;
import co.com.bancolombia.model.product.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductDynamoMapper {
    ProductEntity toEntity(Product model);
    Product toModel(ProductEntity entity);

    List<ProductEntity> toEntityList(List<Product> productList);
    List<Product> toModelList(List<ProductEntity> entityList);
}
