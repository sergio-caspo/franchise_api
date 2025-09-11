package co.com.bancolombia.dynamodb.entity;

import lombok.Data;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.util.List;

@DynamoDbBean
@Data
public class BranchOfficeEntity {
    private String id;
    private String name;
    //private String franchiseId;
    private List<ProductEntity> products;

    public BranchOfficeEntity() {
    }

    public BranchOfficeEntity(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @DynamoDbPartitionKey
    @DynamoDbAttribute("ID")
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @DynamoDbAttribute("name")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /*@DynamoDbAttribute("franchiseId")
    public String getFranchiseId() {
        return franchiseId;
    }

    public void setFranchiseId(String franchiseId) {
        this.franchiseId = franchiseId;
    }*/

    @DynamoDbAttribute("productsList")
    public List<ProductEntity> getProducts() {
        return products;
    }

    public void setProducts(List<ProductEntity> products) {
        this.products = products;
    }
}
