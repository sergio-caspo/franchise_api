package co.com.bancolombia.dynamodb.entity;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.util.ArrayList;
import java.util.List;

@DynamoDbBean
public class FranchiseEntity {

    private String id;
    private String name;
    private List<BranchOfficeEntity> branchOffices;

    public FranchiseEntity() {
        this.branchOffices = new ArrayList<>();
    }

    public FranchiseEntity(String id, String name) {
        this.id = id;
        this.name = name;
        this.branchOffices = new ArrayList<>();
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

    @DynamoDbAttribute("branchOfficeList")
    public List<BranchOfficeEntity> getBranchOffices() {
        return branchOffices;
    }

    public void setBranchOffices(List<BranchOfficeEntity> branchOffices) {
        this.branchOffices = branchOffices;
    }
}
