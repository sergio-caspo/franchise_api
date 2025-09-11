package co.com.bancolombia.dynamodb;

import co.com.bancolombia.dynamodb.entity.BranchOfficeEntity;
import co.com.bancolombia.dynamodb.entity.ProductEntity;
import co.com.bancolombia.dynamodb.mapper.BranchOfficeDynamoMapper;
import co.com.bancolombia.dynamodb.mapper.ProductDynamoMapper;
import co.com.bancolombia.model.branchoffice.BranchOffice;
import co.com.bancolombia.model.branchoffice.gateways.BranchOfficeRepository;
import co.com.bancolombia.model.product.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.GetItemEnhancedRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class BranchOfficeDynamoDBAdapter implements BranchOfficeRepository {

    private final DynamoDbAsyncTable<BranchOfficeEntity> entityDynamoDbAsyncTable;
    private final ProductDynamoMapper productDynamoMapper;
    private final BranchOfficeDynamoMapper branchOfficeDynamoMapper;

    public BranchOfficeDynamoDBAdapter(DynamoDbEnhancedAsyncClient connectionFactory,
                                       @Value("${aws.dynamodb.branch-office.tableName}") String tableName,
                                       ProductDynamoMapper productDynamoMapper,
                                       BranchOfficeDynamoMapper branchOfficeDynamoMapper) {
        this.entityDynamoDbAsyncTable = connectionFactory.table(tableName, TableSchema.fromBean(BranchOfficeEntity.class));
        this.productDynamoMapper = productDynamoMapper;
        this.branchOfficeDynamoMapper = branchOfficeDynamoMapper;
    }

    @Override
    public Mono<BranchOffice> saveBranchOffice(BranchOffice branchOffice) {
        BranchOfficeEntity entity = new BranchOfficeEntity();
        entity.setId(UUID.randomUUID().toString());
        entity.setName(branchOffice.getName());
        entity.setProducts(new ArrayList<>());
        //entity.setFranchiseId(branchOffice.getFranchiseId());

        return Mono.fromFuture(entityDynamoDbAsyncTable.putItem(entity))
                .thenReturn(branchOffice)
                .onErrorMap(e -> new RuntimeException("Error saving branch office", e));
    }

    @Override
    public Mono<BranchOffice> addProduct(String officeId, Product product) {
        return Mono.fromFuture(entityDynamoDbAsyncTable.getItem(
                GetItemEnhancedRequest.builder().key(k -> k.partitionValue(officeId)).build()
        )).flatMap(branchOfficeEntity -> {
            if (branchOfficeEntity == null) {
                return Mono.error(new IllegalArgumentException("Office not found"));
            }

            if (branchOfficeEntity.getProducts() == null) {
                branchOfficeEntity.setProducts(new ArrayList<>());
            }
            branchOfficeEntity.getProducts().add(productDynamoMapper.toEntity(product));

            return Mono.fromFuture(entityDynamoDbAsyncTable.putItem(branchOfficeEntity))
                    .thenReturn(branchOfficeDynamoMapper.toModel(branchOfficeEntity));
        });
    }

    @Override
    public Mono<BranchOffice> removeProduct(String branchOfficeId, String productId) {
        return Mono.fromFuture(entityDynamoDbAsyncTable.getItem(
                GetItemEnhancedRequest.builder().key(k -> k.partitionValue(branchOfficeId)).build()
        )).flatMap(branchOfficeEntity -> {
            if (branchOfficeEntity == null) {
                return Mono.error(new IllegalArgumentException("Branch office not found"));
            }

            if (branchOfficeEntity.getProducts() != null) {
                List<ProductEntity> updatedList = branchOfficeEntity.getProducts().stream()
                        .filter(product -> !product.getId().equals(productId))
                        .collect(Collectors.toList());
                branchOfficeEntity.setProducts(updatedList);
            }

            return Mono.fromFuture(entityDynamoDbAsyncTable.putItem(branchOfficeEntity))
                    .thenReturn(branchOfficeDynamoMapper.toModel(branchOfficeEntity));
        });
    }

    @Override
    public Mono<BranchOffice> findById(String id) {
        return Mono.fromFuture(entityDynamoDbAsyncTable.getItem(
                GetItemEnhancedRequest.builder().key(k -> k.partitionValue(id)).build()
        )).map(branchOfficeDynamoMapper::toModel);
    }
}
