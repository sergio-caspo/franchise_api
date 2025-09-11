package co.com.bancolombia.dynamodb.entity;

import lombok.Data;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.util.ArrayList;
import java.util.List;

@DynamoDbBean
@Data
public class BranchOfficeEntity {
    private String id;
    private String name;
    private List<ProductEntity> products;

    public BranchOfficeEntity() {
        this.products = new ArrayList<>();
    }

    public BranchOfficeEntity(String id, String name) {
        this.id = id;
        this.name = name;
        this.products = new ArrayList<>();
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

    @DynamoDbAttribute("productsList")
    public List<ProductEntity> getProducts() {
        return products;
    }

    public void setProducts(List<ProductEntity> products) {
        this.products = products;
    }
}
