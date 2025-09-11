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
            if(product.getId() != null || product.getId().isEmpty()) {
                product.setId(UUID.randomUUID().toString());
            }

            ProductEntity productEntity = new ProductEntity();
            productEntity.setId(product.getId());
            productEntity.setName(product.getName());
            productEntity.setStock(product.getStock());

            return Mono.fromFuture(entityDynamoDbAsyncTable.getItem(
                    GetItemEnhancedRequest.builder().key(k -> k.partitionValue(product.getId())).build()
            )).flatMap(productEntity1 -> {
                if(productEntity1 != null){
                    return Mono.error(new IllegalArgumentException("Product with this ID already exists"));
                } else {
                    return Mono.fromFuture(entityDynamoDbAsyncTable.putItem(productEntity))
                            .thenReturn(product)
                            .onErrorMap(e -> new RuntimeException("Error saving product", e));
                }
            }).switchIfEmpty(Mono.fromFuture(entityDynamoDbAsyncTable.putItem(productEntity))
                    .thenReturn(product)
                    .onErrorMap(e -> new RuntimeException("Error saving product", e))
            );
        });
    }
}
