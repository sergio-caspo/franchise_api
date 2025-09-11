package co.com.bancolombia.dynamodb;

import co.com.bancolombia.dynamodb.entity.FranchiseEntity;
import co.com.bancolombia.dynamodb.mapper.BranchOfficeDynamoMapper;
import co.com.bancolombia.model.branchoffice.BranchOffice;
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

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Repository
public class FranchiseDynamoAdapter implements FranchiseRepository {

    private final DynamoDbAsyncTable<FranchiseEntity> entityDynamoDbAsyncTable;
    private final BranchOfficeDynamoMapper branchOfficeMapper;

    public FranchiseDynamoAdapter(DynamoDbEnhancedAsyncClient connectionFactory,
                                    @Value("${aws.dynamodb.franchise.tableName}") String tableName,
                                  BranchOfficeDynamoMapper branchOfficeMapper) {
        this.entityDynamoDbAsyncTable = connectionFactory.table(tableName, TableSchema.fromBean(FranchiseEntity.class));
        this.branchOfficeMapper = branchOfficeMapper;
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

    @Override
    public Mono<Franchise> addBranchOffice(String franchiseId, BranchOffice branchOffice) {
        return Mono.fromFuture(entityDynamoDbAsyncTable.getItem(
                GetItemEnhancedRequest.builder().key(k -> k.partitionValue(franchiseId)).build()
        )).flatMap(franchiseEntity -> {
            if (franchiseEntity == null) {
                return Mono.error(new IllegalArgumentException("Franchise not found"));
            }

            if (franchiseEntity.getBranchOffices() == null) {
                franchiseEntity.setBranchOffices(new ArrayList<>());
            }
            franchiseEntity.getBranchOffices().add(branchOfficeMapper.toEntity(branchOffice));

            return Mono.fromFuture(entityDynamoDbAsyncTable.putItem(franchiseEntity))
                    .thenReturn(this.toDomain(franchiseEntity));
        });
    }

    private Franchise toDomain(FranchiseEntity entity) {
        Franchise franchise = new Franchise();
        franchise.setId(entity.getId());
        franchise.setName(entity.getName());
        franchise.setBranchOffices(branchOfficeMapper.toModelList(entity.getBranchOffices()));
        return franchise;
    }
}
