package co.com.bancolombia.dynamodb;

import co.com.bancolombia.dynamodb.entity.FranchiseEntity;
import co.com.bancolombia.model.franchise.Franchise;
import co.com.bancolombia.model.franchise.gateways.FranchiseRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.GetItemEnhancedRequest;

import java.util.List;
import java.util.UUID;


@Repository
public class FranchiseDynamoAdapter implements FranchiseRepository {

    private final DynamoDbAsyncTable<FranchiseEntity> entityDynamoDbAsyncTable;

    public FranchiseDynamoAdapter(DynamoDbEnhancedAsyncClient connectionFactory,
                                    @Value("${aws.dynamodb.franchise.tableName}") String tableName) {
        this.entityDynamoDbAsyncTable = connectionFactory.table(tableName, TableSchema.fromBean(FranchiseEntity.class));
    }

    @Override
    public Mono<Franchise> saveFranchise(Franchise franchise) {
        return Mono.defer(() -> {
            if (franchise.getId() == null || franchise.getId().isEmpty()) {
                franchise.setId(UUID.randomUUID().toString());
            }

            FranchiseEntity entity = new FranchiseEntity();
            entity.setId(franchise.getId());
            entity.setName(franchise.getName());

            return Mono.fromFuture(entityDynamoDbAsyncTable.getItem(
                    GetItemEnhancedRequest.builder().key(k -> k.partitionValue(entity.getId())).build()
            )).flatMap(existing -> {
                if (existing != null) {
                    return Mono.error(new IllegalArgumentException("Franchise with this ID already exists"));
                } else {
                    return Mono.fromFuture(entityDynamoDbAsyncTable.putItem(entity))
                            .thenReturn(franchise)
                            .onErrorMap(e -> new RuntimeException("Error saving franchise", e));
                }
            }).switchIfEmpty(Mono.fromFuture(entityDynamoDbAsyncTable.putItem(entity))
                    .thenReturn(franchise)
                    .onErrorMap(e -> new RuntimeException("Error saving franchise", e))
            );
        });
    }
}
