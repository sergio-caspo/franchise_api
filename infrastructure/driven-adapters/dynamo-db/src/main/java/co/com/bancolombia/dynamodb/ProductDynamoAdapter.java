package co.com.bancolombia.dynamodb;

import co.com.bancolombia.dynamodb.entity.ProductEntity;
import co.com.bancolombia.model.product.Product;
import co.com.bancolombia.model.product.gateways.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.GetItemEnhancedRequest;
import software.amazon.awssdk.enhanced.dynamodb.model.IgnoreNullsMode;
import software.amazon.awssdk.enhanced.dynamodb.model.UpdateItemEnhancedRequest;

import java.util.UUID;

@Repository
public class ProductDynamoAdapter implements ProductRepository {

    private final DynamoDbAsyncTable<ProductEntity> entityDynamoDbAsyncTable;

    public ProductDynamoAdapter(DynamoDbEnhancedAsyncClient connectionFactory,
                                @Value("${aws.dynamodb.product.tableName}") String tableName) {

        this.entityDynamoDbAsyncTable = connectionFactory.table(tableName, TableSchema.fromBean(ProductEntity.class));
    }

    @Override
    public Mono<Product> saveProduct(Product product) {
        return Mono.defer(() -> {
            product.setId(UUID.randomUUID().toString());
            ProductEntity productEntity = new ProductEntity();
            productEntity.setId(product.getId());
            productEntity.setName(product.getName());
            productEntity.setStock(product.getStock());

            return Mono.fromFuture(entityDynamoDbAsyncTable.putItem(productEntity))
                    .thenReturn(product)
                    .onErrorMap(e -> new RuntimeException("Error saving product", e));
        });
    }

    @Override
    public Mono<Product> updateProductName(Product product) {
        if (product.getName() == null && product.getStock() == null) {
            return Mono.error(new IllegalArgumentException("At least 'name' or 'stock' must be provided for update."));
        }

        ProductEntity entity = new ProductEntity(product.getId(), product.getName(), product.getStock());

        UpdateItemEnhancedRequest<ProductEntity> request = UpdateItemEnhancedRequest.builder(ProductEntity.class)
                .item(entity)
                .ignoreNullsMode(IgnoreNullsMode.MAPS_ONLY)
                .build();

        return Mono.fromFuture(entityDynamoDbAsyncTable.updateItem(request))
                .map(this::toDomain)
                .onErrorMap(e -> {
                    System.err.println("Error en la operación de DynamoDB: " + e.getMessage());
                    return new RuntimeException("Error updating product", e);
                });
    }

    private Product toDomain(ProductEntity entity) {
        return Product.builder()
                .id(entity.getId())
                .name(entity.getName())
                .stock(entity.getStock())
                .build();
    }
}
