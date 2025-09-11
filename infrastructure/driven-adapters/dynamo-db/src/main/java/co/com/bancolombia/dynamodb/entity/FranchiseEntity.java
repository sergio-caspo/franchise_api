package co.com.bancolombia.dynamodb.entity;

import co.com.bancolombia.model.branchoffice.BranchOffice;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

import java.util.List;

@DynamoDbBean
public class FranchiseEntity {

    private String id;
    private String name;
    private List<BranchOfficeEntity> branchOffices;

    public FranchiseEntity() {
    }

    public FranchiseEntity(String id, String name) {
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

    @DynamoDbAttribute("branchOfficeList")
    public List<BranchOfficeEntity> getBranchOffices() {
        return branchOffices;
    }

    public void setBranchOffices(List<BranchOfficeEntity> branchOffices) {
        this.branchOffices = branchOffices;
    }
}
